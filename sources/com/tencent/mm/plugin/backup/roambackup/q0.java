package com.tencent.mm.plugin.backup.roambackup;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.service.RoamForegroundService;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class q0 {

    /* renamed from: f */
    public static di5.q f87261f;

    /* renamed from: a */
    public static final q0 f87256a = new q0();

    /* renamed from: b */
    public static final Set f87257b = Collections.synchronizedSet(new HashSet(6));

    /* renamed from: c */
    public static final Set f87258c = Collections.synchronizedSet(new HashSet(2));

    /* renamed from: d */
    public static final Set f87259d = Collections.synchronizedSet(new HashSet(4));

    /* renamed from: e */
    public static final ConcurrentHashMap f87260e = new ConcurrentHashMap();

    /* renamed from: g */
    public static final Object f87262g = new Object();

    /* renamed from: h */
    public static volatile boolean f87263h = true;

    public static final void a(q0 q0Var, long j16, String str, bh1.b bVar, int i16) {
        if (!q0Var.n()) {
            m2.j("MicroMsg.NewRoamBackupManager", "skip force notify deletion for pkgId=" + j16, null);
            return;
        }
        SelectPackageUI selectPackageUIA = SelectPackageUI.f87446r.a();
        boolean z16 = (selectPackageUIA == null || selectPackageUIA.isFinishing() || selectPackageUIA.isDestroyed()) ? false : true;
        String str2 = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        if (com.tencent.matrix.lifecycle.owners.f0.f34152u && z16) {
            m2.j("MicroMsg.NewRoamBackupManager", "[For delete] Skip force notify, because RoamUI on foreground. pkgId=" + j16, null);
            return;
        }
        Context context = a3.f181960a;
        m2.j("MicroMsg.NewRoamBackupManager", "[For delete] do force notify, packageId=" + j16, null);
        String string = bVar == bh1.b.f15871d ? i16 == 0 ? context.getString(R.string.mw4) : context.getString(R.string.mw3) : i16 == 0 ? context.getString(R.string.mw6) : context.getString(R.string.mw5);
        kotlin.jvm.internal.o.d(string);
        String string2 = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        yr2.q qVar = new yr2.q(string2, str, string, System.currentTimeMillis(), new o0(j16));
        as2.l1 l1Var = (as2.l1) ((d10.k) ((e10.s) bv4.n0.c(e10.s.class))).aa();
        l1Var.f(qVar);
        l1Var.c();
        ((rd5.t0) rd5.t0.f344539d).j(new n0(l1Var, qVar), 5000L);
    }

    public final void b(bh1.c refreshListener) {
        kotlin.jvm.internal.o.g(refreshListener, "refreshListener");
        f87257b.add(refreshListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            r8 = this;
            jh1.i1 r0 = jh1.i1.f279987a
            com.tencent.mm.plugin.backup.roambackup.v r1 = com.tencent.mm.plugin.backup.roambackup.v.f87492d
            int r0 = r0.b(r1)
            com.tencent.mm.plugin.backup.roambackup.b r1 = com.tencent.mm.plugin.backup.roambackup.b.f87146a
            monitor-enter(r1)
            java.util.HashMap r2 = com.tencent.mm.plugin.backup.roambackup.b.f87147b     // Catch: java.lang.Throwable -> L74
            java.util.Collection r2 = r2.values()     // Catch: java.lang.Throwable -> L74
            java.lang.String r3 = "<get-values>(...)"
            kotlin.jvm.internal.o.f(r2, r3)     // Catch: java.lang.Throwable -> L74
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Throwable -> L74
            r3 = r2
            java.util.Collection r3 = (java.util.Collection) r3     // Catch: java.lang.Throwable -> L74
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L74
            r4 = 0
            if (r3 == 0) goto L23
            goto L4d
        L23:
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L74
        L27:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L74
            if (r3 == 0) goto L4d
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L74
            oh5.l r3 = (oh5.l) r3     // Catch: java.lang.Throwable -> L74
            java.lang.Object r5 = r3.f319907d     // Catch: java.lang.Throwable -> L74
            com.tencent.mm.plugin.backup.roambackup.a r6 = com.tencent.mm.plugin.backup.roambackup.a.f87139e     // Catch: java.lang.Throwable -> L74
            r7 = 1
            if (r5 != r6) goto L49
            java.lang.Object r3 = r3.f319908e     // Catch: java.lang.Throwable -> L74
            java.lang.String r5 = "null cannot be cast to non-null type com.tencent.mm.plugin.backup.roambackup.listeners.DeleteParams"
            kotlin.jvm.internal.o.e(r3, r5)     // Catch: java.lang.Throwable -> L74
            bh1.a r3 = (bh1.a) r3     // Catch: java.lang.Throwable -> L74
            boolean r3 = r3.f15869e     // Catch: java.lang.Throwable -> L74
            if (r3 != 0) goto L49
            r3 = r7
            goto L4a
        L49:
            r3 = r4
        L4a:
            if (r3 == 0) goto L27
            r4 = r7
        L4d:
            monitor-exit(r1)
            java.lang.String r1 = "MicroMsg.NewRoamBackupManager"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "[checkForegroundService] RunningTaskCount="
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r3 = ", hasDeletingTask="
            r2.append(r3)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
            if (r0 != 0) goto L73
            if (r4 != 0) goto L73
            gh1.c r0 = com.tencent.mm.plugin.backup.roambackup.service.RoamForegroundService.f87297f
            r0.b()
        L73:
            return
        L74:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.backup.roambackup.q0.c():void");
    }

    public final void d(long j16, ArrayList convList, boolean z16) {
        kotlin.jvm.internal.o.g(convList, "convList");
        com.tencent.wechat.aff.affroam.l1 l1VarB = u.f87310a.b(j16);
        if (l1VarB == null) {
            m2.e("MicroMsg.NewRoamBackupManager", "Fail to get backupper by pkgId=" + j16, null);
            return;
        }
        com.tencent.wechat.aff.affroam.g gVarK = k(j16);
        kotlin.jvm.internal.o.d(gVarK);
        String strA = zg1.c.f444641a.a(gVarK);
        ih1.c cVar = ih1.d.f270020i;
        com.tencent.wechat.aff.affroam.u uVar = gVarK.f202443g;
        kotlin.jvm.internal.o.f(uVar, "getTargetDevice(...)");
        ih1.d dVarA = cVar.a(uVar);
        bh1.b bVar = z16 ? bh1.b.f15872e : bh1.b.f15873f;
        b.f87146a.c(j16, a.f87139e, new bh1.a(j16, bVar, dVarA, 0.0f, false, 0));
        q(j16);
        RoamForegroundService.f87297f.a();
        l1VarB.a(convList, z16, new y(System.currentTimeMillis(), j16, z16, convList, gVarK, strA, bVar));
    }

    public final void e(boolean z16) {
        synchronized (f87262g) {
            m2.j("MicroMsg.NewRoamBackupManager", "Change allowAutoStartTask from " + f87263h + " to " + z16, null);
            f87263h = z16;
        }
    }

    public final Object f(boolean z16, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        m2.j("MicroMsg.NewRoamBackupManager", "[getAllBackupPackage] fromServer=" + z16, null);
        u.f87310a.e().c(z16, new d0(rVar));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public final void g(boolean z16, di5.p block) {
        kotlin.jvm.internal.o.g(block, "block");
        m2.j("MicroMsg.NewRoamBackupManager", "GetAllBackupPackage with async callback. fromServer=" + z16, null);
        u.f87310a.e().c(z16, new c0(block));
    }

    public final ArrayList h(boolean z16) throws InterruptedException {
        m2.j("MicroMsg.NewRoamBackupManager", "getAllBackupPackageSync with async callback. fromServer=" + z16, null);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = new ArrayList();
        u.f87310a.e().d(z16, new e0(h0Var, countDownLatch));
        countDownLatch.await();
        return (ArrayList) h0Var.f292782d;
    }

    public final List i(boolean z16) {
        List listJ = j(z16);
        List listA = kh1.v.f289500a.a();
        Iterator it = ((ArrayList) listA).iterator();
        while (it.hasNext()) {
            ih1.d dVar = (ih1.d) it.next();
            m2.j("MicroMsg.NewRoamBackupManager", "usbDevice FromMMKV path = " + dVar.f270025e + ", uri = " + dVar.f270027g + " name = " + new oh5.l(dVar.f270023c, dVar.f270024d), null);
        }
        ph5.h0.u(listJ, listA);
        m2.j("MicroMsg.NewRoamBackupManager", "Device count = " + ((ArrayList) listJ).size(), null);
        return listJ;
    }

    public final List j(boolean z16) {
        List<zv1.f> listX0 = l3.Fa().x0();
        ArrayList arrayList = new ArrayList();
        for (zv1.f fVar : listX0) {
            ih1.d dVar = null;
            if (z16) {
                m2.j("MicroMsg.NewRoamBackupManager", "getIotBoundDevices deviceId=" + fVar.field_deviceId + ", field_nickName=" + fVar.field_nickName + ", type=" + fVar.field_productType, null);
            }
            int i16 = fVar.field_productType;
            if (i16 == 4011 || i16 == 13000 || i16 == 13001) {
                String field_deviceId = fVar.field_deviceId;
                kotlin.jvm.internal.o.f(field_deviceId, "field_deviceId");
                ih1.g gVarA = ih1.g.f270032d.a(fVar.field_productType);
                String field_nickName = fVar.field_nickName;
                kotlin.jvm.internal.o.f(field_nickName, "field_nickName");
                String field_nickName2 = fVar.field_nickName;
                kotlin.jvm.internal.o.f(field_nickName2, "field_nickName");
                dVar = new ih1.d(field_deviceId, gVarA, field_nickName, field_nickName2, "", "", "");
            }
            if (dVar != null) {
                arrayList.add(dVar);
            }
        }
        return arrayList;
    }

    public final com.tencent.wechat.aff.affroam.g k(long j16) {
        com.tencent.wechat.aff.affroam.g gVarE = u.f87310a.e().e(j16);
        m2.j("MicroMsg.NewRoamBackupManager", "getPackageById, pkgId=" + j16 + ", retPkgId=" + gVarE.f202440d + ", size = " + gVarE.f202448o.f202451d, null);
        if (j16 == gVarE.f202440d) {
            return gVarE;
        }
        return null;
    }

    public final void l(long j16, di5.l block) {
        kotlin.jvm.internal.o.g(block, "block");
        m2.j("MicroMsg.NewRoamBackupManager", "getRestoreConversationList", null);
        com.tencent.wechat.aff.affroam.l1 l1VarB = u.f87310a.b(j16);
        if (l1VarB != null) {
            m2.j("MicroMsg.NewRoamBackupManager", "getBackedUpConversationListAsync start", null);
            l1VarB.b(0L, System.currentTimeMillis(), new f0(block));
        } else {
            m2.e("MicroMsg.NewRoamBackupManager", "Fail to get roam backupper by package id = " + j16, null);
        }
    }

    public final boolean m(String deviceId) throws InterruptedException {
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        com.tencent.wechat.aff.affroam.s1 s1VarC = u.f87310a.c(deviceId);
        if (s1VarC == null) {
            m2.e("MicroMsg.NewRoamBackupManager", "Fail to get device manager by deviceId=".concat(deviceId), null);
            return false;
        }
        s1VarC.a(new g0(c0Var, countDownLatch));
        countDownLatch.await();
        m2.j("MicroMsg.NewRoamBackupManager", "deviceId=" + deviceId + " isConnected=" + c0Var.f292771d, null);
        return c0Var.f292771d;
    }

    public final boolean n() {
        return ((o1) ((tt.x) bv4.n0.c(tt.x.class))).ya();
    }

    /* JADX WARN: Removed duplicated region for block: B:288:0x02cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(jh1.j0 r25, com.tencent.wechat.aff.affroam.q0 r26, jh1.i0 r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 975
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.backup.roambackup.q0.o(jh1.j0, com.tencent.wechat.aff.affroam.q0, jh1.i0):void");
    }

    public final void p(bh1.c refreshListener) {
        kotlin.jvm.internal.o.g(refreshListener, "refreshListener");
        f87257b.remove(refreshListener);
    }

    public final void q(long j16) {
        jh1.j0 j0VarD = jh1.i1.f279987a.d(j16);
        oh5.l lVarD = j0VarD.d();
        r(j0VarD, (com.tencent.wechat.aff.affroam.q0) lVarD.f319907d, (jh1.i0) lVarD.f319908e);
    }

    public final void r(jh1.j0 j0Var, com.tencent.wechat.aff.affroam.q0 q0Var, jh1.i0 i0Var) {
        oh5.l lVar;
        String string;
        oh5.l lVar2;
        String strK;
        tt.h0 h0Var;
        oh5.l lVar3;
        m2.j("MicroMsg.NewRoamBackupManager", "[requestUiRefresh] pkgId=" + j0Var.a() + ", state=" + q0Var + ", error=" + i0Var, null);
        Set refreshTaskUiListeners = f87257b;
        kotlin.jvm.internal.o.f(refreshTaskUiListeners, "refreshTaskUiListeners");
        synchronized (refreshTaskUiListeners) {
            kotlin.jvm.internal.o.f(refreshTaskUiListeners, "refreshTaskUiListeners");
            Iterator it = refreshTaskUiListeners.iterator();
            while (it.hasNext()) {
                ((bh1.c) it.next()).a2(j0Var, q0Var, i0Var);
            }
        }
        oh5.l lVarA = b.f87146a.a(j0Var.a());
        if (lVarA != null) {
            a aVar = (a) lVarA.f319907d;
            Object obj = lVarA.f319908e;
            if (!n()) {
                m2.j("MicroMsg.NewRoamBackupManager", "skip extension state passthrough for pkgId=" + j0Var.a(), null);
                return;
            }
            m2.j("MicroMsg.NewRoamBackupManager", "[updateStatePassthrough] extState=" + aVar + ", params=" + obj, null);
            if (j0Var instanceof jh1.c1) {
                h0Var = tt.h0.f366903h;
            } else {
                jh1.v0 v0Var = j0Var instanceof jh1.v0 ? (jh1.v0) j0Var : null;
                h0Var = v0Var != null && v0Var.o() ? tt.h0.f366901f : tt.h0.f366902g;
            }
            tt.h0 h0Var2 = h0Var;
            String str = h0Var2 == tt.h0.f366902g ? v1.f87494a : v1.f87495b;
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 0) {
                lVar3 = new oh5.l(tt.f0.f366890g, a3.k(R.string.n08, str));
            } else {
                if (iOrdinal != 1) {
                    throw new oh5.j();
                }
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.backup.roambackup.listeners.DeleteParams");
                if (((bh1.a) obj).f15869e) {
                    return;
                } else {
                    lVar3 = new oh5.l(tt.f0.f366894n, a3.j(R.string.mya));
                }
            }
            tt.f0 f0Var = (tt.f0) lVar3.f319907d;
            String str2 = (String) lVar3.f319908e;
            ut.o1 o1Var = (ut.o1) bv4.n0.c(ut.o1.class);
            long jA = j0Var.a();
            kotlin.jvm.internal.o.d(str2);
            o1Var.ga(jA, h0Var2, f0Var, str2);
            return;
        }
        if (!(j0Var instanceof jh1.f0)) {
            ((ut.o1) bv4.n0.c(ut.o1.class)).ma(j0Var.a());
            return;
        }
        jh1.f0 f0Var2 = (jh1.f0) j0Var;
        if (!n()) {
            m2.j("MicroMsg.NewRoamBackupManager", "skip task state passthrough for pkgId=" + f0Var2.f279950i, null);
            return;
        }
        m2.j("MicroMsg.NewRoamBackupManager", "[updateStatePassthrough] pkgId=" + f0Var2.f279950i + ", state=" + q0Var + ", error=" + i0Var, null);
        boolean z16 = f0Var2 instanceof jh1.c1;
        tt.h0 h0Var3 = z16 ? tt.h0.f366903h : ((jh1.v0) f0Var2).o() ? tt.h0.f366901f : tt.h0.f366902g;
        String str3 = h0Var3 == tt.h0.f366902g ? v1.f87494a : v1.f87495b;
        boolean zO = f0Var2.o();
        long j16 = f0Var2.f279950i;
        if (zO && q0Var == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_ERROR) {
            if (!f0Var2.p()) {
                m2.j("MicroMsg.NewRoamBackupManager", "Not show error for auto backup task, pkgId=" + j16, null);
                ((ut.o1) bv4.n0.c(ut.o1.class)).ma(j16);
                return;
            }
            m2.j("MicroMsg.NewRoamBackupManager", "Show consecutive fail, pkgId=" + j16, null);
            String strJ = a3.j(R.string.my_);
            ut.o1 o1Var2 = (ut.o1) bv4.n0.c(ut.o1.class);
            long j17 = f0Var2.f279950i;
            tt.f0 f0Var3 = tt.f0.f366890g;
            kotlin.jvm.internal.o.d(strJ);
            o1Var2.ga(j17, h0Var3, f0Var3, strJ);
            return;
        }
        switch (q0Var) {
            case AFFROAM_TASK_STATE_INITED:
            case AFFROAM_TASK_STATE_COMPLETED:
            case AFFROAM_TASK_STATE_STOPPED:
            case AFFROAM_TASK_STATE_QUIT:
                m2.j("MicroMsg.NewRoamBackupManager", "Remove passthrough state of completed task, pkgId=" + j16, null);
                ((ut.o1) bv4.n0.c(ut.o1.class)).ma(j16);
                return;
            case AFFROAM_TASK_STATE_PREPARING:
            case AFFROAM_TASK_STATE_DELETING:
            case AFFROAM_TASK_STATE_CONNECTING:
                Context context = a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                String string2 = context.getString(R.string.myb, z16 ? v1.f87495b : v1.f87494a);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                lVar = new oh5.l(tt.f0.f366891h, string2);
                lVar2 = lVar;
                tt.f0 f0Var4 = (tt.f0) lVar2.f319907d;
                String str4 = (String) lVar2.f319908e;
                ut.o1 o1Var3 = (ut.o1) bv4.n0.c(ut.o1.class);
                long j18 = f0Var2.f279950i;
                kotlin.jvm.internal.o.d(str4);
                o1Var3.ga(j18, h0Var3, f0Var4, str4);
                return;
            case AFFROAM_TASK_STATE_RUNNING:
                Context context2 = a3.f181960a;
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                if (z16) {
                    string = context2.getString(R.string.myc);
                    kotlin.jvm.internal.o.d(string);
                } else if (f0Var2.o()) {
                    string = context2.getString(R.string.my8);
                    kotlin.jvm.internal.o.d(string);
                } else {
                    string = context2.getString(R.string.my9);
                    kotlin.jvm.internal.o.d(string);
                }
                lVar = new oh5.l(tt.f0.f366892i, string);
                lVar2 = lVar;
                tt.f0 f0Var42 = (tt.f0) lVar2.f319907d;
                String str42 = (String) lVar2.f319908e;
                ut.o1 o1Var32 = (ut.o1) bv4.n0.c(ut.o1.class);
                long j182 = f0Var2.f279950i;
                kotlin.jvm.internal.o.d(str42);
                o1Var32.ga(j182, h0Var3, f0Var42, str42);
                return;
            case AFFROAM_TASK_STATE_PAUSED:
                lVar2 = new oh5.l(tt.f0.f366890g, a3.j(R.string.n03));
                tt.f0 f0Var422 = (tt.f0) lVar2.f319907d;
                String str422 = (String) lVar2.f319908e;
                ut.o1 o1Var322 = (ut.o1) bv4.n0.c(ut.o1.class);
                long j1822 = f0Var2.f279950i;
                kotlin.jvm.internal.o.d(str422);
                o1Var322.ga(j1822, h0Var3, f0Var422, str422);
                return;
            case AFFROAM_TASK_STATE_ERROR:
                switch (i0Var.ordinal()) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 6:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        strK = a3.k(R.string.n08, str3);
                        break;
                    case 4:
                        strK = a3.j(R.string.a8c);
                        break;
                    case 5:
                    case 7:
                        strK = a3.j(R.string.n03);
                        break;
                    case 8:
                        strK = a3.j(R.string.mzl);
                        break;
                    case 9:
                        return;
                    default:
                        throw new oh5.j();
                }
                lVar = new oh5.l(tt.f0.f366890g, strK);
                lVar2 = lVar;
                tt.f0 f0Var4222 = (tt.f0) lVar2.f319907d;
                String str4222 = (String) lVar2.f319908e;
                ut.o1 o1Var3222 = (ut.o1) bv4.n0.c(ut.o1.class);
                long j18222 = f0Var2.f279950i;
                kotlin.jvm.internal.o.d(str4222);
                o1Var3222.ga(j18222, h0Var3, f0Var4222, str4222);
                return;
            case AFFROAM_TASK_STATE_IMPORTING:
                Context context3 = a3.f181960a;
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                String string3 = context3.getString(R.string.n0b);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                lVar = new oh5.l(tt.f0.f366893m, string3);
                lVar2 = lVar;
                tt.f0 f0Var42222 = (tt.f0) lVar2.f319907d;
                String str42222 = (String) lVar2.f319908e;
                ut.o1 o1Var32222 = (ut.o1) bv4.n0.c(ut.o1.class);
                long j182222 = f0Var2.f279950i;
                kotlin.jvm.internal.o.d(str42222);
                o1Var32222.ga(j182222, h0Var3, f0Var42222, str42222);
                return;
            default:
                throw new oh5.j();
        }
    }

    public final void s(com.tencent.wechat.aff.affroam.g pkgInfo, di5.p block) {
        kotlin.jvm.internal.o.g(pkgInfo, "pkgInfo");
        kotlin.jvm.internal.o.g(block, "block");
        u.f87310a.e().f(ph5.c0.d(pkgInfo), new p0(pkgInfo.f202440d, block));
    }
}
