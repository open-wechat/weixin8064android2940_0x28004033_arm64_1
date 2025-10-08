package f14;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public abstract class g extends n1 implements l0 {
    public abstract void K();

    public abstract void L(int i16, int i17, String str);

    public abstract void M(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr);

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneSoterBase", "onGYNetEnd errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        l lVar = new l(new f(this, null));
        boolean z16 = true;
        if (i17 == 4 && i18 == -3200) {
            jd5.b.d(new k(lVar), true, new i());
        } else if (i17 == 4 && i18 == -3202) {
            K();
        } else {
            z16 = false;
        }
        if (z16) {
            return;
        }
        M(i16, i17, i18, str, v0Var, bArr);
    }
}
