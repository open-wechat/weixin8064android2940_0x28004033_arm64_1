package c81;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m2;
import xb0.f4;
import yb0.l3;

/* loaded from: classes6.dex */
public class j implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f20715d;

    public j(m mVar) {
        this.f20715d = mVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        m mVar = this.f20715d;
        try {
            boolean zIsSDCardAvailable = mVar.f20652f.isSDCardAvailable();
            String strReplaceAll = mVar.f20731n.replaceAll("tp=webp", "");
            l3 l3Var = (l3) bv4.n0.c(l3.class);
            Context contextA = mVar.a();
            String strA = com.tencent.xweb.d.g().a(strReplaceAll);
            i iVar = new i(this);
            ((f4) l3Var).getClass();
            z8.h(contextA, strReplaceAll, strA, zIsSDCardAvailable, iVar);
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrand.HTMLViewScanHelper", "onMenuItemClick fail, ex = " + e16.getMessage(), null);
            return true;
        }
    }
}
