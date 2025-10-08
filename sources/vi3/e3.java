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
public final class e3 implements ki3.r2 {

    /* renamed from: d, reason: collision with root package name */
    public final li3.a f382512d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f382513e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f382514f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f382515g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f382516h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f382517i;

    /* renamed from: m, reason: collision with root package name */
    public final Drawable f382518m;

    /* renamed from: n, reason: collision with root package name */
    public final Drawable f382519n;

    /* renamed from: o, reason: collision with root package name */
    public final int f382520o;

    /* renamed from: p, reason: collision with root package name */
    public final int f382521p;

    /* renamed from: q, reason: collision with root package name */
    public final int f382522q;

    /* renamed from: r, reason: collision with root package name */
    public final int f382523r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f382524s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f382525t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f382526u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f382527v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f382528w;

    /* renamed from: x, reason: collision with root package name */
    public float f382529x;

    /* renamed from: y, reason: collision with root package name */
    public int f382530y;

    public e3(li3.a kitContext, ViewGroup parent, ui3.z status) {
        kotlin.jvm.internal.o.g(kitContext, "kitContext");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f382512d = kitContext;
        this.f382513e = parent;
        this.f382514f = oh5.h.a(new o2(this));
        this.f382515g = oh5.h.a(new p2(this));
        this.f382516h = oh5.h.a(new r2(this));
        this.f382517i = oh5.h.a(new q2(this));
        this.f382518m = is4.a.i(parent.getContext(), R.drawable.f37889kd);
        this.f382519n = is4.a.i(parent.getContext(), R.drawable.f37890ke);
        this.f382520o = is4.a.d(parent.getContext(), R.color.BW_100_Alpha_0_5);
        this.f382521p = is4.a.d(parent.getContext(), R.color.f35393an);
        this.f382522q = is4.a.f(parent.getContext(), R.dimen.f36490c9);
        this.f382523r = is4.a.f(parent.getContext(), R.dimen.f36491ca);
        this.f382530y = 1;
    }

    public static final void a(e3 e3Var, TextView textView) {
        TextView textView2 = e3Var.f382528w;
        if (textView2 != null) {
            textView2.setTextColor(e3Var.f382520o);
        }
        TextView textView3 = e3Var.f382528w;
        if (textView3 != null) {
            textView3.setTextSize(0, e3Var.f382522q);
        }
        e3Var.f382528w = textView;
        if (textView != null) {
            textView.setTextColor(e3Var.f382521p);
        }
        if (textView != null) {
            textView.setTextSize(0, e3Var.f382523r);
        }
    }

    public final TextView b(String str) {
        TextView textView = new TextView(this.f382513e.getContext());
        textView.setText(str);
        return textView;
    }

    public final View c() {
        Object value = ((oh5.n) this.f382514f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final WeImageView d() {
        Object value = ((oh5.n) this.f382515g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WeImageView) value;
    }

    public final View e() {
        Object value = ((oh5.n) this.f382517i).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final ViewGroup f() {
        Object value = ((oh5.n) this.f382516h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ViewGroup) value;
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        z2 z2Var = new z2(this);
        li3.a aVar = this.f382512d;
        aVar.D3(13, z2Var);
        aVar.D3(10, new b3(this));
        aVar.E3(new d3(this));
        c().setOnClickListener(s2.f382715d);
        e().setBackground(this.f382519n);
        d().s(R.raw.icons_menu_beauty, R.color.f35611gt);
        ViewGroup viewGroup = this.f382513e;
        int iB = is4.a.b(viewGroup.getContext(), 30);
        f().setPadding(iB, 0, iB, 0);
        e().setOnClickListener(new u2(this));
        String strR = is4.a.r(viewGroup.getContext(), R.string.hmf);
        kotlin.jvm.internal.o.f(strR, "getString(...)");
        TextView textViewB = b(strR);
        textViewB.setTextColor(this.f382521p);
        textViewB.setTextSize(0, this.f382523r);
        textViewB.setGravity(17);
        textViewB.setOnClickListener(new v2(this));
        this.f382524s = textViewB;
        String strR2 = is4.a.r(viewGroup.getContext(), R.string.hmb);
        kotlin.jvm.internal.o.f(strR2, "getString(...)");
        TextView textViewB2 = b(strR2);
        int i16 = this.f382520o;
        textViewB2.setTextColor(i16);
        textViewB2.setGravity(17);
        float f16 = this.f382522q;
        textViewB2.setTextSize(0, f16);
        textViewB2.setOnClickListener(new w2(this));
        this.f382525t = textViewB2;
        String strR3 = is4.a.r(viewGroup.getContext(), R.string.hmc);
        kotlin.jvm.internal.o.f(strR3, "getString(...)");
        TextView textViewB3 = b(strR3);
        textViewB3.setTextColor(i16);
        textViewB3.setGravity(17);
        textViewB3.setTextSize(0, f16);
        textViewB3.setOnClickListener(new x2(this));
        this.f382526u = textViewB3;
        String strR4 = is4.a.r(viewGroup.getContext(), R.string.hma);
        kotlin.jvm.internal.o.f(strR4, "getString(...)");
        TextView textViewB4 = b(strR4);
        textViewB4.setTextColor(i16);
        textViewB4.setGravity(17);
        textViewB4.setTextSize(0, f16);
        textViewB4.setOnClickListener(new y2(this));
        this.f382527v = textViewB4;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
        layoutParams.gravity = 16;
        f().addView(this.f382524s, layoutParams);
        f().addView(this.f382525t, layoutParams);
        f().addView(this.f382526u, layoutParams);
        f().addView(this.f382527v, layoutParams);
        this.f382528w = this.f382524s;
    }
}
