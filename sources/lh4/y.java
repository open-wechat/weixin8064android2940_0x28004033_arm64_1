package lh4;

import com.tencent.mm.app.k2;
import com.tencent.mm.plugin.appbrand.appcache.u3;
import com.tencent.mm.plugin.appbrand.appcache.v3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y3;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import kh4.x0;
import kotlin.coroutines.Continuation;
import ph5.c1;
import ph5.o1;

/* loaded from: classes6.dex */
public abstract class y extends kh4.w {
    public static final k I = new k(null);

    /* renamed from: J */
    public static final Set f298239J = o1.a("transfer-encoding");
    public static final y3 K;
    public static final oh5.g L;
    public static final oh5.g M;
    public static final b N;
    public static final b P;
    public static final b Q;
    public static final b R;
    public static final Map S;
    public static de5.c T;
    public static final HashMap U;
    public final String C = "MicroMsg.WebPrefetcherJsEngine";
    public final ConcurrentLinkedDeque D = new ConcurrentLinkedDeque();
    public final oh5.g E = oh5.h.a(x.f298238d);
    public final x0 F;
    public final k2 G;
    public final HashMap H;

    static {
        r4 r4VarH = r4.H("__WebPrefetchLocalData__");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        K = new y3(r4VarH, 15552000L);
        L = oh5.h.a(i.f298206d);
        M = oh5.h.a(j.f298207d);
        N = new b("wcf://WebPrefetchContent/");
        P = new b("wcf://WebPrefetchResource/");
        Q = new b("wcf://WebPrefetchManifest/");
        R = new b("wcf://WebPrefetchResConfig/");
        S = c1.j(new oh5.l("js", "application/javascript"), new oh5.l("json", "application/json"));
        U = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public y() {
        /*
            Method dump skipped, instructions count: 562
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lh4.y.<init>():void");
    }

    @Override // kh4.w
    public lf0.g M0(String type) {
        kotlin.jvm.internal.o.g(type, "type");
        Object value = ((oh5.n) this.f289560t).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        lf0.g gVarA = ((lf0.g) value).a("client").a(type);
        kotlin.jvm.internal.o.f(gVarA, "getJSONObject(...)");
        return gVarA;
    }

    @Override // kh4.w
    public u3 N0() {
        return (u3) this.E.getValue();
    }

    public final u3 R0(String str, boolean z16) {
        kh4.n nVar = kh4.w.f289556y;
        return kh4.n.b(nVar, nVar.a("prefetcher/" + str + ".wspkg", ih4.z.f270130a.k() == 1, ih4.z.i(str), str), new l(str, this), null, z16, 4, null);
    }

    public final void S0(u3 u3Var, String appId, di5.l lVar) {
        if (appId == null || appId.length() == 0) {
            return;
        }
        kotlin.jvm.internal.o.g(appId, "appId");
        String strConcat = "_prefetcher_".concat(appId);
        HashMap map = this.H;
        if (map.containsKey(strConcat)) {
            Object obj = map.get(strConcat);
            kotlin.jvm.internal.o.d(obj);
            com.tencent.mm.plugin.appbrand.jsruntime.r rVarJ0 = J0(((Number) obj).intValue());
            if (rVarJ0 != null) {
                if (lVar != null) {
                    lVar.invoke(rVarJ0);
                    return;
                }
                return;
            }
        }
        String strD = v3.d(u3Var, "/prefetcher.js");
        if (!(strD.length() > 0)) {
            m2.s(this.C, "createPrefetcherJsContext prefetcherJs is empty, appId: ".concat(appId), null);
            return;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.r rVarF0 = F0();
        new jh4.v(new m(strConcat, appId, this)).a(rVarF0);
        new jh4.q(new v(this, appId)).a(rVarF0);
        kh4.w.L0(this, rVarF0, "WebPrefetcher#".concat(appId), "prefetcher", null, new kh4.i(appId, M0("prefetcher").getLong("idKey")), 8, null);
        ((com.tencent.mm.plugin.appbrand.jsruntime.n) rVarF0).evaluateJavascript(strD, new o(this, strConcat, rVarF0, appId, "/prefetcher.js", lVar));
    }

    public final Object T0(a aVar, String str, List list, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        U0(aVar, str, list, new t(nVar));
        Object objA = nVar.a();
        uh5.a aVar2 = uh5.a.f373049d;
        return objA;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0113 A[Catch: Exception -> 0x01b5, TryCatch #2 {Exception -> 0x01b5, blocks: (B:114:0x00bb, B:125:0x00f2, B:127:0x0107, B:133:0x0113, B:142:0x0125, B:158:0x01a0, B:160:0x01a4, B:162:0x01a9, B:156:0x019b, B:135:0x0118, B:123:0x00ce, B:119:0x00c6), top: B:175:0x00bb, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0189 A[Catch: Exception -> 0x01ad, TryCatch #0 {Exception -> 0x01ad, blocks: (B:146:0x015d, B:149:0x0166, B:150:0x016c, B:151:0x0173, B:153:0x0189, B:154:0x0192), top: B:172:0x015d }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0192 A[Catch: Exception -> 0x01ad, TRY_LEAVE, TryCatch #0 {Exception -> 0x01ad, blocks: (B:146:0x015d, B:149:0x0166, B:150:0x016c, B:151:0x0173, B:153:0x0189, B:154:0x0192), top: B:172:0x015d }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01a0 A[Catch: Exception -> 0x01b5, TryCatch #2 {Exception -> 0x01b5, blocks: (B:114:0x00bb, B:125:0x00f2, B:127:0x0107, B:133:0x0113, B:142:0x0125, B:158:0x01a0, B:160:0x01a4, B:162:0x01a9, B:156:0x019b, B:135:0x0118, B:123:0x00ce, B:119:0x00c6), top: B:175:0x00bb, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U0(lh4.a r24, java.lang.String r25, java.util.List r26, di5.l r27) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lh4.y.U0(lh4.a, java.lang.String, java.util.List, di5.l):void");
    }
}
