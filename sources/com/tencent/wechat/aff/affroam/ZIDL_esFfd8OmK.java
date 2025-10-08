package com.tencent.wechat.aff.affroam;

import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;

/* loaded from: classes7.dex */
class ZIDL_esFfd8OmK {
    static {
        new AtomicLong(0L);
    }

    private void ZIDL_FX(Object obj, int i16, byte[] bArr) {
        ((j1) obj).a(i16, (f) ZidlUtil.mmpbUnSerialize(f.f202432h, bArr));
    }

    private void ZIDL_GX(Object obj, int i16) {
        com.tencent.mm.plugin.backup.roambackup.y yVar = (com.tencent.mm.plugin.backup.roambackup.y) ((h1) obj);
        yVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - yVar.f87538a;
        StringBuilder sb6 = new StringBuilder("delete backup data complete, pkgId=");
        long j16 = yVar.f87539b;
        sb6.append(j16);
        sb6.append(", errorCode=");
        sb6.append(i16);
        sb6.append(", duration = ");
        sb6.append(jCurrentTimeMillis);
        m2.j("MicroMsg.NewRoamBackupManager", sb6.toString(), null);
        com.tencent.mm.plugin.backup.roambackup.q0 q0Var = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
        int size = yVar.f87541d.size();
        int i17 = yVar.f87542e.f202443g.f202603d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", Long.valueOf(jCurrentTimeMillis));
        linkedHashMap.put("isAll", Long.valueOf(yVar.f87540c ? 1L : 0L));
        linkedHashMap.put("conversationListSize", Long.valueOf(size));
        linkedHashMap.put("deviceType", Long.valueOf(i17));
        m2.j("MicroMsg.NewRoamBackupManager", "reportDeleteData, extraInfoMap = " + linkedHashMap, null);
        com.tencent.mm.plugin.backup.roambackup.x1 x1Var = com.tencent.mm.plugin.backup.roambackup.x1.Y;
        com.tencent.mm.plugin.backup.roambackup.j0 j0Var = new com.tencent.mm.plugin.backup.roambackup.j0(jCurrentTimeMillis, linkedHashMap);
        m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1Var, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 9L;
        roamBackupRecoverReport28098Struct.f57143e = 7L;
        j0Var.invoke(roamBackupRecoverReport28098Struct);
        roamBackupRecoverReport28098Struct.k();
        com.tencent.mm.plugin.backup.roambackup.b.f87146a.b(j16);
        q0Var.q(j16);
        ((ut.o1) bv4.n0.c(ut.o1.class)).ma(j16);
        di5.q qVar = com.tencent.mm.plugin.backup.roambackup.q0.f87261f;
        if (qVar != null) {
            qVar.invoke(Long.valueOf(j16), Integer.valueOf(i16), Boolean.FALSE);
        }
        q0Var.c();
        com.tencent.mm.plugin.backup.roambackup.q0.a(q0Var, yVar.f87539b, yVar.f87543f, yVar.f87544g, i16);
    }

    private void ZIDL_JX(Object obj, int i16, String[] strArr) {
        s.e.a(obj);
        ZidlUtil.stringArrayToList(strArr);
        throw null;
    }

    private void ZIDL_KX(Object obj, long j16, int i16, String str) {
        com.tencent.mm.plugin.backup.roambackup.e1 e1Var = (com.tencent.mm.plugin.backup.roambackup.e1) ((k1) obj);
        m2.j(e1Var.f87166a.f87245d, "[loadMediaAsync] invokeId=" + j16 + ", error=" + i16 + ", tempPath=" + str, null);
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) e1Var.f87167b).resumeWith(Result.m311constructorimpl(new oh5.l(Integer.valueOf(i16), str)));
    }

    public static native void ZIDL_esFfd8OmD(long j16, String str, String str2);

    public native int ZIDL_B(long j16, long j17);

    public native byte[] ZIDL_C(long j16);

    public native byte[] ZIDL_D(long j16, byte[] bArr);

    public native byte[] ZIDL_E(long j16, byte[] bArr);

    public native void ZIDL_FV(long j16, Object obj, long j17, long j18);

    public native void ZIDL_GV(long j16, Object obj, String[] strArr, boolean z16);

    public native void ZIDL_H(long j16, byte[] bArr);

    public native void ZIDL_I(long j16);

    public native void ZIDL_JV(long j16, Object obj, String str);

    public native void ZIDL_KV(long j16, Object obj, String str, long j17, long j18, String str2);

    public native void ZIDL_L(long j16, long j17, int i16);

    public native byte[] ZIDL_M(long j16);

    public native int ZIDL_N(long j16, byte[] bArr);

    public native long ZIDL_O(long j16, String str);

    public native void ZIDL_esFfd8OmC(Object obj, String str, String str2, Object obj2);
}
