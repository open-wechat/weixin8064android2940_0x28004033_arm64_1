package q44;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import r53.y3;
import wk5.n0;
import wq4.j80;
import wq4.lq4;
import wq4.uc4;

/* loaded from: classes7.dex */
public final class q implements y3, op4.f, x20.k {
    @Override // op4.f
    public void A0(String str, int i16, lq4 lq4Var) {
        m2.j("MicroMsg.TextStatus.PluginTextStatus", "onDeleteContact() called with: username = " + str + ", ret = " + i16 + ", oplogErrMsg = " + lq4Var, null);
        if (i16 == 0) {
            if (str == null || n0.K(str)) {
                return;
            }
            v.J(null, new p(str));
        }
    }

    @Override // r53.y3
    public void R(d3 d3Var, d3 d3Var2, uc4 uc4Var, byte[] bArr, boolean z16) {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    @Override // r53.y3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void X(com.tencent.mm.storage.d3 r23, com.tencent.mm.storage.d3 r24, wq4.uc4 r25, byte[] r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q44.q.X(com.tencent.mm.storage.d3, com.tencent.mm.storage.d3, wq4.uc4, byte[], boolean):void");
    }

    @Override // r53.y3
    public void j0(d3 d3Var, j80 j80Var) {
    }
}
