package th4;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.i0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.widget.dialog.r3;
import qo4.o1;
import wq4.ae3;
import wq4.be3;
import wq4.ef0;
import wq4.xj5;
import xp4.j1;

/* loaded from: classes9.dex */
public final class k extends i0 implements w3 {

    /* renamed from: f, reason: collision with root package name */
    public final ef0 f364598f;

    /* renamed from: g, reason: collision with root package name */
    public final oq.l f364599g;

    /* renamed from: h, reason: collision with root package name */
    public final String f364600h;

    /* renamed from: i, reason: collision with root package name */
    public View f364601i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f364602m;

    /* renamed from: n, reason: collision with root package name */
    public n f364603n;

    /* renamed from: o, reason: collision with root package name */
    public o f364604o;

    /* renamed from: p, reason: collision with root package name */
    public final String f364605p;

    /* renamed from: q, reason: collision with root package name */
    public long f364606q;

    /* renamed from: r, reason: collision with root package name */
    public r3 f364607r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, ef0 homeContext, oq.l listener) {
        super(context, R.style.f49685fp);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(homeContext, "homeContext");
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f364598f = homeContext;
        this.f364599g = listener;
        this.f364600h = "MicroMsg.WebSearch.EmojiSearchDialog";
        this.f364605p = "com.tencent.mm.Intent.ACTION_NET_STATS";
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.f364606q = 0L;
        x8.s0(this.f364601i);
        super.dismiss();
        Intent intent = new Intent(this.f364605p);
        intent.putExtra("ui", k.class.getSimpleName());
        intent.putExtra("opCode", 4);
        getContext().sendBroadcast(intent);
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        n nVar = this.f364603n;
        if (nVar != null) {
            nVar.f364622q = fi5.d.b(i16 / is4.a.g(nVar.f364612d.getContext()));
            nVar.f364618m.e(nVar.a(), nVar.f364622q);
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        View viewFindViewById;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorRotation;
        ViewPropertyAnimator duration;
        TextView textView;
        if (!this.f364602m) {
            dismiss();
            return;
        }
        View view = this.f364601i;
        if (view != null && (textView = (TextView) view.findViewById(R.id.odf)) != null) {
            textView.setText(R.string.bxv);
        }
        View view2 = this.f364601i;
        if (view2 != null && (viewFindViewById = view2.findViewById(R.id.f40426bz2)) != null && (viewPropertyAnimatorAnimate = viewFindViewById.animate()) != null && (viewPropertyAnimatorRotation = viewPropertyAnimatorAnimate.rotation(0.0f)) != null && (duration = viewPropertyAnimatorRotation.setDuration(200L)) != null) {
            duration.start();
        }
        o oVar = this.f364604o;
        if (oVar != null) {
            oVar.f364626g.animate().translationX(is4.a.B(oVar.I())).setDuration(300L).start();
        }
        this.f364602m = false;
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.addFlags(67108864);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(48);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setDimAmount(0.5f);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setWindowAnimations(R.style.f49605dq);
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.a7d, (ViewGroup) null);
        setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        viewInflate.findViewById(R.id.f40812df2).setOnTouchListener(new a(this));
        viewInflate.findViewById(R.id.f40426bz2).setOnClickListener(new b(this));
        ((ImageView) viewInflate.findViewById(R.id.meb)).setOnClickListener(new c(viewInflate));
        ((TextView) viewInflate.findViewById(R.id.odf)).setTextSize(0, is4.a.f(getContext(), R.dimen.f36662gz) * is4.a.m(getContext()));
        this.f364603n = new n(this, this.f364598f, this.f364599g, viewInflate);
        setOnShowListener(new d(this));
        setOnDismissListener(new e(this));
        setCancelable(true);
        this.f364601i = viewInflate;
        Intent intent = new Intent(this.f364605p);
        intent.putExtra("ui", k.class.getSimpleName());
        intent.putExtra("opCode", 3);
        getContext().sendBroadcast(intent);
    }

    public final void w(be3 shareContent, String str) {
        kotlin.jvm.internal.o.g(shareContent, "shareContent");
        m2.j(this.f364600h, "onSearchShare " + shareContent.toJSON() + '}', null);
        v.V(new f(this, shareContent, str));
    }

    public final void x(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        if (this.f364607r == null) {
            this.f364607r = r3.g(getContext(), getContext().getString(R.string.ggc), true, 0, new g(this));
        }
        r3 r3Var = this.f364607r;
        if (r3Var == null || r3Var.isShowing()) {
            return;
        }
        r3Var.show();
    }

    public final void y(xj5 emoticon, ae3 request, byte[] bArr) {
        kotlin.jvm.internal.o.g(emoticon, "emoticon");
        kotlin.jvm.internal.o.g(request, "request");
        boolean z16 = x8.f182599a;
        this.f364606q = SystemClock.elapsedRealtime();
        o1 o1Var = (o1) n0.c(o1.class);
        Context context = getContext();
        ef0 ef0Var = this.f364598f;
        ((j1) o1Var).fa(context, ef0Var.f398158o, emoticon.toByteArray(), null, ef0Var.f398160q, this.f364606q, bArr, new h(this, request));
    }
}
