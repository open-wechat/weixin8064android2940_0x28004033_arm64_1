package vj2;

import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.q7;
import f12.o2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import js0.m7;
import js0.o7;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;
import ph5.c1;
import zj0.l0;
import zj0.m0;

/* loaded from: classes6.dex */
public final class u {

    /* renamed from: e, reason: collision with root package name */
    public static volatile x0 f383467e;

    /* renamed from: m, reason: collision with root package name */
    public static volatile hi3.o f383475m;

    /* renamed from: a, reason: collision with root package name */
    public static final u f383463a = new u();

    /* renamed from: b, reason: collision with root package name */
    public static final hi3.q f383464b = new hi3.q(0, "", new hi3.m(null, null, null), false);

    /* renamed from: c, reason: collision with root package name */
    public static final Object f383465c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final Map f383466d = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    public static final Object f383468f = new Object();

    /* renamed from: g, reason: collision with root package name */
    public static final Object f383469g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public static final Map f383470h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public static final Map f383471i = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    public static final Map f383472j = new HashMap();

    /* renamed from: k, reason: collision with root package name */
    public static final Map f383473k = new HashMap();

    /* renamed from: l, reason: collision with root package name */
    public static final di3.e f383474l = new di3.e();

    /* renamed from: n, reason: collision with root package name */
    public static volatile boolean f383476n = true;

