package e41;

import com.tencent.mm.sdk.platformtools.m2;
import ph5.c1;

/* loaded from: classes8.dex */
public final class o implements k41.d {

    /* renamed from: a */
    public final /* synthetic */ String f218427a;

    /* renamed from: b */
    public final /* synthetic */ p f218428b;

    /* renamed from: c */
    public final /* synthetic */ int f218429c;

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f218430d;

    public o(String str, p pVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f218427a = str;
        this.f218428b = pVar;
        this.f218429c = i16;
        this.f218430d = lVar;
    }

    @Override // k41.d
    public final void a(k41.m mVar) {
        m2.j("MicroMsg.AppBrand.JsApiMakeBluetoothPair", "appId: " + this.f218427a + ", result: " + mVar, new Object[0]);
        int i16 = mVar.f286164a;
        int i17 = this.f218429c;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f218430d;
        p pVar = this.f218428b;
        if (i16 == 0) {
            m41.a.b(pVar, i17, lVar, null);
        } else {
            lVar.a(i17, pVar.p(mVar.f286165b, mVar.f286166c, c1.k(new oh5.l("errCode", Integer.valueOf(i16)))));
        }
    }
}
