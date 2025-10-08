package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes6.dex */
public class g implements com.tencent.mm.plugin.downloader.model.g1 {

    /* renamed from: d */
    public final /* synthetic */ AppChooserUI f181180d;

    public g(AppChooserUI appChooserUI) {
        this.f181180d = appChooserUI;
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void b(long j16, int i16, boolean z16) {
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        AppChooserUI appChooserUI = this.f181180d;
        r2VarD.w(AppChooserUI.L6(274560, appChooserUI.H, appChooserUI.f180912u), 0L);
        appChooserUI.P6(e0.UNINSTALL);
        a0 a0Var = appChooserUI.f180899f;
        if (a0Var != null) {
            a0Var.notifyDataSetChanged();
        }
        WxRecyclerAdapter wxRecyclerAdapter = appChooserUI.f180902i;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void f(long j16, String str, boolean z16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || !com.tencent.mm.vfs.w6.k(str)) {
            return;
        }
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        AppChooserUI appChooserUI = this.f181180d;
        r2VarD.w(AppChooserUI.L6(274560, appChooserUI.H, appChooserUI.f180912u), Long.valueOf(appChooserUI.N));
        appChooserUI.P6(e0.DOWNLOADED);
        a0 a0Var = appChooserUI.f180899f;
        if (a0Var != null && appChooserUI.N == j16) {
            a0Var.notifyDataSetChanged();
        }
        WxRecyclerAdapter wxRecyclerAdapter = appChooserUI.f180902i;
        if (wxRecyclerAdapter == null || appChooserUI.N != j16) {
            return;
        }
        wxRecyclerAdapter.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void l(long j16) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void n(long j16, String str, long j17, long j18) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void o(long j16, String str) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void p(long j16) {
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        AppChooserUI appChooserUI = this.f181180d;
        r2VarD.w(AppChooserUI.L6(274560, appChooserUI.H, appChooserUI.f180912u), 0L);
        appChooserUI.P6(e0.UNINSTALL);
        a0 a0Var = appChooserUI.f180899f;
        if (a0Var != null) {
            a0Var.notifyDataSetChanged();
        }
        WxRecyclerAdapter wxRecyclerAdapter = appChooserUI.f180902i;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void q(long j16, String str) {
        AppChooserUI appChooserUI = this.f181180d;
        appChooserUI.N = j16;
        rg0.j1.u().d().w(AppChooserUI.L6(274560, appChooserUI.H, appChooserUI.f180912u), Long.valueOf(appChooserUI.N));
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j16);
        sb6.append("");
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void r(long j16) {
    }
}
