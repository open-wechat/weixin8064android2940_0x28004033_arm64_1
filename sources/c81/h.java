package c81;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class h implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f20702d;

    public h(m mVar) {
        this.f20702d = mVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean zIsSDCardAvailable;
        m mVar = this.f20702d;
        try {
            zIsSDCardAvailable = mVar.f20652f.isSDCardAvailable();
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrand.HTMLViewScanHelper", "onMenuItemClick fail, ex = " + e16.getMessage(), null);
            zIsSDCardAvailable = false;
        }
        try {
            m2.j("MicroMsg.AppBrand.HTMLViewScanHelper", "onMenuItemClick saveImage2SD with url[%s]", mVar.f20731n);
            Context contextA = mVar.a();
            String str = mVar.f20731n;
            mVar.b();
            z8.m(contextA, str, "", com.tencent.xweb.d.g().a(mVar.f20731n), zIsSDCardAvailable, null);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrand.HTMLViewScanHelper", "save to sdcard failed : %s", e17.getMessage());
        }
        return true;
    }
}
