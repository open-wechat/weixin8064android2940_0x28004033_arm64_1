package vi3;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class i5 implements ki3.r2 {

    /* renamed from: d, reason: collision with root package name */
    public final li3.a f382570d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f382571e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f382572f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f382573g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f382574h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f382575i;

    /* renamed from: m, reason: collision with root package name */
    public final Drawable f382576m;

    /* renamed from: n, reason: collision with root package name */
    public final int f382577n;

    /* renamed from: o, reason: collision with root package name */
    public final int f382578o;

    /* renamed from: p, reason: collision with root package name */
    public final int f382579p;

    /* renamed from: q, reason: collision with root package name */
    public final int f382580q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f382581r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f382582s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f382583t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f382584u;

    /* renamed from: v, reason: collision with root package name */
    public float f382585v;

    /* renamed from: w, reason: collision with root package name */
    public int f382586w;

    public i5(li3.a kitContext, ViewGroup parent, ui3.z status) {
        kotlin.jvm.internal.o.g(kitContext, "kitContext");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f382570d = kitContext;
        this.f382571e = parent;
        this.f382572f = oh5.h.a(new e5(this));
        this.f382573g = oh5.h.a(new f5(this));
        this.f382574h = oh5.h.a(new h5(this));
        this.f382575i = oh5.h.a(new g5(this));
        this.f382576m = is4.a.i(parent.getContext(), R.drawable.f37890ke);
        this.f382577n = is4.a.d(parent.getContext(), R.color.BW_100_Alpha_0_5);
        this.f382578o = is4.a.d(parent.getContext(), R.color.f35393an);
        this.f382579p = is4.a.f(parent.getContext(), R.dimen.f36490c9);
        this.f382580q = is4.a.f(parent.getContext(), R.dimen.f36491ca);
        this.f382586w = 3;
    }

    public static final void a(i5 i5Var, TextView textView) {
        TextView textView2 = i5Var.f382584u;
        if (textView2 != null) {
            textView2.setTextColor(i5Var.f382577n);
        }
        TextView textView3 = i5Var.f382584u;
        if (textView3 != null) {
            textView3.setTextSize(0, i5Var.f382579p);
        }
        i5Var.f382584u = textView;
        if (textView != null) {
            textView.setTextColor(i5Var.f382578o);
        }
        if (textView != null) {
            textView.setTextSize(0, i5Var.f382580q);
        }
    }

    public final View b() {
        Object value = ((oh5.n) this.f382572f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final WeImageView c() {
        Object value = ((oh5.n) this.f382573g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WeImageView) value;
    }

    public final ViewGroup d() {
        Object value = ((oh5.n) this.f382574h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ViewGroup) value;
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        t4 t4Var = new t4(this);
        li3.a aVar = this.f382570d;
        aVar.D3(14, t4Var);
        aVar.D3(10, new v4(this));
        aVar.E3(new x4(this));
        b().setOnClickListener(y4.f382797d);
        oh5.g gVar = this.f382575i;
        Object value = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((View) value).setBackground(this.f382576m);
        c().s(R.raw.icons_menu_ratio_16_9, R.color.f35611gt);
        ViewGroup viewGroup = this.f382571e;
        int iB = is4.a.b(viewGroup.getContext(), 55);
        d().setPadding(iB, 0, iB, 0);
        Object value2 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((View) value2).setOnClickListener(new a5(this));
        String strR = is4.a.r(viewGroup.getContext(), R.string.hmh);
        kotlin.jvm.internal.o.f(strR, "getString(...)");
        TextView textView = new TextView(viewGroup.getContext());
        textView.setText(strR);
        int i16 = this.f382577n;
        textView.setTextColor(i16);
        textView.setGravity(8388627);
        float f16 = this.f382579p;
        textView.setTextSize(0, f16);
        textView.setOnClickListener(new b5(this));
        this.f382581r = textView;
        String strR2 = is4.a.r(viewGroup.getContext(), R.string.hmi);
        kotlin.jvm.internal.o.f(strR2, "getString(...)");
        TextView textView2 = new TextView(viewGroup.getContext());
        textView2.setText(strR2);
        textView2.setTextColor(i16);
        textView2.setGravity(17);
        textView2.setTextSize(0, f16);
        textView2.setOnClickListener(new c5(this));
        this.f382582s = textView2;
        String strR3 = is4.a.r(viewGroup.getContext(), R.string.hmg);
        kotlin.jvm.internal.o.f(strR3, "getString(...)");
        TextView textView3 = new TextView(viewGroup.getContext());
        textView3.setText(strR3);
        textView3.setTextColor(this.f382578o);
        textView3.setGravity(8388629);
        textView3.setTextSize(0, this.f382580q);
        textView3.setOnClickListener(new d5(this));
        this.f382583t = textView3;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
        layoutParams.gravity = 16;
        d().addView(this.f382581r, layoutParams);
        d().addView(this.f382582s, layoutParams);
        d().addView(this.f382583t, layoutParams);
        this.f382584u = this.f382583t;
    }
}
