package com.tencent.mm.plugin.account.ui;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class eb implements View.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileInputUI f69502d;

    public eb(MobileInputUI mobileInputUI) {
        this.f69502d = mobileInputUI;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/MobileInputUI$8", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        if (66 != i16 || keyEvent.getAction() != 0) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/account/ui/MobileInputUI$8", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
            return false;
        }
        boolean zL6 = this.f69502d.L6();
        ie0.a.i(zL6, this, "com/tencent/mm/plugin/account/ui/MobileInputUI$8", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return zL6;
    }
}
