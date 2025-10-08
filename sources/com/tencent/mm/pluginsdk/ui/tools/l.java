package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes6.dex */
public class l implements pp4.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppChooserUI f181310a;

    public l(AppChooserUI appChooserUI) {
        this.f181310a = appChooserUI;
    }

    @Override // pp4.d
    public void a(boolean z16) {
        AppChooserUI appChooserUI = this.f181310a;
        if (z16) {
            appChooserUI.P6(e0.DOWNLOADED);
            a0 a0Var = appChooserUI.f180899f;
            if (a0Var != null) {
                a0Var.notifyDataSetChanged();
            }
            WxRecyclerAdapter wxRecyclerAdapter = appChooserUI.f180902i;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyDataSetChanged();
                return;
            }
            return;
        }
        rg0.j1.u().d().w(AppChooserUI.L6(274560, appChooserUI.H, appChooserUI.f180912u), 0L);
        appChooserUI.P6(e0.UNINSTALL);
        a0 a0Var2 = appChooserUI.f180899f;
        if (a0Var2 != null) {
            a0Var2.notifyDataSetChanged();
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = appChooserUI.f180902i;
        if (wxRecyclerAdapter2 != null) {
            wxRecyclerAdapter2.notifyDataSetChanged();
        }
    }
}
