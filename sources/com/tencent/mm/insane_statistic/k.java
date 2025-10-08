package com.tencent.mm.insane_statistic;

import android.content.Context;
import bv4.n0;
import bv4.w;
import d30.i0;
import o30.r;
import qr.x0;
import rd5.t0;

@cv4.b
/* loaded from: classes7.dex */
public class k extends w implements i0, k30.b {
    @Override // k30.b
    public void W(final k30.c cVar) {
        if (cVar.f285929b == k30.d.f285939f && cVar.f285933f && cVar.f285935h != null) {
            if (((r) ((x0) n0.c(x0.class))).Ra(cVar.f285928a.f285956d)) {
                return;
            }
            ((t0) t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.insane_statistic.k$$a
                /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void run() {
                    /*
                        r11 = this;
                        k30.c r0 = r1
                        k30.g r1 = r0.f285928a
                        d30.o0 r1 = r1.f285957e
                        int r8 = r1.f207679a
                        r2 = 6
                        r3 = 1
                        if (r8 != r2) goto Le
                        r7 = r3
                        goto L10
                    Le:
                        r2 = 0
                        r7 = r2
                    L10:
                        java.lang.String r2 = r1.f207684f
                        if (r2 == 0) goto L2d
                        un4.b r2 = new un4.b
                        r2.<init>()
                        java.lang.String r1 = r1.f207684f
                        r2.fromXml(r1)
                        un4.q r1 = r2.u()
                        if (r1 == 0) goto L2d
                        un4.q r1 = r2.u()
                        java.lang.String r1 = r1.D()
                        goto L2f
                    L2d:
                        java.lang.String r1 = ""
                    L2f:
                        r9 = r1
                        k30.g r1 = r0.f285928a
                        java.lang.String r2 = r1.f285956d
                        long r4 = r0.f285930c
                        com.tencent.mm.storage.i8 r5 = sn0.g0.ch(r2, r4)
                        wq4.kh6 r2 = new wq4.kh6
                        r2.<init>()
                        wq4.oh5 r4 = new wq4.oh5
                        r4.<init>()
                        java.lang.String r1 = r1.f285956d
                        r4.f406577d = r1
                        r4.f406578e = r3
                        r2.f403135f = r4
                        dm.g r1 = new dm.g
                        r1.<init>()
                        k30.f r2 = r0.f285935h
                        k30.e r3 = r0.f285934g
                        r4 = 0
                        if (r2 == 0) goto L80
                        if (r3 == 0) goto L80
                        java.lang.Object r6 = r2.f285952i
                        com.tencent.mm.modelbase.f r6 = (com.tencent.mm.modelbase.f) r6
                        if (r6 == 0) goto L64
                        com.tencent.mm.modelbase.i r4 = r6.f66525f
                        com.tencent.mm.modelbase.o r4 = r4.f66557f
                    L64:
                        l30.h r3 = r3.f285943c
                        on4.d r3 = r3.f295499b
                        on4.a r6 = r3.o()
                        java.lang.String r6 = r6.o()
                        r1.field_fileId = r6
                        on4.a r3 = r3.o()
                        java.lang.String r3 = r3.getMd5()
                        r1.field_filemd5 = r3
                        java.lang.String r2 = r2.f285948e
                        r1.field_aesKey = r2
                    L80:
                        r6 = r4
                        java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
                        java.lang.String r3 = r1.field_fileId
                        java.lang.String r4 = r1.field_filemd5
                        java.lang.String r10 = r1.field_aesKey
                        java.lang.Object[] r2 = new java.lang.Object[]{r9, r2, r3, r4, r10}
                        java.lang.String r3 = "MicroMsg.OnNetSceneUploadMsgImgEnd"
                        java.lang.String r4 = "onSendImgTask finish uuid:%s source:%s fileId:%s fileMd5:%s aeskey:%s"
                        com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
                        com.tencent.mm.insane_statistic.l r10 = new com.tencent.mm.insane_statistic.l
                        long r3 = r0.f285931d
                        r2 = r10
                        r2.<init>(r3, r5, r6, r7, r8, r9)
                        com.tencent.mm.insane_statistic.l.a(r10, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.insane_statistic.k$$a.run():void");
                }
            });
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        ((r) ((x0) n0.c(x0.class))).Fa(this);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        ((r) ((x0) n0.c(x0.class))).Sa(this);
    }
}
