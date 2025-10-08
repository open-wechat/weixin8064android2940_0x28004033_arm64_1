package c81;

import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.tools.b9;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class i implements b9 {

    /* renamed from: a */
    public final /* synthetic */ j f20712a;

    public i(j jVar) {
        this.f20712a = jVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.b9
    public void a(String str) {
        m mVar = this.f20712a.f20715d;
        mVar.getClass();
        try {
            if (mVar.f20652f.rf(str) == 0) {
                co.a.makeText(mVar.a(), mVar.a().getString(R.string.cbq), 0).show();
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrand.HTMLViewScanHelper", "favoriteUrl fail, ex = " + e16.getMessage(), null);
        }
    }
}
