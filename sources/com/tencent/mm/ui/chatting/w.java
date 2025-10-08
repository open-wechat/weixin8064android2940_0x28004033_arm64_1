package com.tencent.mm.ui.chatting;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class w implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppAttachNewDownloadUI f193234d;

    public w(AppAttachNewDownloadUI appAttachNewDownloadUI) {
        this.f193234d = appAttachNewDownloadUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/AppAttachNewDownloadUI$27", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        AppAttachNewDownloadUI appAttachNewDownloadUI = this.f193234d;
        if (appAttachNewDownloadUI.M1 == null) {
            appAttachNewDownloadUI.M1 = new o55.r(appAttachNewDownloadUI.getContext());
        }
        AppAttachNewDownloadUI appAttachNewDownloadUI2 = this.f193234d;
        appAttachNewDownloadUI2.M1.h(view, appAttachNewDownloadUI2, appAttachNewDownloadUI2.P1, appAttachNewDownloadUI2.N1, appAttachNewDownloadUI2.O1);
        ie0.a.i(true, this, "com/tencent/mm/ui/chatting/AppAttachNewDownloadUI$27", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
