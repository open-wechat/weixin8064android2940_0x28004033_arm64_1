package ws1;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class g extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f416854d;

    /* renamed from: e, reason: collision with root package name */
    public final View f416855e;

    /* renamed from: f, reason: collision with root package name */
    public final View f416856f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f416857g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f416858h;

    /* renamed from: i, reason: collision with root package name */
    public final View f416859i;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f416860m;

    /* renamed from: n, reason: collision with root package name */
    public final Button f416861n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f416862o;

    /* renamed from: p, reason: collision with root package name */
    public final LinearLayout f416863p;

    /* renamed from: q, reason: collision with root package name */
    public final TextView f416864q;

    /* renamed from: r, reason: collision with root package name */
    public final TextView f416865r;

    /* renamed from: s, reason: collision with root package name */
    public final TextView f416866s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f416867t;

    /* renamed from: u, reason: collision with root package name */
    public final TextView f416868u;

    /* renamed from: v, reason: collision with root package name */
    public final TextView f416869v;

    /* renamed from: w, reason: collision with root package name */
    public final TextView f416870w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ h f416871x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, View view) {
        super(view);
        this.f416871x = hVar;
        this.f416854d = view;
        this.f416855e = view.findViewById(R.id.f43027me4);
        ((TextView) view.findViewById(R.id.h0i)).setOnClickListener(new a(this, hVar));
        this.f416856f = view.findViewById(R.id.me8);
        this.f416857g = (TextView) view.findViewById(R.id.men);
        ImageView imageView = (ImageView) view.findViewById(R.id.mdv);
        this.f416858h = imageView;
        imageView.setOnClickListener(new b(this, hVar));
        this.f416859i = view.findViewById(R.id.mfe);
        this.f416860m = (ImageView) view.findViewById(R.id.f39963a15);
        Button button = (Button) view.findViewById(R.id.hh9);
        this.f416861n = button;
        button.setOnClickListener(new c(this, hVar));
        this.f416862o = (TextView) view.findViewById(R.id.a1p);
        this.f416863p = (LinearLayout) view.findViewById(R.id.f39965a21);
        this.f416864q = (TextView) view.findViewById(R.id.a1x);
        this.f416865r = (TextView) view.findViewById(R.id.gkx);
        this.f416866s = (TextView) view.findViewById(R.id.f41621go0);
        this.f416867t = (TextView) view.findViewById(R.id.gpg);
        this.f416868u = (TextView) view.findViewById(R.id.l5k);
        this.f416869v = (TextView) view.findViewById(R.id.l5w);
        this.f416870w = (TextView) view.findViewById(R.id.qeu);
    }

    public final void h(int i16) {
        h hVar = this.f416871x;
        Button button = this.f416861n;
        if (i16 == R.string.g1c) {
            button.setBackgroundResource(R.drawable.f37863jo);
            Context context = hVar.f416872d;
            Object obj = u3.j.f369215a;
            button.setTextColor(u3.f.a(context, R.color.aaw));
        } else {
            button.setBackgroundResource(R.drawable.f37871jy);
            Context context2 = hVar.f416872d;
            Object obj2 = u3.j.f369215a;
            button.setTextColor(u3.f.a(context2, R.color.Brand_90));
        }
        button.setText(i16);
    }
}
