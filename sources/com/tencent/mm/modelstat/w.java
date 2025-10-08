package com.tencent.mm.modelstat;

import com.tencent.mm.modelbase.i1;
import com.tencent.mm.network.v2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import rg0.j1;

/* loaded from: classes11.dex */
public class w extends cx0.b implements i1 {

    /* renamed from: d */
    public static final String f67460d = ke3.b.a("\u00e3\u00ad\u00a2\u00ac\u00e7\u00bf\u00bb\u00a8\u00aa\u00a7\u00a3\u00ac\u00ae\u00a5\u00ed") + "$" + ke3.b.a("\u00b5\u00b4\u00a8\u00a3\u00a4\u00b1\u00b0");

    /* renamed from: e */
    public static final String f67461e = ke3.b.a("\u00b5\u00b9\u00aa\u00aa\u00e4\u00a4\u00ae\u00b0\u00e8\u00a3\u00bf\u00b0\u00ae\u00b0\u00b7");

    public static long Uc(r6 r6Var, long j16) {
        long jZ;
        long j17 = 0;
        try {
            r6[] r6VarArrE = r6Var.E();
            for (int i16 = 0; i16 < r6VarArrE.length; i16++) {
                if (r6VarArrE[i16].w()) {
                    jZ = Uc(r6VarArrE[i16], j16);
                } else {
                    if (r6VarArrE[i16].z() > j16) {
                        m2.j("MicroMsg.NetStatMsgExtension", "getFolderSize filesize:%s [%s]", Long.valueOf(r6VarArrE[i16].z()), r6VarArrE[i16].t());
                    }
                    jZ = r6VarArrE[i16].z();
                }
                j17 += jZ;
            }
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.NetStatMsgExtension", "getFolderSize :%s", c4.c(e16));
        }
        return j17;
    }

    @Override // cx0.c
    public void Kg(final int i16, final int i17, final int i18, final int i19) {
        if (!j1.b().m()) {
            m2.j("MicroMsg.NetStatMsgExtension", "account not initialized", null);
        } else {
            if (!j1.i().f345513a.f345603d) {
                m2.j("MicroMsg.NetStatMsgExtension", "kernel has not startup", null);
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.modelstat.w$$a
                @Override // java.lang.Runnable
                public final void run() {
                    int i26 = i16;
                    Integer numValueOf = Integer.valueOf(i26);
                    int i27 = i17;
                    Integer numValueOf2 = Integer.valueOf(i27);
                    int i28 = i18;
                    Integer numValueOf3 = Integer.valueOf(i28);
                    int i29 = i19;
                    m2.j("MicroMsg.NetStatMsgExtension", "reportNetFlow wifi[%d, %d] mobile[%d, %d]", numValueOf, numValueOf2, numValueOf3, Integer.valueOf(i29));
                    if (v2.a(a3.f181960a)) {
                        e0.b(i26 > 0 ? i26 : 0L, i27 > 0 ? i27 : 0L, 0);
                    } else {
                        e0.a(i28 > 0 ? i28 : 0L, i29 > 0 ? i29 : 0L, 0);
                    }
                }
            }, "reportNetFlow");
        }
    }

    @Override // com.tencent.mm.modelbase.t0
    public void S6(com.tencent.mm.modelbase.r0 r0Var) {
    }

    /* JADX WARN: Removed duplicated region for block: B:387:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x06b1  */
    @Override // com.tencent.mm.modelbase.t0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.modelbase.q0 v5(com.tencent.mm.modelbase.p0 r24) throws org.json.JSONException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1752
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelstat.w.v5(com.tencent.mm.modelbase.p0):com.tencent.mm.modelbase.q0");
    }
}
