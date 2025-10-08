package c81;

import android.content.Context;
import android.view.ContextMenu;
import android.view.View;
import android.webkit.WebView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.m5;
import com.tencent.mm.ui.widget.MMWebView;
import v80.q2;
import w80.n2;
import yr.r3;

/* loaded from: classes6.dex */
public final class m extends a implements View.OnCreateContextMenuListener {

    /* renamed from: h */
    public m5 f20728h;

    /* renamed from: i */
    public long f20729i;

    /* renamed from: m */
    public String f20730m;

    /* renamed from: n */
    public String f20731n;

    /* renamed from: o */
    public int f20732o;

    /* renamed from: p */
    public int f20733p;

    /* renamed from: q */
    public byte[] f20734q;

    /* renamed from: r */
    public vk4.s f20735r;

    /* renamed from: s */
    public final w80.g2 f20736s;

    /* renamed from: t */
    public final vk4.r f20737t;

    public m(com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar) {
        super(oVar);
        this.f20734q = null;
        this.f20737t = new l(this);
        n2 n2Var = (n2) bv4.n0.c(n2.class);
        Context contextA = a();
        b bVar = new b(this);
        androidx.lifecycle.y lifecycleOwner = oVar.getPageView().getLifecycleOwner();
        ((q2) n2Var).getClass();
        this.f20736s = new ScanCodeSheetItemLogic(contextA, bVar, lifecycleOwner);
        try {
            m5 m5Var = new m5(a());
            this.f20728h = m5Var;
            m5Var.c(oVar.getWebView(), this, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrand.HTMLViewScanHelper", e16, "<init> initMenu() get exception", new Object[0]);
            this.f20728h = null;
        }
    }

    public final String b() {
        return ((com.tencent.mm.plugin.webview.core.q0) ((s1) this.f20650d.getController())).a0();
    }

    public final boolean c(ContextMenu contextMenu, String str) {
        boolean zIsSDCardAvailable;
        boolean zDa;
        try {
            zIsSDCardAvailable = this.f20652f.isSDCardAvailable();
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrand.HTMLViewScanHelper", "onCreateContextMenu fail, ex = " + e16.getMessage(), null);
            zIsSDCardAvailable = false;
        }
        if (!zIsSDCardAvailable || this.f20653g == null) {
            return true;
        }
        contextMenu.setHeaderTitle(R.string.lax);
        try {
            zDa = this.f20652f.da();
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrand.HTMLViewScanHelper", "get has setuin failed : %s", e17.getMessage());
            zDa = false;
        }
        boolean z16 = (this.f20653g.b().f181712d & 16384) > 0;
        boolean z17 = (this.f20653g.b().f181712d & 32768) > 0;
        m2.j("MicroMsg.AppBrand.HTMLViewScanHelper", "hasSetAcc = %b, canShareImage = %b, canFavImage = %b", Boolean.valueOf(zDa), Boolean.valueOf(z16), Boolean.valueOf(z17));
        if (zDa && z16) {
            contextMenu.add(0, 0, 0, a().getString(R.string.hr_)).setOnMenuItemClickListener(new g(this));
        }
        contextMenu.add(0, 0, 0, a().getString(R.string.i8c)).setOnMenuItemClickListener(new h(this));
        if (zDa && z17) {
            contextMenu.add(0, 0, 0, a().getString(R.string.hjg)).setOnMenuItemClickListener(new j(this));
        }
        this.f20728h.f197254e.o(null);
        String str2 = this.f20730m;
        if (str2 == null) {
            return false;
        }
        this.f20728h.f197254e.o(((ScanCodeSheetItemLogic) this.f20736s).b(new k(this, str2, str), this.f20732o, str2, 10));
        ((xr.o) ((r3) bv4.n0.c(r3.class))).aa(this.f20650d.getPageView(), true, this.f20732o, this.f20730m, true, false, b());
        return true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        com.tencent.xweb.d1 hitTestResult;
        boolean z16 = view instanceof WebView;
        vk4.r rVar = this.f20737t;
        MMWebView mMWebView = this.f20651e;
        if (z16) {
            com.tencent.xweb.d1 hitTestResult2 = mMWebView.getHitTestResult();
            if (hitTestResult2 == null) {
                return;
            }
            int i16 = hitTestResult2.f204228a;
            if (i16 == 5 || i16 == 8) {
                boolean zC = c(contextMenu, hitTestResult2.f204229b);
                this.f20731n = hitTestResult2.f204229b;
                if (zC || !this.f20653g.b().a()) {
                    return;
                }
                vk4.s sVar = new vk4.s();
                this.f20735r = sVar;
                sVar.a(mMWebView, rVar);
                return;
            }
            return;
        }
        if (!(view instanceof MMWebView) || (hitTestResult = ((MMWebView) view).getHitTestResult()) == null) {
            return;
        }
        int i17 = hitTestResult.f204228a;
        if (i17 == 5 || i17 == 8) {
            boolean zC2 = c(contextMenu, hitTestResult.f204229b);
            this.f20731n = hitTestResult.f204229b;
            if (zC2 || !this.f20653g.b().a()) {
                return;
            }
            vk4.s sVar2 = new vk4.s();
            this.f20735r = sVar2;
            sVar2.a(mMWebView, rVar);
        }
    }
}
