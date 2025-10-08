package com.tencent.mm.plugin.webview.core;

import com.tencent.mapsdk.internal.rv;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* loaded from: classes6.dex */
public final class g1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f171807a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f171808b = oh5.h.a(new a1(this));

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f171809c = oh5.h.a(f1.f171801d);

    public g1(long j16) {
        this.f171807a = j16;
    }

    public static final String a(g1 g1Var, String str) throws UnsupportedEncodingException {
        g1Var.getClass();
        if (str == null) {
            return "";
        }
        if (str.length() > 1000) {
            str = str.substring(0, 1000);
            kotlin.jvm.internal.o.f(str, "substring(...)");
        }
        String strEncode = URLEncoder.encode(str, rv.f32703b);
        kotlin.jvm.internal.o.f(strEncode, "encode(...)");
        return strEncode;
    }

    public final long b() {
        return ((Number) ((oh5.n) this.f171808b).getValue()).longValue();
    }

    public final void c(int i16, String str, String str2, String str3, int i17, int i18, boolean z16) {
        if (d() && str2 != null) {
            ((rd5.t0) rd5.t0.f344539d).h(new c1(str2, i16, this, str, z16, str3, i17, i18), "MicroMsg.WebPageErrorMonitor");
        }
    }

    public final boolean d() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if ((com.tencent.mm.sdk.platformtools.m2.g() <= 1 && vs4.c.a()) || b() == 0 || b() == -1) {
            return true;
        }
        if (b() > 0) {
            oh5.g gVar = this.f171809c;
            return ((Number) ((oh5.n) gVar).getValue()).longValue() > 0 && b() % ((Number) ((oh5.n) gVar).getValue()).longValue() == 0;
        }
        return false;
    }
}
