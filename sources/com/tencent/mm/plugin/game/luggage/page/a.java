package com.tencent.mm.plugin.game.luggage.page;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import me.imid.swipebacklayout.lib.SwipeBackLayout;

/* loaded from: classes6.dex */
public class a extends x0 {
    public a(zc.x xVar, zc.o0 o0Var, Bundle bundle) {
        super(xVar, o0Var, bundle);
        SwipeBackLayout swipeBackLayout = this.f443452m;
        if (swipeBackLayout != null) {
            swipeBackLayout.setEnableGesture(false);
        }
        ((b0) this.f172146p).setShouldCleanPkgWhenDestroy(true);
        this.f443450h.setTag("game_float_view_tag");
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0, com.tencent.mm.plugin.webview.luggage.e0
    public void D(int i16, String str, String str2) {
        p(false);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.e0
    public void H(String str) {
        this.f172149q.setPullDownEnabled(false);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.e0
    public void I(String str, int i16) {
        super.I("\u5fae\u4fe1\u6e38\u620f", i16);
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0
    public void T(boolean z16) {
        super.T(z16);
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0
    public void U() {
    }

    @Override // zc.u0, zc.k
    public boolean c() {
        q();
        return true;
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0, zc.k
    public void g() {
        m2.j("MicroMsg.GameFloatLayerWebPage", "onForeground", null);
        super.g();
        I("\u5fae\u4fe1\u6e38\u620f", 0);
        this.f172149q.g();
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0, com.tencent.mm.plugin.webview.luggage.e0, zc.u0
    public View k() {
        View viewK = super.k();
        this.f172153s.setBackgroundColor(0);
        return viewK;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.e0
    public boolean n() {
        return false;
    }
}
