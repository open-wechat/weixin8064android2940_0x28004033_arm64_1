package com.tencent.wechat.aff.affroam;

import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes7.dex */
class ZIDL_esFfJ9_ZpK {
    static {
        new AtomicLong(0L);
    }

    private void ZIDL_AX(Object obj, int i16, long[] jArr) {
        ((b1) obj).a(i16, ZidlUtil.longArrayToList(jArr));
    }

    private void ZIDL_BX(Object obj, int i16, long[] jArr) {
        s.e.a(obj);
        ZidlUtil.longArrayToList(jArr);
        throw null;
    }

    private void ZIDL_CX(Object obj, int i16, byte[][] bArr) {
        ((d1) obj).a(i16, ZidlUtil.mmpbListUnSerializeFromBasic(g.f202439p, bArr));
    }

    private void ZIDL_DX(Object obj, int i16, byte[][] bArr) {
        ArrayList arrayListMmpbListUnSerializeFromBasic = ZidlUtil.mmpbListUnSerializeFromBasic(g.f202439p, bArr);
        com.tencent.mm.plugin.backup.roambackup.e0 e0Var = (com.tencent.mm.plugin.backup.roambackup.e0) ((e1) obj);
        e0Var.getClass();
        m2.j("MicroMsg.NewRoamBackupManager", "[+] Get all backup packages complete, error = " + i16 + ", pkgs.size= " + arrayListMmpbListUnSerializeFromBasic.size(), null);
        e0Var.f87164a.f292782d = arrayListMmpbListUnSerializeFromBasic;
        e0Var.f87165b.countDown();
    }

    private void ZIDL_FX(Object obj, int i16, byte[][] bArr) {
        ArrayList arrayListMmpbListUnSerializeFromBasic = ZidlUtil.mmpbListUnSerializeFromBasic(g.f202439p, bArr);
        com.tencent.mm.plugin.backup.roambackup.p0 p0Var = (com.tencent.mm.plugin.backup.roambackup.p0) ((f1) obj);
        p0Var.getClass();
        StringBuilder sb6 = new StringBuilder("[+] Update backup package complete, error = ");
        sb6.append(i16);
        sb6.append(", packageId = ");
        long j16 = p0Var.f87252a;
        sb6.append(j16);
        Object obj2 = null;
        m2.j("MicroMsg.NewRoamBackupManager", sb6.toString(), null);
        kotlin.jvm.internal.o.d(arrayListMmpbListUnSerializeFromBasic);
        Iterator it = arrayListMmpbListUnSerializeFromBasic.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((g) next).f202440d == j16) {
                obj2 = next;
                break;
            }
        }
        p0Var.f87253b.invoke(Integer.valueOf(i16), (g) obj2);
    }

    private void ZIDL_GX(Object obj, int i16, byte[][] bArr) {
        s.e.a(obj);
        ZidlUtil.mmpbListUnSerializeFromBasic(g.f202439p, bArr);
        throw null;
    }

    private void ZIDL_HX(Object obj, int i16) {
        com.tencent.mm.plugin.backup.roambackup.b0 b0Var = (com.tencent.mm.plugin.backup.roambackup.b0) ((c1) obj);
        b0Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - b0Var.f87148a;
        m2.j("MicroMsg.NewRoamBackupManager", "[+] Delete backup package complete, error = " + i16 + ", packageId = " + b0Var.f87149b + ", duration = " + jCurrentTimeMillis, null);
        com.tencent.mm.plugin.backup.roambackup.q0 q0Var = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
        g gVar = b0Var.f87150c;
        long j16 = gVar.f202448o.f202451d;
        int i17 = gVar.f202443g.f202603d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", Long.valueOf(jCurrentTimeMillis));
        linkedHashMap.put("pkgSize", Long.valueOf(j16));
        linkedHashMap.put("deviceType", Long.valueOf(i17));
        m2.j("MicroMsg.NewRoamBackupManager", "reportDeletePackage, extraInfoMap = " + linkedHashMap, null);
        com.tencent.mm.plugin.backup.roambackup.x1 x1Var = com.tencent.mm.plugin.backup.roambackup.x1.R;
        com.tencent.mm.plugin.backup.roambackup.k0 k0Var = new com.tencent.mm.plugin.backup.roambackup.k0(jCurrentTimeMillis, linkedHashMap);
        m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1Var, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 8L;
        roamBackupRecoverReport28098Struct.f57143e = 8L;
        k0Var.invoke(roamBackupRecoverReport28098Struct);
        roamBackupRecoverReport28098Struct.k();
        ((rd5.t0) rd5.t0.f344539d).j(new com.tencent.mm.plugin.backup.roambackup.z(b0Var.f87149b), 1500L);
        b0Var.f87151d.f15868d = 1.0f;
        q0Var.q(b0Var.f87149b);
        rd5.u0 u0Var = rd5.t0.f344539d;
        com.tencent.mm.plugin.backup.roambackup.a0 a0Var = new com.tencent.mm.plugin.backup.roambackup.a0(b0Var.f87149b, i16, b0Var.f87152e);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(a0Var, 500L, false);
    }

    private void ZIDL_IX(Object obj, int i16) {
        s.e.a(obj);
        throw null;
    }

    public native void ZIDL_AV(long j16, Object obj, byte[][] bArr);

    public native void ZIDL_BV(long j16, Object obj, byte[][] bArr);

    public native void ZIDL_CV(long j16, Object obj, boolean z16);

    public native void ZIDL_DV(long j16, Object obj, boolean z16);

    public native byte[] ZIDL_E(long j16, long j17);

    public native void ZIDL_FV(long j16, Object obj, byte[][] bArr);

    public native void ZIDL_GV(long j16, Object obj, byte[][] bArr);

    public native void ZIDL_HV(long j16, Object obj, long[] jArr);

    public native void ZIDL_IV(long j16, Object obj, long[] jArr);

    public native int ZIDL_J(long j16);

    public native void ZIDL_esFfJ9_ZpC(Object obj, String str, String str2);
}
