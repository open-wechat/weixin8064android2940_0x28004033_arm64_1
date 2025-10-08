package xa1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f421828d;

    public p(q qVar) {
        this.f421828d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f421828d.f421829d.f81237m;
        if (tVar != null) {
            e eVar = (e) tVar;
            eVar.getClass();
            try {
                super/*android.app.Dialog*/.dismiss();
            } catch (Exception e16) {
                m2.s("MicroMsg.AppBrand.HybridOpenMaterialDialog", "super#dismiss, fail since " + e16, null);
            }
        }
    }
}
