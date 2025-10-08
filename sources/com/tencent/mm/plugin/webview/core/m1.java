package com.tencent.mm.plugin.webview.core;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public final class m1 {

    /* renamed from: c, reason: collision with root package name */
    public static Pattern f171857c;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f171859e;

    /* renamed from: a, reason: collision with root package name */
    public static final m1 f171855a = new m1();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f171856b = oh5.h.a(h1.f171815d);

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f171858d = oh5.h.a(l1.f171850d);

    public final String a(String str) {
        if (str == null) {
            return null;
        }
        if (f171857c == null) {
            Pattern patternCompile = Pattern.compile((String) ((oh5.n) f171856b).getValue());
            if (patternCompile == null) {
                return null;
            }
            f171857c = patternCompile;
        }
        Pattern pattern = f171857c;
        Matcher matcher = pattern != null ? pattern.matcher(str) : null;
        if (matcher != null && matcher.find()) {
            String strT = ((r4) ((oh5.n) f171858d).getValue()).t("AdWUID", "");
            kotlin.jvm.internal.o.f(strT, "decodeString(...)");
            if (!wk5.n0.K(strT)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewAdHelper", "getCustomHeaders wuid=" + strT + ", url=" + str, null);
                b(6L);
                return "Wuid:".concat(strT);
            }
            b(7L);
            if (!f171859e) {
                f171859e = true;
                b(0L);
                String PROCESS_MAIN = z9.f182649a;
                kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
                com.tencent.mm.ipcinvoker.f.a(PROCESS_MAIN, IPCVoid.f64407d, j1.f171826d, k1.f171836d);
            }
        }
        return null;
    }

    public final void b(long j16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1931L, j16, 1L, false);
    }
}
