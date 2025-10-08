package com.tencent.wechat.aff.affroam;

import android.os.Environment;
import android.os.StatFs;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Database;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes7.dex */
class ZIDL_Ya7nLCawB extends ZidlBaseBridge implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public j0 f202338a;

    private native void ZIDL_BX(long j16, long j17, long j18, byte[] bArr);

    private native void ZIDL_CX(long j16, long j17, int i16, boolean z16, byte[] bArr);

    private native void ZIDL_DX(long j16, long j17, String str);

    private native void ZIDL_EX(long j16, long j17, int i16, byte[] bArr);

    private native void ZIDL_FX(long j16, long j17, boolean z16, long j18, byte[] bArr);

    private native void ZIDL_GX(long j16, long j17, boolean z16, long j18, byte[] bArr);

    private native void ZIDL_HX(long j16, long j17, byte[] bArr);

    private native void ZIDL_II(long j16, String str, long j17, long j18);

    private native void ZIDL_JX(long j16, long j17);

    private native void ZIDL_LX(long j16, long j17, byte[] bArr);

    private native void ZIDL_MX(long j16, long j17, byte[] bArr);

    private native void ZIDL_NX(long j16, long j17, byte[] bArr);

    private native void ZIDL_OI(long j16, String str, long j17, long j18);

    private native void ZIDL_PX(long j16, long j17, byte[] bArr);

    private native void ZIDL_QX(long j16, long j17, byte[][] bArr);

    private native void ZIDL_RX(long j16, long j17);

    private native void ZIDL_SX(long j16, long j17);

    private native void ZIDL_TX(long j16, long j17, byte[] bArr);

    private native void ZIDL_UX(long j16, long j17, byte[] bArr);

    private native void ZIDL_VX(long j16, long j17, byte[][] bArr);

    private native void ZIDL_WX(long j16, long j17, byte[] bArr);

    private native void ZIDL_XX(long j16, long j17, long j18, long j19);

    private native void ZIDL_YX(long j16, long j17, long j18, String[] strArr);

    @Override // com.tencent.wechat.aff.affroam.i0
    public void A(long j16, String str) {
        ZIDL_DX(this.nativeHandler, j16, str);
    }

    @Override // com.tencent.wechat.aff.affroam.i0
    public void G(long j16, byte[] bArr) {
        ZIDL_UX(this.nativeHandler, j16, bArr);
    }

    @Override // com.tencent.wechat.aff.affroam.i0
    public void Y(long j16, byte[] bArr) {
        ZIDL_TX(this.nativeHandler, j16, bArr);
    }

    public void ZIDL_A(boolean z16) {
        this.f202338a.getClass();
    }

    public void ZIDL_BV(long j16, String[] strArr, int i16) {
        j0 j0Var = this.f202338a;
        ZidlUtil.stringArrayToList(strArr);
        j0Var.getClass();
    }

    public void ZIDL_CV(long j16, long[] jArr, boolean z16) {
        j0 j0Var = this.f202338a;
        ArrayList<Long> arrayListLongArrayToList = ZidlUtil.longArrayToList(jArr);
        ah1.t1 t1Var = (ah1.t1) j0Var;
        t1Var.getClass();
        v55.i1.a("getRoamFileEncKeyAsync " + j16, new ah1.p1(j16, arrayListLongArrayToList, z16, t1Var));
    }

    public void ZIDL_DV(long j16, String str) {
        ah1.t1 t1Var = (ah1.t1) this.f202338a;
        t1Var.getClass();
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "[+] getAdamTunnelCryptoInfoAsync taskId = " + j16 + ", cryptoMaterial = " + str, null);
        StringBuilder sb6 = new StringBuilder("getAdamTunnelCryptoInfoAsync ");
        sb6.append(j16);
        v55.i1.a(sb6.toString(), new ah1.f1(str, t1Var, j16));
    }

    public void ZIDL_EV(long j16, byte[] bArr) {
        ah1.t1 t1Var = (ah1.t1) this.f202338a;
        t1Var.getClass();
        StringBuilder sb6 = new StringBuilder("[+] getIlinkDeviceBindingSessionAsync taskId = ");
        sb6.append(j16);
        sb6.append(", req = ");
        sb6.append(bArr != null ? Integer.valueOf(bArr.length) : null);
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", sb6.toString(), null);
        com.tencent.mm.protobuf.f from = new ug1.a().parseFrom(bArr);
        kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.plugin.backup.proto.BuildRelationSessionReq");
        ug1.a aVar = (ug1.a) from;
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "[+] getIlinkDeviceBindingSessionAsync taskId = " + j16 + ", scene = " + aVar.f372775e + ", ilinkappid = " + aVar.f372776f + ", ticket = " + aVar.f372774d, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 8491;
        lVar.f66576c = "/cgi-bin/mmiot-bin/mmiot/mmiot_buildrelationsession";
        lVar.f66574a = aVar;
        lVar.f66575b = new ug1.b();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        iVar.j().K(new ah1.k1(t1Var, j16));
    }

    public void ZIDL_FV(long j16, long j17, String str, long j18, long j19, long j26, int i16) {
        ah1.t1 t1Var = (ah1.t1) this.f202338a;
        t1Var.getClass();
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "[+] getChatPackageAsync taskId = " + j16 + ", packageId = " + j17 + ", conversationId = " + str + ", fromTime = " + j18 + ", toTime = " + j19 + ", offset = " + j26 + ", limit = " + i16, null);
        if (str == null) {
            throw new RuntimeException("getChatPackageAsync conversationId is null");
        }
        synchronized (t1Var) {
            if (!t1Var.f3490d) {
                t1Var.f3490d = true;
                t1Var.f3488b = Executors.newFixedThreadPool(36, new ah1.b1("Roam-Backup-Pool"));
            }
        }
        ExecutorService executorService = t1Var.f3488b;
        kotlin.jvm.internal.o.d(executorService);
        ah1.i1 i1Var = new ah1.i1(str, j16, j18, j19, t1Var, j17, j26, i16);
        try {
            executorService.execute(i1Var);
        } catch (RejectedExecutionException e16) {
            m2.n("MicroMsg.RoamBackup.RoamProviderImpl", e16, String.valueOf(i1Var), new Object[0]);
        }
    }

    public void ZIDL_GV(long j16, String str, long j17, long j18, int i16) {
        this.f202338a.getClass();
    }

    public void ZIDL_HV(long j16, String str, int i16, long j17, String str2, String str3, boolean z16) {
        this.f202338a.getClass();
    }

    public void ZIDL_JV(long j16, byte[][] bArr) {
        j0 j0Var = this.f202338a;
        ZidlUtil.mmpbListUnSerializeFromBasic(m1.f202501g, bArr);
        j0Var.getClass();
    }

    public String ZIDL_K() {
        this.f202338a.getClass();
        return "";
    }

    public void ZIDL_LV(long j16, byte[] bArr) {
        j0 j0Var = this.f202338a;
        j0Var.getClass();
    }

    public void ZIDL_MV(long j16, byte[] bArr) {
        j0 j0Var = this.f202338a;
        j0Var.getClass();
    }

    public void ZIDL_NV(long j16, byte[] bArr) {
        j0 j0Var = this.f202338a;
        j0Var.getClass();
    }

    public void ZIDL_PV(long j16, byte[] bArr) {
        j0 j0Var = this.f202338a;
        j0Var.getClass();
    }

    public void ZIDL_QV(long j16, byte[] bArr) {
        j0 j0Var = this.f202338a;
        g gVar = (g) ZidlUtil.mmpbUnSerialize(g.f202439p, bArr);
        ah1.t1 t1Var = (ah1.t1) j0Var;
        t1Var.getClass();
        ((rd5.t0) rd5.t0.f344539d).p(new ah1.g1(gVar, t1Var, j16));
    }

    public void ZIDL_RV(long j16, long j17, String convId, byte[] bArr) {
        j0 j0Var = this.f202338a;
        gf5.f0 chatPackage = (gf5.f0) ZidlUtil.mmpbUnSerialize(gf5.f0.f239781f, bArr);
        ah1.t1 t1Var = (ah1.t1) j0Var;
        t1Var.getClass();
        kotlin.jvm.internal.o.g(convId, "convId");
        kotlin.jvm.internal.o.g(chatPackage, "chatPackage");
        synchronized (t1Var) {
            if (!t1Var.f3489c) {
                t1Var.a();
                t1Var.f3489c = true;
            }
        }
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "[+] [insertChatPackageAsync] Start, taskId = " + j16 + ", convId = " + convId, null);
        yg1.n.f436613a.f("Restore", "taskId=" + j16 + ", pkg = " + j17 + ", conv = " + convId + ", msgSize = " + chatPackage.f239782d.f239456d.size(), new Object[0]);
        rg1.m mVar = new rg1.m();
        kotlinx.coroutines.x0 x0Var = t1Var.f3491e;
        if (x0Var != null) {
            rg1.l.a(kotlinx.coroutines.l.d(x0Var, null, null, new ah1.q1(j16, convId, mVar, chatPackage, j17, t1Var, null), 3, null), new ah1.r1(j16));
        }
    }

    public void ZIDL_SV(long j16, long j17, String str, byte[] bArr) {
        j0 j0Var = this.f202338a;
        j0Var.getClass();
    }

    public void ZIDL_TV(long j16, byte[] reqBuf) {
        ah1.t1 t1Var = (ah1.t1) this.f202338a;
        t1Var.getClass();
        kotlin.jvm.internal.o.g(reqBuf, "reqBuf");
        hh1.l lVar = hh1.l.f261626a;
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "[+] getRoamBackupPackagesAsync taskId = " + j16 + ", req = " + reqBuf, null);
        ug1.o oVar = new ug1.o();
        oVar.parseFrom(reqBuf);
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66577d = 11705;
        lVar2.f66576c = "/cgi-bin/micromsg-bin/roambackuppackagesget";
        lVar2.f66574a = oVar;
        lVar2.f66575b = new ug1.p();
        com.tencent.mm.modelbase.o oVarA = lVar2.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        iVar.j().K(new ah1.l1(t1Var, j16));
    }

    public void ZIDL_UV(long j16, byte[] reqBuf) {
        ah1.t1 t1Var = (ah1.t1) this.f202338a;
        t1Var.getClass();
        kotlin.jvm.internal.o.g(reqBuf, "reqBuf");
        hh1.l lVar = hh1.l.f261626a;
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = -1;
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "setRoamBackupPackagesAsync taskId=" + j16, null);
        ug1.q qVar = new ug1.q();
        qVar.parseFrom(reqBuf);
        f0Var.f292775d = qVar.f372812d;
        LinkedList linkedList = qVar.f372813e;
        if (linkedList.size() > 0) {
            ug1.m mVar = (ug1.m) linkedList.getFirst();
            m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "[setRoamBackupPackagesAsync] beforeUpdate: pkgId=" + mVar.f372800d + ", version=" + mVar.f372801e + ", op=" + qVar.f372812d, null);
        } else {
            m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "[setRoamBackupPackagesAsync] beforeUpdate: op=" + qVar.f372812d, null);
        }
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66577d = 8290;
        lVar2.f66576c = "/cgi-bin/micromsg-bin/roambackuppackagesset";
        lVar2.f66574a = qVar;
        lVar2.f66575b = new ug1.r();
        com.tencent.mm.modelbase.o oVarA = lVar2.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        iVar.j().K(new ah1.s1(t1Var, j16, f0Var));
    }

    public void ZIDL_VV(long j16) {
        i0 i0Var = ((ah1.t1) this.f202338a).f3487a;
        if (i0Var != null) {
            ((ZIDL_Ya7nLCawB) i0Var).g0(j16, new ArrayList());
        }
    }

    public void ZIDL_WV(long j16) {
        ah1.t1 t1Var = (ah1.t1) this.f202338a;
        t1Var.getClass();
        ug1.k kVar = new ug1.k();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 15344;
        lVar.f66576c = "/cgi-bin/mmiot-bin/mmiot/mmiot_getdevicenetworkinfo";
        lVar.f66574a = kVar;
        lVar.f66575b = new ug1.l();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        iVar.j().K(new ah1.j1(t1Var, j16));
    }

    public void ZIDL_XV(long j16) {
        ah1.t1 t1Var = (ah1.t1) this.f202338a;
        t1Var.getClass();
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            i0 i0Var = t1Var.f3487a;
            if (i0Var != null) {
                ((ZIDL_Ya7nLCawB) i0Var).f0(j16, statFs.getAvailableBytes(), 0L);
            }
        } catch (Throwable unused) {
            i0 i0Var2 = t1Var.f3487a;
            if (i0Var2 != null) {
                ((ZIDL_Ya7nLCawB) i0Var2).f0(j16, Database.DictDefaultMatchValue, 0L);
            }
        }
    }

    public void ZIDL_YV(long j16, String str, long[] jArr, String[] strArr, int[] iArr) {
        j0 j0Var = this.f202338a;
        ArrayList<Long> arrayListLongArrayToList = ZidlUtil.longArrayToList(jArr);
        ArrayList<String> arrayListStringArrayToList = ZidlUtil.stringArrayToList(strArr);
        ArrayList<Integer> arrayListIntArrayToList = ZidlUtil.intArrayToList(iArr);
        ah1.t1 t1Var = (ah1.t1) j0Var;
        t1Var.getClass();
        if (str == null || arrayListLongArrayToList == null || arrayListStringArrayToList == null || arrayListIntArrayToList == null) {
            throw new RuntimeException("filterRestoreMediaAsync argument is null");
        }
        synchronized (t1Var) {
            if (!t1Var.f3489c) {
                t1Var.a();
                t1Var.f3489c = true;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (vg1.g.f381517a.b(str)) {
            ExecutorService executorService = t1Var.f3493g;
            kotlin.jvm.internal.o.d(executorService);
            ((ThreadPoolExecutor) executorService).execute(new ah1.d1(str, j16, jCurrentTimeMillis, arrayListLongArrayToList, arrayListStringArrayToList, arrayListIntArrayToList, t1Var));
            return;
        }
        i0 i0Var = t1Var.f3487a;
        if (i0Var != null) {
            ((ZIDL_Ya7nLCawB) i0Var).a(j16, 0L, new ArrayList());
        }
    }

    @Override // com.tencent.wechat.aff.affroam.i0
    public void a(long j16, long j17, ArrayList arrayList) {
        ZIDL_YX(this.nativeHandler, j16, j17, ZidlUtil.stringListToArray(arrayList));
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        j0 j0Var = (j0) obj;
        this.f202338a = j0Var;
        ah1.t1 t1Var = (ah1.t1) j0Var;
        t1Var.getClass();
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "setCallback", null);
        t1Var.f3487a = this;
        com.tencent.mm.plugin.backup.roambackup.q0.f87258c.add(t1Var);
    }

    @Override // com.tencent.wechat.aff.affroam.i0
    public void b(long j16) {
        ZIDL_RX(this.nativeHandler, j16);
    }

    @Override // com.tencent.wechat.aff.affroam.i0
    public void c(long j16, boolean z16, long j17, gf5.f0 f0Var) {
        ZIDL_FX(this.nativeHandler, j16, z16, j17, f0Var.toByteArrayOrNull());
    }

    @Override // com.tencent.wechat.aff.affroam.i0
    public void d0(long j16, byte[] bArr) {
        ZIDL_WX(this.nativeHandler, j16, bArr);
    }

    @Override // com.tencent.wechat.aff.affroam.i0
    public void e(long j16, int i16, boolean z16, b0 b0Var) {
        ZIDL_CX(this.nativeHandler, j16, i16, z16, b0Var.toByteArrayOrNull());
    }

    @Override // com.tencent.wechat.aff.affroam.i0
    public void f(long j16, ArrayList arrayList) {
        ZIDL_QX(this.nativeHandler, j16, ZidlUtil.mmpbListSerializeToBasic(arrayList));
    }

    public void f0(long j16, long j17, long j18) {
        ZIDL_XX(this.nativeHandler, j16, j17, j18);
    }

    public void g0(long j16, ArrayList arrayList) {
        ZIDL_VX(this.nativeHandler, j16, ZidlUtil.mmpbListSerializeToBasic(arrayList));
    }

    @Override // com.tencent.wechat.aff.affroam.i0
    public void r(long j16, int i16, byte[] bArr) {
        ZIDL_EX(this.nativeHandler, j16, i16, bArr);
    }
}
