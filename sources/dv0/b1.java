package dv0;

import com.tencent.mm.autogen.events.GetDisasterInfoEvent;
import com.tencent.mm.jni.utils.UtilsJni;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.protocal.MMProtocalJni;
import com.tencent.mm.sdk.platformtools.x8;
import tq4.ci;
import tq4.nh;
import wq4.ml4;
import wq4.qk4;

/* loaded from: classes11.dex */
public abstract class b1 {
    public static void a(int i16, byte[] bArr, byte[] bArr2, ml4 ml4Var) {
        boolean zUnpack;
        PByteArray pByteArray;
        nh nhVar = new nh();
        PByteArray pByteArray2 = new PByteArray();
        PByteArray pByteArray3 = new PByteArray();
        PInt pInt = new PInt();
        PInt pInt2 = new PInt();
        PInt pInt3 = new PInt(0);
        PInt pInt4 = new PInt(255);
        try {
            zUnpack = MMProtocalJni.unpack(pByteArray3, bArr, bArr2, pByteArray2, pInt, pInt2, pInt3, pInt4, new PInt(0), new PInt(0), new PInt(0));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSyncMgr", "summerdiz dealWithPushResp unpack ret:" + zUnpack + ", noticeid:" + zUnpack, Integer.valueOf(pInt3.value));
            if (pInt3.value != 0) {
                GetDisasterInfoEvent getDisasterInfoEvent = new GetDisasterInfoEvent();
                getDisasterInfoEvent.f51737g.f214087a = pInt3.value;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSyncMgr", "summerdiz publish GetDisasterInfoEvent noticeid[%d] publish[%b]", Integer.valueOf(pInt3.value), Boolean.valueOf(getDisasterInfoEvent.e()));
                pInt3.value = 0;
            }
            if (pInt2.value == 13) {
                rg0.j1.i();
                byte[] bArrC = rg0.j1.n().c(3);
                pByteArray = pByteArray3;
                pByteArray.value = UtilsJni.AesGcmDecryptWithUncompress(bArrC, pByteArray.value);
                StringBuilder sb6 = new StringBuilder("summerdiz dealWithPushResp unpack AES_GCM_ENCRYPT serverSession");
                int length = -1;
                sb6.append(bArrC == null ? -1 : bArrC.length);
                sb6.append(" new pr[");
                sb6.append(pByteArray.value);
                sb6.append(": ");
                byte[] bArr3 = pByteArray.value;
                if (bArr3 != null) {
                    length = bArr3.length;
                }
                sb6.append(length);
                sb6.append("]");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSyncMgr", sb6.toString(), null);
            } else {
                pByteArray = pByteArray3;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewSyncMgr", "unpack push resp failed: %s", e16);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NewSyncMgr", e16, "", new Object[0]);
        }
        if (!zUnpack) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewSyncMgr", "unpack push resp failed", null);
            return;
        }
        nhVar.setHeadExtFlags(pInt4.value);
        int i17 = pInt.value;
        if (i17 == -13) {
            nhVar.setRetCode(i17);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewSyncMgr", "unpack push resp failed session timeout", null);
            return;
        }
        nhVar.setRetCode(nhVar.fromProtoBuf(pByteArray.value));
        nhVar.setBufferSize(bArr.length);
        byte[] bArrA = e2.f216291a.a();
        byte[] bArrD = yy0.j1.d(nhVar.f366640a.f408361g);
        rg0.j1.i();
        rg0.m mVarB = rg0.j1.b();
        qk4 qk4Var = nhVar.f366640a;
        mVarB.E(qk4Var.f408362h, qk4Var.f408363i);
        rg0.m.B(nhVar.f366640a.f408362h);
        if (!x8.M0(bArrD) && ci.b(bArrA, bArrD)) {
            ((com.tencent.mm.plugin.zero.y0) ((eo4.f) bv4.n0.c(eo4.f.class))).da().g(nhVar, i16, ml4Var);
            if (pInt3.value != 0) {
                GetDisasterInfoEvent getDisasterInfoEvent2 = new GetDisasterInfoEvent();
                getDisasterInfoEvent2.f51737g.f214087a = pInt3.value;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSyncMgr", "summerdiz publish GetDisasterInfoEvent noticeid[%d] publish[%b]", Integer.valueOf(pInt3.value), Boolean.valueOf(getDisasterInfoEvent2.e()));
                pInt3.value = 0;
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewSyncMgr", "compareKeybuf syncKey failed", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b() {
        /*
            dv0.d2 r0 = dv0.e2.f216291a
            byte[] r0 = r0.a()
            int r0 = r0.length
            if (r0 <= 0) goto L26
            rg0.j1.i()
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            r1 = 0
            r2 = 15
            java.lang.Object r0 = r0.l(r2, r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = com.tencent.mm.sdk.platformtools.x8.q1(r0)
            if (r0 != 0) goto L24
            goto L26
        L24:
            r0 = 0
            goto L27
        L26:
            r0 = 1
        L27:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "MicroMsg.NewSyncMgr"
            java.lang.String r3 = "summerinit needInit ret[%b]"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: dv0.b1.b():boolean");
    }
}
