package com.tencent.mm.plugin.zero;

import com.tencent.mars.mm.MMLogic;
import com.tencent.mm.jni.utils.UtilsJni;
import com.tencent.mm.plugin.messenger.foundation.d2;
import com.tencent.mm.protocal.MMProtocalJni;
import dv0.j2;
import r53.h3;
import r53.j4;
import r53.l4;
import wq4.jl4;
import wq4.ml4;
import wq4.vl5;

/* loaded from: classes11.dex */
public final class l1 extends ma5.c implements co4.r {
    @Override // co4.r
    public void q(final com.tencent.mm.booter.y0 y0Var, final int i16, final byte[] bArr, final byte[] bArr2, final ml4 ml4Var) {
        y(new m1(this, y0Var, i16, bArr, bArr2, ml4Var));
        zq.g.b(co4.t.class, new zq.o(y0Var, i16, bArr, bArr2, ml4Var) { // from class: com.tencent.mm.plugin.zero.l1$$a

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f178434a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ byte[] f178435b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ byte[] f178436c;

            {
                this.f178434a = i16;
                this.f178435b = bArr;
                this.f178436c = bArr2;
            }

            @Override // zq.o
            public final boolean a(zq.n nVar) {
                final int i17 = this.f178434a;
                final byte[] bArr3 = this.f178435b;
                final byte[] bArr4 = this.f178436c;
                final d2 d2Var = (d2) ((co4.t) nVar);
                d2Var.getClass();
                Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.messenger.foundation.d2$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte[] bArr5;
                        com.tencent.mm.network.s sVar;
                        byte[] bArr6 = bArr4;
                        d2Var.getClass();
                        if (i17 == 321 && (bArr5 = bArr3) != null) {
                            vl5 vl5Var = new vl5();
                            try {
                                vl5Var.parseFrom(bArr5);
                                byte[] bArrDecodeSecureNotifyData = vl5Var.f412619d.f181696a;
                                if (vl5Var.f412620e != null) {
                                    wq4.o1 o1Var = new wq4.o1();
                                    o1Var.parseFrom(vl5Var.f412620e.f181696a);
                                    if (o1Var.f406179d) {
                                        wq4.p1 p1Var = o1Var.f406180e;
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SecurityNotifyReceiverCallback", "summerbadcr MM_PKT_SILENCE_NOTIFY secureData[%d, %d, %d, %d, %d, %d]", Integer.valueOf(p1Var.f406953e), Integer.valueOf(p1Var.f406954f), Integer.valueOf(p1Var.f406955g), Integer.valueOf(p1Var.f406956h), Integer.valueOf(p1Var.f406957i), Integer.valueOf(p1Var.f406958m));
                                        int i18 = p1Var.f406953e;
                                        if (i18 == 13) {
                                            rg0.j1.i();
                                            byte[] bArrC = rg0.j1.n().c(3);
                                            bArrDecodeSecureNotifyData = UtilsJni.AesGcmDecryptWithUncompress(bArrC, bArrDecodeSecureNotifyData);
                                            Object[] objArr = new Object[2];
                                            int length = -1;
                                            objArr[0] = Integer.valueOf(bArrC == null ? -1 : bArrC.length);
                                            if (bArrDecodeSecureNotifyData != null) {
                                                length = bArrDecodeSecureNotifyData.length;
                                            }
                                            objArr[1] = Integer.valueOf(length);
                                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SecurityNotifyReceiverCallback", "summerbadcr MM_PKT_SILENCE_NOTIFY AES_GCM_ENCRYPT serverSession[%s] data[%s]", objArr);
                                        } else {
                                            bArrDecodeSecureNotifyData = MMProtocalJni.decodeSecureNotifyData(bArr6, i18, p1Var.f406954f, p1Var.f406955g, p1Var.f406956h, p1Var.f406957i, p1Var.f406958m, p1Var.f406959n, bArrDecodeSecureNotifyData);
                                        }
                                    }
                                }
                                jl4 jl4Var = new jl4();
                                jl4Var.parseFrom(bArrDecodeSecureNotifyData);
                                h3 h3Var = (h3) bv4.n0.c(h3.class);
                                com.tencent.mm.modelbase.p0 p0Var = new com.tencent.mm.modelbase.p0(jl4Var.f402519d, null);
                                ma5.d dVar = l4.f342408b;
                                j4 h2Var = dVar != null ? (j4) dVar.get() : null;
                                if (h2Var == null) {
                                    h2Var = new h2();
                                }
                                ((o1) h3Var).getClass();
                                n1.b(p0Var, com.tencent.mm.booter.w1.e(), h2Var);
                                rg0.j1.d().f66669d.ackActionNotify("", vl5Var.f412621f, MMLogic.ACTION_ACK_OK);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SecurityNotifyReceiverCallback", "deal succ, taskid:%d", Long.valueOf(vl5Var.f412621f));
                            } catch (Exception e16) {
                                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SecurityNotifyReceiverCallback", e16, "taskid:%d", Long.valueOf(vl5Var.f412621f));
                                com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
                                if (s1VarD == null || (sVar = s1VarD.f66669d) == null) {
                                    return;
                                }
                                sVar.ackActionNotify("", vl5Var.f412621f, MMLogic.ACTION_ACK_FAILED);
                            }
                        }
                    }
                };
                ((rd5.t0) rd5.t0.f344539d).h(runnable, j2.f216355f);
                return false;
            }
        });
    }
}
