package pj1;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.i0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.box.webview.BoxWebView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import qj1.f;
import qj1.g;
import wq4.am;

/* loaded from: classes6.dex */
public class c extends i0 implements d {

    /* renamed from: f, reason: collision with root package name */
    public final am f327784f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f327785g;

    /* renamed from: h, reason: collision with root package name */
    public f f327786h;

    /* renamed from: i, reason: collision with root package name */
    public BoxWebView f327787i;

    /* renamed from: m, reason: collision with root package name */
    public qj1.b f327788m;

    public c(Context context, am amVar) {
        super(context, R.style.f49606dr);
        this.f327784f = amVar;
    }

    @Override // pj1.d
    public BoxWebView J() {
        return this.f327787i;
    }

    @Override // pj1.d
    public void K() {
    }

    @Override // pj1.d
    public g L() {
        return this.f327788m;
    }

    @Override // pj1.d
    public f M() {
        return this.f327786h;
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        getWindow().setLayout(-1, -1);
        getWindow().addFlags(67108864);
        getWindow().setDimAmount(0.5f);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.f44346nz, (ViewGroup) null, false);
        viewInflate.setOnTouchListener(new a(this));
        setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        this.f327785g = (FrameLayout) viewInflate.findViewById(R.id.f43828pi0);
        this.f327788m = new qj1.b(this);
        BoxWebView boxWebView = new BoxWebView(a3.f181960a);
        this.f327787i = boxWebView;
        this.f327786h = new f(this);
        qj1.a aVar = new qj1.a();
        qj1.b bVar = this.f327788m;
        am amVar = this.f327784f;
        boxWebView.U0(aVar, new qj1.c(amVar, bVar));
        this.f327787i.addJavascriptInterface(this.f327786h, "boxJSApi");
        m2.j("MicroMsg.Box.BoxHomeUI", "start to load url %s", amVar.f394892f);
        this.f327787i.loadUrl(amVar.f394892f);
        this.f327785g.addView(this.f327787i);
        setCancelable(true);
        setOnDismissListener(new b(this));
        getWindow().setWindowAnimations(R.style.f49605dq);
        lj1.a.a(1);
    }
}
