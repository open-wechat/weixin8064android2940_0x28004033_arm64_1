package cz1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes8.dex */
public class m implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f207014d;

    public m(n nVar) {
        this.f207014d = nVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        boolean z16 = ((dz1.a) n1Var).f217563f == 0;
        m2.j("MicroMsg.ExtQrCodeHandler", "hy: check url done. errType: %d, errCode: %d, errMsg %s, scene: %b", Integer.valueOf(i16), Integer.valueOf(i17), str, Boolean.valueOf(z16));
        j1.n().f345592b.s(782, this);
        n nVar = this.f207014d;
        if (i16 == 0 && i17 == 0) {
            nVar.c(Boolean.valueOf(z16));
        } else {
            nVar.c(Boolean.FALSE);
        }
    }
}
