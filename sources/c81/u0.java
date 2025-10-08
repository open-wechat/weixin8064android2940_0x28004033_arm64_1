package c81;

import android.os.Bundle;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.m5;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.mm.vfs.w6;
import yr.r3;

/* loaded from: classes6.dex */
public final class u0 extends h2 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v0 f20791h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MMWebView f20792i;

    public u0(v0 v0Var, MMWebView mMWebView) {
        this.f20791h = v0Var;
        this.f20792i = mMWebView;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public void L1(String str) {
        int iO = x8.O(str, 0);
        ((rd5.t0) rd5.t0.f344539d).B(new t0(this.f20791h, iO, str));
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public void R2(String str, String str2, int i16, int i17) {
        m mVar = this.f20791h.T1;
        if (mVar == null) {
            kotlin.jvm.internal.o.o("viewScanHelper");
            throw null;
        }
        vk4.s sVar = mVar.f20735r;
        if (sVar == null || str == null || !str.equals(sVar.f384089c)) {
            return;
        }
        boolean zN = ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).n(mVar.b());
        w80.c2 c2Var = (w80.c2) bv4.n0.c(w80.c2.class);
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = mVar.f20650d;
        boolean zK = oVar.k();
        ((v80.z1) c2Var).getClass();
        if (!com.tencent.mm.plugin.scanner.y0.c(i16, str2, zN, zK)) {
            ((xr.o) ((r3) bv4.n0.c(r3.class))).aa(oVar.getPageView(), false, i16, str2, true, false, mVar.b());
            mVar.f20730m = null;
            return;
        }
        if (!x8.K0(str)) {
            mVar.f20734q = w6.O(str, 0, -1);
        }
        vk4.s sVar2 = mVar.f20735r;
        if (sVar2 != null) {
            sVar2.b();
        }
        mVar.f20732o = i16;
        mVar.f20733p = i17;
        if (str2 == null || mVar.f20728h == null) {
            return;
        }
        if (x8.K0(str2)) {
            m2.s("MicroMsg.AppBrand.HTMLViewScanHelper", "processGetWXACodeNickName mResultOfImageUrl nil", null);
        } else {
            w80.c2 c2Var2 = (w80.c2) bv4.n0.c(w80.c2.class);
            int i18 = mVar.f20732o;
            ((v80.z1) c2Var2).getClass();
            if (com.tencent.mm.plugin.scanner.y0.e(i18, str2)) {
                m2.j("MicroMsg.AppBrand.HTMLViewScanHelper", "processGetWXACodeNickName", null);
                w80.g2 g2Var = mVar.f20736s;
                int i19 = mVar.f20732o;
                String strB = mVar.b();
                w80.x1 x1Var = new w80.x1(str2);
                x1Var.f389784b = 4;
                x1Var.f389785c = strB;
                ((ScanCodeSheetItemLogic) g2Var).i(i19, x1Var);
            }
        }
        mVar.f20730m = str2;
        m5 m5Var = mVar.f20728h;
        if (m5Var == null || !m5Var.f197254e.i()) {
            return;
        }
        oVar.runOnUiThread(new e(mVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0141 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean callback(int r12, android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c81.u0.callback(int, android.os.Bundle):boolean");
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public String eh() {
        return this.f20791h.E;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d7  */
    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.os.Bundle f1(int r11, android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 976
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c81.u0.f1(int, android.os.Bundle):android.os.Bundle");
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public String getCurrentUrl() {
        return this.f20791h.a0();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.w3, com.tencent.mm.plugin.webview.stub.z0
    public boolean rh(String str, String str2, Bundle bundle, boolean z16) {
        ((rd5.t0) rd5.t0.f344539d).B(new s0(this.f20791h, str, str2, bundle, z16));
        return false;
    }
}
