package com.tencent.mm.ui.chatting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppAttachNewDownloadUI f190056d;

    public q(AppAttachNewDownloadUI appAttachNewDownloadUI) {
        this.f190056d = appAttachNewDownloadUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/AppAttachNewDownloadUI$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        lw.h0 h0Var = (lw.h0) bv4.n0.c(lw.h0.class);
        String string = Integer.toString(hashCode());
        AppAttachNewDownloadUI appAttachNewDownloadUI = this.f190056d;
        ((kw.m) h0Var).aa(string, appAttachNewDownloadUI.F, com.tencent.mm.sdk.platformtools.z2.a(appAttachNewDownloadUI.D), 7L, appAttachNewDownloadUI.X6(), appAttachNewDownloadUI.b5());
        appAttachNewDownloadUI.R = true;
        bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
        String str = appAttachNewDownloadUI.C;
        String str2 = appAttachNewDownloadUI.F;
        ((as.a) vVar).getClass();
        com.tencent.mm.pluginsdk.ui.tools.f.n(appAttachNewDownloadUI, str, str2, 1, 1);
        appAttachNewDownloadUI.q7(false);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/AppAttachNewDownloadUI$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
