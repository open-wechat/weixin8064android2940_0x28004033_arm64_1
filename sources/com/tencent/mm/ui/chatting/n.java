package com.tencent.mm.ui.chatting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppAttachNewDownloadUI f189771d;

    public n(AppAttachNewDownloadUI appAttachNewDownloadUI) {
        this.f189771d = appAttachNewDownloadUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/AppAttachNewDownloadUI$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "cancel receive file", null);
        int i16 = AppAttachNewDownloadUI.S1;
        AppAttachNewDownloadUI appAttachNewDownloadUI = this.f189771d;
        appAttachNewDownloadUI.p7(14, -1);
        ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ma(appAttachNewDownloadUI.f186492w, null, 5, true);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().sb(appAttachNewDownloadUI.f186488u, appAttachNewDownloadUI.f186492w);
        appAttachNewDownloadUI.v7(false);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/AppAttachNewDownloadUI$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
