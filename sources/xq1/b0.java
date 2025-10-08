package xq1;

import android.os.SystemClock;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import ph5.n0;
import rg0.j1;
import wq4.fe5;
import wq4.he5;
import wq4.y14;

/* loaded from: classes12.dex */
public final class b0 {

    /* renamed from: a */
    public final int f426884a;

    /* renamed from: b */
    public final n f426885b;

    /* renamed from: c */
    public final wq1.b f426886c;

    /* renamed from: d */
    public final AtomicInteger f426887d;

    /* renamed from: e */
    public int f426888e;

    /* renamed from: f */
    public int f426889f;

    /* renamed from: g */
    public final oh5.g f426890g;

    /* renamed from: h */
    public final oh5.g f426891h;

    /* renamed from: i */
    public final Object f426892i;

    /* renamed from: j */
    public final oh5.g f426893j;

    /* renamed from: k */
    public final zk5.w f426894k;

    /* renamed from: l */
    public final m f426895l;

    /* renamed from: m */
    public final Map f426896m;

    /* renamed from: n */
    public final x0 f426897n;

    /* renamed from: o */
    public final x0 f426898o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public b0(int r8, xq1.n r9, wq1.b r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xq1.b0.<init>(int, xq1.n, wq1.b):void");
    }

    public static final Object a(b0 b0Var, n1 n1Var, Continuation continuation) {
        com.tencent.mm.plugin.datareport.cgi.q qVar;
        ConcurrentLinkedQueue concurrentLinkedQueue;
        Long l16;
        b0Var.getClass();
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        o oVar = new o(rVar);
        com.tencent.mm.plugin.datareport.cgi.p pVar = n1Var instanceof com.tencent.mm.plugin.datareport.cgi.p ? (com.tencent.mm.plugin.datareport.cgi.p) n1Var : null;
        if (pVar != null && (qVar = pVar.f91294f) != null && (concurrentLinkedQueue = qVar.f91303e) != null && (l16 = (Long) n0.W(concurrentLinkedQueue)) != null) {
            n nVar = b0Var.f426885b;
            long jLongValue = l16.longValue();
            vq1.s sVar = (vq1.s) nVar;
            sVar.getClass();
            synchronized (sVar.f385486m) {
                if (!sVar.f385486m.containsKey(Long.valueOf(jLongValue))) {
                    sVar.f385486m.put(Long.valueOf(jLongValue), oVar);
                }
            }
        }
        if (!j1.d().h(n1Var, 0)) {
            vq1.s sVar2 = (vq1.s) b0Var.f426885b;
            sVar2.getClass();
            sVar2.n(n1Var, false, 1003);
            m2.e("MicroMsg.CgiStorageHelper", "doScene err!", null);
            Result.Companion companion = Result.INSTANCE;
            rVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public final y14 b(String mmkvkey, String str) {
        y14 y14Var;
        kotlin.jvm.internal.o.g(mmkvkey, "mmkvkey");
        synchronized (this.f426892i) {
            oh5.l lVarI = g.f426907a.i(mmkvkey, this.f426884a, str, vq1.a.f385429a.b() == 0);
            y14Var = null;
            if (lVarI != null) {
                y14 y14Var2 = (y14) lVarI.f319907d;
                int iIntValue = ((Number) lVarI.f319908e).intValue();
                if (y14Var2 != null && !kotlin.jvm.internal.o.b(y14Var2.f414830f, "history")) {
                    this.f426886c.b(Long.valueOf(y14Var2.f414832h), wq1.c.f394279h, null);
                }
                this.f426887d.addAndGet(-iIntValue);
                y14Var = y14Var2;
            }
        }
        return y14Var;
    }

    public final com.tencent.mm.plugin.datareport.cgi.q c(String reportKey) {
        kotlin.jvm.internal.o.g(reportKey, "reportKey");
        return (com.tencent.mm.plugin.datareport.cgi.q) d().get(reportKey);
    }

    public final Map d() {
        return (Map) ((oh5.n) this.f426890g).getValue();
    }

    public final List e() {
        return (List) ((oh5.n) this.f426891h).getValue();
    }

    public final boolean f(String mmkvkey, y14 dataInfo) {
        kotlin.jvm.internal.o.g(mmkvkey, "mmkvkey");
        kotlin.jvm.internal.o.g(dataInfo, "dataInfo");
        synchronized (this.f426892i) {
            if (this.f426887d.get() >= 200) {
                g(dataInfo);
                return false;
            }
            if (!h(mmkvkey, dataInfo)) {
                return false;
            }
            this.f426887d.incrementAndGet();
            if (!kotlin.jvm.internal.o.b(mmkvkey, "SDKCgiReportHistoryMap")) {
                this.f426886c.b(Long.valueOf(dataInfo.f414832h), wq1.c.f394275d, new oh5.l(dataInfo, Integer.valueOf((int) g.f426907a.h(mmkvkey, this.f426884a))));
            }
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean g(wq4.y14 r17) {
        /*
            r16 = this;
            r1 = r16
            r2 = r17
            java.lang.String r0 = "dataInfo"
            kotlin.jvm.internal.o.g(r2, r0)
            java.lang.String r0 = "db"
            r2.f414830f = r0
            xq1.c r0 = xq1.c.f426899a
            xq1.d r3 = xq1.c.f426902d
            if (r3 != 0) goto L16
            r0.c()
        L16:
            xq1.d r0 = xq1.c.f426902d
            if (r0 == 0) goto L97
            long r5 = r2.f414832h
            java.lang.String r7 = "MicroMsg.CgiLocalDataStorage"
            java.lang.String r8 = "new item insert rowId = "
            java.lang.String r9 = "addNewItem err,  err info = "
            xq1.e r10 = new xq1.e
            r10.<init>()
            byte[] r11 = r17.toByteArray()
            r10.field_itemInfo = r11
            r10.field_localItemReportId = r5
            int r11 = r1.f426884a
            r10.field_businessId = r11
            long r11 = r2.f414831g
            r10.field_reportTime = r11
            long r11 = r2.f414836o
            r10.field_delayTime = r11
            ht4.i0 r11 = r0.f426905d
            boolean r0 = r11 instanceof xu4.a0
            if (r0 == 0) goto L97
            r0 = r11
            xu4.a0 r0 = (xu4.a0) r0
            long r12 = r0.n()
            r14 = 0
            java.lang.String r0 = "CgiReportLocalItemDataCache"
            java.lang.String r15 = "localItemReportId"
            android.content.ContentValues r4 = r10.convertTo()     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L7e
            long r3 = r11.c(r0, r15, r4)     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L7e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L7e
            r0.<init>(r8)     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L7e
            r0.append(r3)     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L7e
            java.lang.String r8 = ", localId = "
            r0.append(r8)     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L7e
            r0.append(r5)     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L7e
            java.lang.String r5 = ", info = "
            r0.append(r5)     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L7e
            r0.append(r10)     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L7e
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L7e
            com.tencent.mm.sdk.platformtools.m2.j(r7, r0, r14)     // Catch: java.lang.Throwable -> L7c java.lang.Exception -> L7e
            r5 = -1
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto L8e
            r4 = 1
            goto L8f
        L7c:
            r0 = move-exception
            goto L93
        L7e:
            r0 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7c
            r3.<init>(r9)     // Catch: java.lang.Throwable -> L7c
            r3.append(r0)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L7c
            com.tencent.mm.sdk.platformtools.m2.e(r7, r0, r14)     // Catch: java.lang.Throwable -> L7c
        L8e:
            r4 = 0
        L8f:
            r11.h(r12)
            goto L98
        L93:
            r11.h(r12)
            throw r0
        L97:
            r4 = 0
        L98:
            if (r4 == 0) goto Lb8
            int r0 = r1.f426888e
            r3 = 1
            int r0 = r0 + r3
            r1.f426888e = r0
            long r5 = r2.f414832h
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            wq1.c r3 = wq1.c.f394276e
            oh5.l r5 = new oh5.l
            int r6 = r1.f426888e
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5.<init>(r2, r6)
            wq1.b r2 = r1.f426886c
            r2.b(r0, r3, r5)
        Lb8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: xq1.b0.g(wq4.y14):boolean");
    }

    public final boolean h(String mmkvKey, y14 y14Var) {
        fe5 fe5Var;
        g gVar = g.f426907a;
        Integer numValueOf = Integer.valueOf(this.f426884a);
        String strS = fx1.b.s(y14Var.f414832h);
        kotlin.jvm.internal.o.f(strS, "long2UnsignedString(...)");
        kotlin.jvm.internal.o.g(mmkvKey, "mmkvKey");
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            r4 r4VarG = gVar.g(mmkvKey, numValueOf);
            if (r4VarG == null) {
                return false;
            }
            StringBuilder sb6 = new StringBuilder("mmkvKey : ");
            sb6.append(mmkvKey);
            sb6.append(" writeKey : ");
            sb6.append(strS);
            sb6.append("  writeToMMkv data : ");
            he5 he5Var = y14Var.f414829e;
            sb6.append((he5Var == null || (fe5Var = he5Var.f400750d) == null) ? null : fe5Var.f399009e);
            sb6.append('_');
            he5 he5Var2 = y14Var.f414829e;
            sb6.append(he5Var2 != null ? he5Var2.f400751e : null);
            sb6.append(" cost : ");
            sb6.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            m2.j("MicroMsg.MMKvUtils", sb6.toString(), null);
            return r4VarG.D(strS, y14Var.toByteArray());
        } catch (Exception e16) {
            m2.e("MicroMsg.MMKvUtils", " mmkvKey : " + mmkvKey + " writeKey : " + strS + "  writeToMMkv err! " + e16.getMessage(), null);
            return false;
        }
    }
}
