package com.tencent.mm.plugin.game.luggage.page;

import android.os.Bundle;
import com.tencent.mm.plugin.webview.luggage.u1;
import com.tencent.mm.sdk.platformtools.m2;
import me.imid.swipebacklayout.lib.SwipeBackLayout;

/* loaded from: classes6.dex */
public class b extends x0 {
    public b(zc.x xVar, zc.o0 o0Var, Bundle bundle) {
        super(xVar, o0Var, bundle);
        this.f172155t.setVisibility(8);
        this.M.post(new com.tencent.mm.plugin.webview.luggage.w0(this));
        SwipeBackLayout swipeBackLayout = this.f443452m;
        if (swipeBackLayout != null) {
            swipeBackLayout.setEnableGesture(false);
        }
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0, zc.k
    public void d() {
        m2.j("MicroMsg.GameInsertWebPage", "onBackground", null);
        B("onPause");
        this.f172146p.onPause();
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0, zc.k
    public void f() {
        if (this.V) {
            return;
        }
        this.V = true;
        m2.j("MicroMsg.GameInsertWebPage", "onDestroy", null);
        B("onDestroy");
        this.B.f172637j = null;
        synchronized (u1.f172594a) {
            u1.f172596c.remove(this);
            u1.f172597d.remove(u1.a(this));
        }
        com.tencent.mm.plugin.webview.permission.d dVar = this.f172144J;
        dVar.f173342p = true;
        dVar.f173328b.clear();
        this.f443451i.a();
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.x0, zc.k
    public void g() {
        m2.j("MicroMsg.GameInsertWebPage", "onForeground", null);
        B("onResume");
        this.f172146p.onResume();
    }

    @Override // com.tencent.mm.plugin.webview.luggage.e0
    public boolean n() {
        return false;
    }
}
