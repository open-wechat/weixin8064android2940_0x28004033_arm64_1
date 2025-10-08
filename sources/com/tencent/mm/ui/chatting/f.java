package com.tencent.mm.ui.chatting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppAttachNewDownloadUI f188515d;

    public f(AppAttachNewDownloadUI appAttachNewDownloadUI) {
        this.f188515d = appAttachNewDownloadUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/AppAttachNewDownloadUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ra1.v0 v0Var = this.f188515d.I1;
        if (v0Var != null) {
            v0Var.t();
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/AppAttachNewDownloadUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
