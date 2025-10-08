package com.tencent.mm.plugin.wallet_core.utils;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final u0 f170955a = new u0();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f170956b = new LinkedHashMap();

    /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final oh5.l b(int r18, java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.utils.u0.b(int, java.lang.String, java.lang.String):oh5.l");
    }

    public final void a(String str, WCPaySessionInfoRecorder$JsApiPayInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        if (str == null) {
            return;
        }
        m2.j("MicroMsg.WCPaySessionInfoRecorder", "update chatType=" + info.f170804d + ", sendType=" + info.f170805e + " for " + str, null);
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        kotlin.jvm.internal.o.f(stackTrace, "getStackTrace(...)");
        ArrayList arrayList = new ArrayList();
        int length = stackTrace.length;
        for (int i16 = 0; i16 < length; i16++) {
            StackTraceElement stackTraceElement = stackTrace[i16];
            String className = stackTraceElement.getClassName();
            kotlin.jvm.internal.o.f(className, "getClassName(...)");
            if (wk5.n0.y(className, "com.tencent", false)) {
                arrayList.add(stackTraceElement);
            }
        }
        m2.j("MicroMsg.WCPaySessionInfoRecorder", ph5.n0.e0(arrayList, "\n", null, null, 0, null, s0.f170949d, 30, null), null);
        if (info.f170805e == r0.f170944g) {
            if (info.f170804d == m0.f170897g) {
                m2.j("MicroMsg.WCPaySessionInfoRecorder", "sendType == .enterprise correction: chatType single", null);
                info.f170804d = m0.f170898h;
            }
            if (info.f170804d == m0.f170899i) {
                m2.j("MicroMsg.WCPaySessionInfoRecorder", "sendType == .enterprise correction: chatType group", null);
                info.f170804d = m0.f170900m;
            }
            if (info.f170804d == m0.f170901n) {
                m2.j("MicroMsg.WCPaySessionInfoRecorder", "sendType == .enterprise correction: chatType timeline", null);
                info.f170804d = m0.f170902o;
            }
        }
        m0 m0Var = info.f170804d;
        m0 m0Var2 = m0.f170896f;
        if (m0Var == m0Var2) {
            r0 r0Var = info.f170805e;
            r0 r0Var2 = r0.f170943f;
            if (r0Var != r0Var2) {
                m2.j("MicroMsg.WCPaySessionInfoRecorder", "chatType == .unknown correction: sendType from " + info.f170805e + " to unknown", null);
                info.f170805e = r0Var2;
            }
        }
        if (info.f170805e == r0.f170943f && info.f170804d != m0Var2) {
            m2.j("MicroMsg.WCPaySessionInfoRecorder", "sendType == .unknown correction: sendType from " + info.f170804d + " to unknown", null);
            info.f170804d = m0Var2;
        }
        f170956b.put(str, info);
    }
}
