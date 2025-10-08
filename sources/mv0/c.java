package mv0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.vfs.w6;
import rg0.j1;

/* loaded from: classes8.dex */
public class c implements u0 {

    /* renamed from: f */
    public static c f307174f;

    /* renamed from: d */
    public boolean f307175d = false;

    /* renamed from: e */
    public int f307176e = 3;

    public void a() {
        m2.j("MicroMsg.ConfigListUpdater", "isUpdateing : " + this.f307175d, null);
        m2.j("MicroMsg.ConfigListUpdater", "isSDCardAvailable : " + j1.u().l(), null);
        if (this.f307175d || !j1.u().l()) {
            return;
        }
        this.f307175d = false;
        j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX, this);
        this.f307175d = true;
        j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX, this);
        ho.e eVarA = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).a();
        i0[] i0VarArrO0 = r0.fa().O0(7);
        if (i0VarArrO0.length != 0) {
            eVarA.getClass();
            if (!w6.k(ho.e.c(1))) {
                r0.fa().q0(7);
                m2.s("MicroMsg.ConfigListUpdater", "config file not exist, delete packageInfo, packageInfo size=" + i0VarArrO0.length, null);
            }
        }
        j1.n().f345592b.g(new g0(7));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var.getType() == 159) {
            m2.j("MicroMsg.ConfigListUpdater", "getPackageList sceneEnd, %s, %s", Integer.valueOf(i16), Integer.valueOf(i17));
            if (i16 == 0 && i17 == 0) {
                j1.u().d().w(81938, Long.valueOf(x8.i1()));
            } else {
                int i18 = this.f307176e - 1;
                this.f307176e = i18;
                if (i18 < 0) {
                    r2 r2VarD = j1.u().d();
                    boolean z16 = x8.f182599a;
                    r2VarD.w(81938, Long.valueOf(((System.currentTimeMillis() - 86400000) + 3600000) / 1000));
                    this.f307176e = 3;
                }
            }
            this.f307175d = false;
            j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX, this);
        }
    }
}