    public static final synchronized void n(int i16, boolean z16) {
        boolean z17 = true;
        if (!((o2) ((jb0.v) n0.c(jb0.v.class))).ma(true) || !as0.b.f8844a.a()) {
            z17 = false;
        }
        if (z17) {
            kotlinx.coroutines.l.d(f383463a.i(), null, null, new t(9, i16, z16, null), 3, null);
        } else {
            m2.j("ShootComposingTemplateManager", "startPreload >> template is disabled", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            java.lang.String r0 = "awaitTemplatePreloading "
            java.lang.String r1 = "awaitTemplatePreloading "
            java.lang.String r2 = "awaitTemplatePreloading "
            boolean r3 = r10 instanceof vj2.g
            if (r3 == 0) goto L19
            r3 = r10
            vj2.g r3 = (vj2.g) r3
            int r4 = r3.f383400g
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.f383400g = r4
            goto L1e
        L19:
            vj2.g r3 = new vj2.g
            r3.<init>(r8, r10)
        L1e:
            java.lang.Object r10 = r3.f383398e
            uh5.a r4 = uh5.a.f373049d
            int r5 = r3.f383400g
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L3a
            if (r5 != r6) goto L32
            java.lang.Object r9 = r3.f383397d
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> La3
            goto L6d
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> La3
            java.lang.String r10 = "ShootComposingTemplateManager"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La3
            r5.<init>(r2)     // Catch: java.lang.Throwable -> La3
            r5.append(r9)     // Catch: java.lang.Throwable -> La3
            java.lang.String r2 = r5.toString()     // Catch: java.lang.Throwable -> La3
            com.tencent.mm.sdk.platformtools.m2.j(r10, r2, r7)     // Catch: java.lang.Throwable -> La3
            java.lang.Object r10 = vj2.u.f383465c     // Catch: java.lang.Throwable -> La3
            monitor-enter(r10)     // Catch: java.lang.Throwable -> La3
            java.util.Map r2 = vj2.u.f383466d     // Catch: java.lang.Throwable -> La0
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2     // Catch: java.lang.Throwable -> La0
            java.lang.Object r2 = r2.get(r9)     // Catch: java.lang.Throwable -> La0
            kotlinx.coroutines.q2 r2 = (kotlinx.coroutines.q2) r2     // Catch: java.lang.Throwable -> La0
            monitor-exit(r10)     // Catch: java.lang.Throwable -> La3
            if (r2 == 0) goto L84
            r3.f383397d = r9     // Catch: java.lang.Throwable -> La3
            r3.f383400g = r6     // Catch: java.lang.Throwable -> La3
            kotlinx.coroutines.b3 r2 = (kotlinx.coroutines.b3) r2     // Catch: java.lang.Throwable -> La3
            java.lang.Object r10 = r2.S(r3)     // Catch: java.lang.Throwable -> La3
            if (r10 != r4) goto L6d
            return r4
        L6d:
            java.lang.String r10 = "ShootComposingTemplateManager"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La3
            r0.<init>(r1)     // Catch: java.lang.Throwable -> La3
            r0.append(r9)     // Catch: java.lang.Throwable -> La3
            java.lang.String r9 = " - done"
            r0.append(r9)     // Catch: java.lang.Throwable -> La3
            java.lang.String r9 = r0.toString()     // Catch: java.lang.Throwable -> La3
            com.tencent.mm.sdk.platformtools.m2.j(r10, r9, r7)     // Catch: java.lang.Throwable -> La3
            goto L9a
        L84:
            java.lang.String r10 = "ShootComposingTemplateManager"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La3
            r1.<init>(r0)     // Catch: java.lang.Throwable -> La3
            r1.append(r9)     // Catch: java.lang.Throwable -> La3
            java.lang.String r9 = " - not exists"
            r1.append(r9)     // Catch: java.lang.Throwable -> La3
            java.lang.String r9 = r1.toString()     // Catch: java.lang.Throwable -> La3
            com.tencent.mm.sdk.platformtools.m2.j(r10, r9, r7)     // Catch: java.lang.Throwable -> La3
        L9a:
            oh5.f0 r9 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> La3
            kotlin.Result.m311constructorimpl(r9)     // Catch: java.lang.Throwable -> La3
            goto Lad
        La0:
            r9 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> La3
            throw r9     // Catch: java.lang.Throwable -> La3
        La3:
            r9 = move-exception
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            kotlin.Result.m311constructorimpl(r9)
        Lad:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: vj2.u.a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b(Map map) {
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            for (q2 q2Var : ((Map) it.next()).values()) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    if (q2Var.a()) {
                        kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                    }
                    Result.m311constructorimpl(f0.f319900a);
                } catch (Throwable th6) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m311constructorimpl(ResultKt.createFailure(th6));
                }
            }
        }
        map.clear();
    }

    public final void c(String templateID) {
        kotlin.jvm.internal.o.g(templateID, "templateID");
        synchronized (f383465c) {
            Iterator it = ((LinkedHashMap) f383466d).entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!kotlin.jvm.internal.o.b(entry.getKey(), templateID)) {
                    m2.j("ShootComposingTemplateManager", "cancel preload templateId:" + ((String) entry.getKey()), null);
                    it.remove();
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        kotlinx.coroutines.o2.a((q2) entry.getValue(), null, 1, null);
                        Result.m311constructorimpl(f0.f319900a);
                    } catch (Throwable th6) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m311constructorimpl(ResultKt.createFailure(th6));
                    }
                }
            }
        }
    }

    public final void d() {
        synchronized (f383469g) {
            for (Map map : ((HashMap) f383470h).values()) {
                Set setKeySet = map.keySet();
                ArrayList<d> arrayList = new ArrayList();
                for (Object obj : setKeySet) {
                    hi3.m mVar = ((d) obj).f383392b;
                    if ((mVar.f261953a == null && mVar.f261954b == null && mVar.f261955c == null) ? false : true) {
                        arrayList.add(obj);
                    }
                }
                for (d dVar : arrayList) {
                    map.remove(dVar);
                    m2.j("ShootComposingTemplateManager", "clearFollowTemplate TemplateList: " + dVar.f383392b.f261953a + ' ' + dVar.f383392b.f261954b + ' ' + dVar.f383392b.f261955c, null);
                }
            }
            Set setKeySet2 = ((HashMap) f383471i).keySet();
            ArrayList<f> arrayList2 = new ArrayList();
            for (Object obj2 : setKeySet2) {
                hi3.m mVar2 = ((f) obj2).f383396b;
                if ((mVar2.f261953a == null && mVar2.f261954b == null && mVar2.f261955c == null) ? false : true) {
                    arrayList2.add(obj2);
                }
            }
            for (f fVar : arrayList2) {
                ((HashMap) f383471i).remove(fVar);
                m2.j("ShootComposingTemplateManager", "clearFollowTemplate CachedTabs: " + fVar.f383396b.f261953a + ' ' + fVar.f383396b.f261954b + ' ' + fVar.f383396b.f261955c, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(hi3.o r17, boolean r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vj2.u.e(hi3.o, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object f(hi3.o oVar, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        StringBuilder sb6 = new StringBuilder("preloadTemplate id:");
        sb6.append(oVar.f261957b);
        sb6.append(" version:");
        sb6.append(oVar.f261960e);
        sb6.append(" url:");
        String str = oVar.f261959d;
        sb6.append(str);
        m2.j("ShootComposingTemplateManager", sb6.toString(), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
        c2CDownloadRequest.queueTimeoutSeconds = 60;
        c2CDownloadRequest.transforTimeoutSeconds = 60;
        c2CDownloadRequest.taskStartTime = jCurrentTimeMillis;
        c2CDownloadRequest.fileType = 5;
        c2CDownloadRequest.fileKey = z2.a(str);
        c2CDownloadRequest.url = str;
        o7 o7Var = (o7) ((m0) n0.c(m0.class));
        String str2 = oVar.f261957b;
        o7Var.fa("mjpublisher_sc_download_template", str2);
        o7Var.aa(c1.j(new oh5.l("template_id", str2), new oh5.l("is_preload", "1"), new oh5.l("is_outside_preload", "1")), "mjpublisher_sc_download_template", str2);
        String str3 = q7.b("MaasCache") + "/CamTemplatePreload/" + z2.a(str);
        c2CDownloadRequest.setSavePath(str3);
        if (CdnLogic.startHttpsDownload(c2CDownloadRequest, new j(oVar, rVar, str3)) != 0) {
            rVar.r(null, null);
        }
        rVar.l(new i(oVar, c2CDownloadRequest));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(int r12, int r13, hi3.m r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vj2.u.g(int, int, hi3.m, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final q2 h(int i16, int i17, int i18, d dVar, hi3.q qVar) {
        int iFa = i18;
        boolean z16 = dVar.f383391a == 0;
        if (!z16 && qVar == null) {
            throw new AssertionError("getOrCreateRequestJob param set error, not reach here");
        }
        synchronized (f383468f) {
            m2.j("ShootComposingTemplateManager", "getOrCreateRequestJob: scene: " + i16 + ", enterType: " + i17 + ", enterScene: " + iFa + ", cacheKey: " + dVar + ", tabItem: " + qVar, null);
            Map map = f383472j;
            Map map2 = (Map) ((HashMap) map).get(Integer.valueOf(i16));
            q2 q2Var = map2 != null ? (q2) map2.get(dVar) : null;
            if (q2Var != null && q2Var.a()) {
                m2.j("ShootComposingTemplateManager", "getOrCreateRequestJob: job is active", null);
                return q2Var;
            }
            x0 x0VarI = f383463a.i();
            if (iFa == 0) {
                iFa = ((m7) ((l0) n0.c(l0.class))).fa();
            }
            q2 q2VarD = kotlinx.coroutines.l.d(x0VarI, null, null, new m(z16, qVar, i16, i17, iFa, dVar, null), 3, null);
            if (((HashMap) map).get(Integer.valueOf(i16)) == null) {
                ((HashMap) map).put(Integer.valueOf(i16), new HashMap());
            }
            Map map3 = (Map) ((HashMap) map).get(Integer.valueOf(i16));
            if (map3 != null) {
            }
            return q2VarD;
        }
    }

    public final x0 i() {
        x0 x0VarA;
        synchronized (f383468f) {
            x0VarA = f383467e;
            if (x0VarA == null) {
                x0VarA = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c.y(1)));
                f383467e = x0VarA;
            }
        }
        return x0VarA;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(int r12, hi3.m r13, boolean r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vj2.u.j(int, hi3.m, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(int r17, hi3.q r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vj2.u.k(int, hi3.q, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List l(int i16, long j16) {
        List list;
        a aVar;
        b bVar;
        a aVar2;
        b bVar2;
        synchronized (f383469g) {
            list = null;
            hi3.m mVar = new hi3.m(null, null, null);
            if (j16 == 0) {
                Map map = (Map) ((HashMap) f383470h).get(Integer.valueOf(i16));
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        if (!kotlin.jvm.internal.o.b(((d) entry.getKey()).f383392b, mVar) || !((a) entry.getValue()).f383383b.f383385b) {
                            entry = null;
                        }
                        if (entry != null) {
                            break;
                        }
                    }
                    entry = null;
                    if (entry != null && (aVar2 = (a) entry.getValue()) != null && (bVar2 = aVar2.f383383b) != null) {
                        list = bVar2.f383386c;
                    }
                } else {
                    entry = null;
                    if (entry != null) {
                        list = bVar2.f383386c;
                    }
                }
            } else {
                d dVar = new d(j16, mVar);
                Map map2 = (Map) ((HashMap) f383470h).get(Integer.valueOf(i16));
                if (map2 != null && (aVar = (a) map2.get(dVar)) != null && (bVar = aVar.f383383b) != null) {
                    list = bVar.f383386c;
                }
            }
        }
        return list;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m(int r24, hi3.q r25, int r26, kotlin.coroutines.Continuation r27) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vj2.u.m(int, hi3.q, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
