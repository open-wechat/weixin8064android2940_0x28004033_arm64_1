package com.tencent.mm.minigame;

import android.content.Context;
import android.text.TextUtils;
import c70.u2;
import com.tencent.mm.app.k4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.shadow.dynamic.host.HostOpenPathDelegate;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.io.IOException;
import java.util.Map;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes8.dex */
public final class r extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1519;
    public static final String NAME = "operateWVA";

    /* renamed from: g */
    public static boolean f65074g = true;

    /* renamed from: h */
    public static i f65075h;

    /* renamed from: i */
    public static boolean f65076i;

    public static final Object C(r rVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var, String str, Map map, Continuation continuation) {
        rVar.getClass();
        int iHashCode = str.hashCode();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (iHashCode != -600527294) {
            if (iHashCode == 3127582) {
                if (!str.equals("exit") || (objG = rVar.H(c0Var, continuation)) != uh5.a.f373049d) {
                    return f0Var;
                }
                return objG;
            }
            if (iHashCode != 2090862380 || !str.equals("bootFramework")) {
                return f0Var;
            }
        } else if (!str.equals("autoLaunch")) {
            return f0Var;
        }
        Object objG = rVar.G(c0Var, continuation);
        if (objG != uh5.a.f373049d) {
            return f0Var;
        }
        return objG;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0198 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object D(com.tencent.mm.minigame.r r20, com.tencent.mm.plugin.appbrand.service.c0 r21, java.lang.String r22, java.util.Map r23, kotlin.coroutines.Continuation r24) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 627
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.minigame.r.D(com.tencent.mm.minigame.r, com.tencent.mm.plugin.appbrand.service.c0, java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:197:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:289:? A[RETURN, SYNTHETIC] */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l r19, org.json.JSONObject r20, int r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 876
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.minigame.r.A(com.tencent.mm.plugin.appbrand.jsapi.l, org.json.JSONObject, int):void");
    }

    public final void E() throws IOException {
        u2 u2Var = (u2) bv4.n0.c(u2.class);
        Context context = a3.f181960a;
        ((com.tencent.mm.feature.performance.s) u2Var).getClass();
        String strC = k4.c(context, "com.tencent.mm_isolated_process2", "wva_sandbox_crash");
        kotlin.jvm.internal.o.f(strC, "buildIsolatedJavaCrashPath(...)");
        u2 u2Var2 = (u2) bv4.n0.c(u2.class);
        Context context2 = a3.f181960a;
        ((com.tencent.mm.feature.performance.s) u2Var2).getClass();
        String strD = k4.d(context2, "com.tencent.mm_isolated_process2", "wva_sandbox_crash");
        kotlin.jvm.internal.o.f(strD, "buildIsolatedNativeCrashPath(...)");
        of5.s sVar = of5.s.f319413b;
        HostOpenPathDelegate.addHostOpenPath("javaDump", strC);
        HostOpenPathDelegate.addHostOpenPath("nativeDump", strD);
    }

    public final String F(int i16, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(c1.j(new oh5.l("errno", Integer.valueOf(i16)), new oh5.l(StateEvent.Name.MESSAGE, str)));
        String str2 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        try {
            jSONObject.put("errno", 4);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        String strU = u(str2, jSONObject);
        kotlin.jvm.internal.o.f(strU, "makeReturnJson(...)");
        return strU;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f0 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object G(com.tencent.mm.plugin.appbrand.service.c0 r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.minigame.r.G(com.tencent.mm.plugin.appbrand.service.c0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object H(com.tencent.mm.plugin.appbrand.service.c0 r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.tencent.mm.minigame.q
            if (r0 == 0) goto L13
            r0 = r7
            com.tencent.mm.minigame.q r0 = (com.tencent.mm.minigame.q) r0
            int r1 = r0.f65066f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f65066f = r1
            goto L18
        L13:
            com.tencent.mm.minigame.q r0 = new com.tencent.mm.minigame.q
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f65064d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f65066f
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L30
            if (r2 != r3) goto L28
            kotlin.ResultKt.throwOnFailure(r7)
            goto L47
        L28:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L30:
            kotlin.ResultKt.throwOnFailure(r7)
            of5.s r7 = of5.s.f319413b
            java.lang.String r6 = r6.getAppId()
            java.lang.String r2 = "getAppId(...)"
            kotlin.jvm.internal.o.f(r6, r2)
            r0.f65066f = r3
            java.lang.Object r6 = r7.l(r6, r4, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            of5.s r6 = of5.s.f319413b
            java.lang.String r7 = "CoverView"
            r6.m(r7, r4)
            java.lang.String r7 = "Component"
            r6.m(r7, r4)
            java.lang.String r7 = "Storage"
            r6.m(r7, r4)
            java.lang.String r7 = "HostPath"
            r6.m(r7, r4)
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.minigame.r.H(com.tencent.mm.plugin.appbrand.service.c0, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
