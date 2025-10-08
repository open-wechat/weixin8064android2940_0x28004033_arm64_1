package wd1;

import android.content.Context;
import android.graphics.Color;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.wxmm.v2helper;

/* loaded from: classes8.dex */
public final class z1 implements b2, ib1.j0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.q1 f390781d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f390782e;

    /* renamed from: f, reason: collision with root package name */
    public final nb1.g f390783f;

    /* renamed from: g, reason: collision with root package name */
    public g2 f390784g;

    /* renamed from: h, reason: collision with root package name */
    public final int f390785h;

    /* renamed from: i, reason: collision with root package name */
    public int f390786i;

    /* renamed from: m, reason: collision with root package name */
    public int f390787m;

    /* renamed from: n, reason: collision with root package name */
    public final View f390788n;

    /* renamed from: o, reason: collision with root package name */
    public final View f390789o;

    public z1(com.tencent.mm.plugin.appbrand.jsapi.q1 q1Var, String str, Context context, int i16, nb1.g windowAndroid) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(windowAndroid, "windowAndroid");
        this.f390781d = q1Var;
        this.f390782e = context;
        this.f390783f = windowAndroid;
        int iA = lk.a(context, v2helper.VOIP_ENC_HEIGHT_LV1);
        iA = iA < i16 ? i16 : iA;
        this.f390785h = iA;
        this.f390786i = d();
        if (q1Var == null) {
            m2.s("Luggage.FULL.DialogExplainDialog", "<init> get NULL webviewOpener", null);
        }
        this.f390787m = 2;
        View viewInflate = View.inflate(context, R.layout.f44158fs, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f390789o = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.kug);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f390788n = viewFindViewById;
        viewFindViewById.setMinimumHeight(iA);
        viewFindViewById.addOnLayoutChangeListener(new w1(this));
        View viewFindViewById2 = viewInflate.findViewById(R.id.kuh);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        qd1.m.f335553l.a(imageView, (4090 & 2) != 0 ? null : null, (4090 & 4) != 0 ? null : null, (4090 & 8) != 0 ? false : false, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : null, (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : 17, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? Integer.valueOf(R.dimen.f36490c9) : null);
        imageView.setOnClickListener(new x1(this));
        View viewFindViewById3 = viewInflate.findViewById(R.id.kuj);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        ((TextView) viewFindViewById3).setText(viewInflate.getContext().getText(R.string.a3c));
        View viewFindViewById4 = viewInflate.findViewById(R.id.kui);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        textView.setText(bd1.d.a(str, false, new y1(this)));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setLinkTextColor(Color.parseColor("#FF576B95"));
        g4.o1.d(textView);
    }

    @Override // wd1.b2
    public boolean a() {
        return false;
    }

    public final void b() {
        Object systemService = this.f390782e.getSystemService("window");
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager != null) {
            i2 i2Var = i2.f390674a;
            Context context = this.f390789o.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            i2Var.a(context, this.f390789o, null, windowManager.getDefaultDisplay().getRotation(), this.f390783f, false);
        }
    }

    @Override // wd1.b2
    public boolean c() {
        return true;
    }

    @Override // android.content.DialogInterface
    public void cancel() {
    }

    public final int d() {
        int i16 = (int) (r0.getResources().getDisplayMetrics().heightPixels * (2 == this.f390782e.getResources().getConfiguration().orientation ? 1.0f : 0.75f));
        m2.j("Luggage.FULL.DialogExplainDialog", "calculateMaxHeight, maxHeight: " + i16, null);
        return i16;
    }

    @Override // android.content.DialogInterface
    public void dismiss() {
        g2 g2Var = this.f390784g;
        if (g2Var != null) {
            g2Var.c(this);
        }
    }

    public final void e(int i16) {
        this.f390787m = i16;
        Context context = this.f390782e;
        View view = this.f390789o;
        if (i16 == 1) {
            Object obj = u3.j.f369215a;
            view.setBackground(u3.e.b(context, R.drawable.f37662ea));
        } else {
            if (i16 != 2) {
                return;
            }
            Object obj2 = u3.j.f369215a;
            view.setBackground(u3.e.b(context, R.drawable.e_));
        }
    }

    @Override // wd1.b2
    public boolean f() {
        return true;
    }

    @Override // wd1.b2
    public View getContentView() {
        return this.f390789o;
    }

    @Override // wd1.b2
    public int getPosition() {
        return this.f390787m;
    }

    @Override // ib1.i0
    public void l(com.tencent.mm.plugin.appbrand.y component) {
        kotlin.jvm.internal.o.g(component, "component");
        e(this.f390787m);
        ((c0) u(component)).b(this);
    }

    @Override // wd1.b2
    public void m() {
        qd1.a.a(this.f390789o);
    }

    @Override // wd1.b2
    public void n(g2 g2Var) {
        this.f390784g = g2Var;
        b();
    }

    @Override // wd1.b2
    public void onCancel() {
    }

    @Override // wd1.b2
    public void r(int i16) {
        b();
        this.f390786i = d();
    }
}
