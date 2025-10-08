package com.tencent.mm.plugin.account.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ae implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegByMobileRegAIOUI f69414d;

    public ae(RegByMobileRegAIOUI regByMobileRegAIOUI) {
        this.f69414d = regByMobileRegAIOUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/RegByMobileRegAIOUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).ya(this.f69414d);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/RegByMobileRegAIOUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
