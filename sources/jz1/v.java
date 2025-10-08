package jz1;

import com.tencent.mm.modelbase.q1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.ji4;

/* loaded from: classes11.dex */
public abstract class v extends q1 {

    /* renamed from: f, reason: collision with root package name */
    public static String f284879f;

    /* renamed from: e, reason: collision with root package name */
    public u0 f284880e = null;

    public abstract int K(com.tencent.mm.network.s sVar, u0 u0Var);

    public abstract ji4 L(v0 v0Var);

    public abstract void M(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr);

    public abstract void N(String str);

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f284880e = u0Var;
        if (x8.K0(f284879f)) {
            return getType();
        }
        m2.j("MicroMsg.NetSceneFaceRsaBase", "hy: has ticket: %s", f284879f);
        N(f284879f);
        return K(sVar, u0Var);
    }
}
