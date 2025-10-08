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
public final class y3 implements ki3.r2 {
    public kotlinx.coroutines.q2 A;
    public int B;
    public float C;

    /* renamed from: d, reason: collision with root package name */
    public final li3.a f382777d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f382778e;

    /* renamed from: f, reason: collision with root package name */
    public final ui3.z f382779f;

    /* renamed from: g, reason: collision with root package name */
    public int f382780g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f382781h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f382782i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f382783m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f382784n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f382785o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f382786p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f382787q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f382788r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f382789s;

    /* renamed from: t, reason: collision with root package name */
    public final Drawable f382790t;

    /* renamed from: u, reason: collision with root package name */
    public final Drawable f382791u;

    /* renamed from: v, reason: collision with root package name */
    public final int f382792v;

    /* renamed from: w, reason: collision with root package name */
    public final int f382793w;

    /* renamed from: x, reason: collision with root package name */
    public final int f382794x;

    /* renamed from: y, reason: collision with root package name */
    public final int f382795y;

    /* renamed from: z, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f382796z;

    public y3(li3.a kitContext, ViewGroup parent, ui3.z status) {
        kotlin.jvm.internal.o.g(kitContext, "kitContext");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f382777d = kitContext;
        this.f382778e = parent;
        this.f382779f = status;
        this.f382780g = -1;
        this.f382781h = oh5.h.a(new x3(this));
        this.f382782i = oh5.h.a(new g3(this));
        this.f382783m = oh5.h.a(new s3(this));
        this.f382784n = oh5.h.a(new u3(this));
        this.f382785o = oh5.h.a(new t3(this));
        this.f382790t = is4.a.i(parent.getContext(), R.drawable.f37889kd);
        this.f382791u = is4.a.i(parent.getContext(), R.drawable.f37890ke);
        this.f382792v = is4.a.d(parent.getContext(), R.color.BW_100_Alpha_0_5);
        this.f382793w = is4.a.d(parent.getContext(), R.color.f35393an);
        is4.a.b(parent.getContext(), 28);
        this.f382794x = is4.a.f(parent.getContext(), R.dimen.f36490c9);
        this.f382795y = is4.a.f(parent.getContext(), R.dimen.f36491ca);
        this.f382796z = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(kotlinx.coroutines.r3.a(null, 1, null)));
    }

    public static final void a(y3 y3Var, TextView textView) {
        TextView textView2 = y3Var.f382789s;
        if (textView2 != null) {
            textView2.setTextColor(y3Var.f382792v);
        }
        TextView textView3 = y3Var.f382789s;
        if (textView3 != null) {
            textView3.setTextSize(0, y3Var.f382794x);
        }
        y3Var.f382789s = textView;
        if (textView != null) {
            textView.setTextColor(y3Var.f382793w);
        }
        if (textView != null) {
            textView.setTextSize(0, y3Var.f382795y);
        }
    }

    public final void b(int i16, int i17, int i18) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMenuCountDownPlugin", "changeLocation >> " + i17 + ", " + i18, null);
        this.f382780g = i16;
        g().post(new f3(this, i17, i18));
    }

    public final View c() {
        Object value = this.f382782i.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final WeImageView d() {
        Object value = ((oh5.n) this.f382783m).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WeImageView) value;
    }

    public final View e() {
        Object value = ((oh5.n) this.f382785o).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final ViewGroup f() {
        Object value = ((oh5.n) this.f382784n).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final TextView g() {
        Object value = this.f382781h.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0010  */
    @Override // ki3.r2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAttach() {
        /*
            r9 = this;
            kotlinx.coroutines.q2 r0 = r9.A
            if (r0 == 0) goto L10
            r1 = 0
            if (r0 == 0) goto Le
            boolean r0 = r0.a()
            if (r0 != 0) goto Le
            r1 = 1
        Le:
            if (r1 == 0) goto L1b
        L10:
            li3.a r0 = r9.f382777d
            r1 = 9
            boolean r0 = r0.B3(r1)
            if (r0 != 0) goto L1b
            return
        L1b:
            li3.a r1 = r9.f382777d
            r2 = 9
            r3 = 1
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r0 = "PARAM_1_INT"
            int r5 = r9.B
            r4.putInt(r0, r5)
            r5 = 0
            r6 = 0
            r7 = 24
            r8 = 0
            li3.a.J3(r1, r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vi3.y3.onAttach():void");
    }

    @Override // ki3.r2
    public void release() {
        kotlinx.coroutines.q2 q2Var = this.A;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.y0.e(this.f382796z, null, 1, null);
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        h3 h3Var = new h3(this);
        li3.a aVar = this.f382777d;
        aVar.D3(15, h3Var);
        aVar.D3(10, new j3(this));
        aVar.E3(new l3(this));
        c().setOnClickListener(m3.f382625d);
        e().setBackground(this.f382791u);
        d().s(R.raw.icons_menu_countdown, R.color.f35611gt);
        ViewGroup viewGroup = this.f382778e;
        int iB = is4.a.b(viewGroup.getContext(), 55);
        f().setPadding(iB, 0, iB, 0);
        e().setOnClickListener(new o3(this));
        String strR = is4.a.r(viewGroup.getContext(), R.string.hmf);
        kotlin.jvm.internal.o.f(strR, "getString(...)");
        TextView textView = new TextView(viewGroup.getContext());
        textView.setText(strR);
        textView.setTextColor(this.f382793w);
        textView.setTextSize(0, this.f382795y);
        textView.setGravity(8388627);
        textView.setOnClickListener(new p3(this));
        this.f382786p = textView;
        String strR2 = is4.a.r(viewGroup.getContext(), R.string.hme);
        kotlin.jvm.internal.o.f(strR2, "getString(...)");
        TextView textView2 = new TextView(viewGroup.getContext());
        textView2.setText(strR2);
        int i16 = this.f382792v;
        textView2.setTextColor(i16);
        textView2.setGravity(17);
        float f16 = this.f382794x;
        textView2.setTextSize(0, f16);
        textView2.setOnClickListener(new q3(this));
        this.f382787q = textView2;
        String strR3 = is4.a.r(viewGroup.getContext(), R.string.hmd);
        kotlin.jvm.internal.o.f(strR3, "getString(...)");
        TextView textView3 = new TextView(viewGroup.getContext());
        textView3.setText(strR3);
        textView3.setTextColor(i16);
        textView3.setGravity(8388629);
        textView3.setTextSize(0, f16);
        textView3.setOnClickListener(new r3(this));
        this.f382788r = textView3;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
        layoutParams.gravity = 16;
        f().addView(this.f382786p, layoutParams);
        f().addView(this.f382787q, layoutParams);
        f().addView(this.f382788r, layoutParams);
        this.f382789s = this.f382786p;
    }
}
