package c81;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m2;
import xb0.f4;
import yb0.l3;

/* loaded from: classes6.dex */
public class g implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f20693d;

    public g(m mVar) {
        this.f20693d = mVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        m mVar = this.f20693d;
        try {
            boolean zIsSDCardAvailable = mVar.f20652f.isSDCardAvailable();
            l3 l3Var = (l3) bv4.n0.c(l3.class);
            Context contextA = mVar.a();
            String str = mVar.f20731n;
            String strA = com.tencent.xweb.d.g().a(mVar.f20731n);
            f fVar = new f(this);
            ((f4) l3Var).getClass();
            z8.h(contextA, str, strA, zIsSDCardAvailable, fVar);
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrand.HTMLViewScanHelper", "onMenuItemClick fail, ex = " + e16.getMessage(), null);
            return true;
        }
    }
}
