package ru0;

import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import wq4.hz2;
import wq4.iz2;

/* loaded from: classes2.dex */
public class r extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f349630d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f349631e;

    /* renamed from: f, reason: collision with root package name */
    public String f349632f = "";

    public r(double d16, double d17, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new hz2();
        lVar.f66575b = new iz2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/geocoderlocation";
        lVar.f66577d = WearableStatusCodes.ASSET_UNAVAILABLE;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f349631e = oVarA;
        hz2 hz2Var = (hz2) oVarA.f66620a.f66594a;
        hz2Var.f401177e = d16;
        hz2Var.f401176d = d17;
        hz2Var.f401180h = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f349630d = u0Var;
        return dispatch(sVar, this.f349631e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return WearableStatusCodes.ASSET_UNAVAILABLE;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 != 0 || i18 != 0) {
            u0 u0Var = this.f349630d;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        this.f349632f = ((iz2) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a).f401982d;
        u0 u0Var2 = this.f349630d;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
