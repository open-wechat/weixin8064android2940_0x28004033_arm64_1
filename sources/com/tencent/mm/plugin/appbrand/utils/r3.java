package com.tencent.mm.plugin.appbrand.utils;

import android.content.Context;
import android.text.TextPaint;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.ui.oj;

/* loaded from: classes8.dex */
public final class r3 implements ue.z {

    /* renamed from: b */
    public static final /* synthetic */ ki5.v[] f85289b = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(r3.class, "forceIsFoldableDevice", "getForceIsFoldableDevice()Z", 0))};

    /* renamed from: a */
    public static final r3 f85288a = new r3();

    /* renamed from: c */
    public static final ue.s f85290c = new ue.s(Boolean.FALSE);

    @Override // ue.z
    public boolean a() {
        return oj.v();
    }

    @Override // ue.z
    public int b(int i16) {
        return oj.d(i16);
    }

    @Override // ue.z
    public int c(Context context) {
        return oj.p(context);
    }

    @Override // ue.z
    public int d(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        try {
            return fi5.d.b(r5.getDimensionPixelSize(r5.getIdentifier("status_bar_height", "dimen", Platform.ANDROID)) * (js4.e.f() / context.getApplicationContext().getResources().getDisplayMetrics().density));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageUIUtilsBridge", "getStableStatusBarHeight e=" + th6, null);
            return 0;
        }
    }

    @Override // ue.z
    public boolean e() {
        if (!oj.Q()) {
            if (!((Boolean) f85290c.b(this, f85289b[0])).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @Override // ue.z
    public boolean f() {
        return oj.y() || oj.T();
    }

    @Override // ue.z
    public void g(TextPaint textPaint) {
        oj.p0(textPaint);
    }

    @Override // ue.z
    public boolean h(Context context) {
        return oj.u(context, false);
    }

    @Override // ue.z
    public boolean i(String str) {
        k6 k6VarB = com.tencent.mm.plugin.appbrand.l.b(str);
        if (k6VarB == null || k6VarB.a0() == null) {
            return oj.C();
        }
        HalfScreenConfig halfScreenConfig = k6VarB.a0().D1;
        kotlin.jvm.internal.o.f(halfScreenConfig, "halfScreenConfig");
        if (halfScreenConfig.c() && halfScreenConfig.f72940h) {
            return false;
        }
        return oj.C();
    }

    @Override // ue.z
    public boolean isDarkMode() {
        return oj.C();
    }
}
