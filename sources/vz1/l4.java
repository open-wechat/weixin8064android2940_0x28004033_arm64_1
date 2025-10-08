package vz1;

import wq4.o63;
import wq4.p63;

/* loaded from: classes4.dex */
public class l4 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f387379d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f387380e = null;

    public l4() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new o63();
        lVar.f66575b = new p63();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getfavinfo";
        lVar.f66577d = 438;
        lVar.f66578e = 217;
        lVar.f66579f = 1000000217;
        this.f387379d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f387380e = u0Var;
        return dispatch(sVar, this.f387379d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 438;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            p63 p63Var = (p63) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            o1.z0(p63Var.f407138d);
            o1.y0(p63Var.f407139e);
            com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).edit().putLong("fav_mx_auto_download_size", p63Var.f407142h).commit();
            com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).edit().putLong("fav_mx_auto_upload_size", p63Var.f407141g).commit();
            com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).edit().putLong("fav_mx_file_size", p63Var.f407140f).commit();
        }
        this.f387380e.onSceneEnd(i17, i18, str, this);
    }
}
