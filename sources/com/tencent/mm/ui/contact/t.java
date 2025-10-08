package com.tencent.mm.ui.contact;

import android.widget.ListView;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.contact.AddressUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddressUI.AddressUIFragment f194237d;

    public t(AddressUI.AddressUIFragment addressUIFragment) {
        this.f194237d = addressUIFragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = AddressUI.AddressUIFragment.Y;
        AddressUI.AddressUIFragment addressUIFragment = this.f194237d;
        LauncherUI launcherUI = (LauncherUI) addressUIFragment.getContext();
        if (launcherUI == null || launcherUI.V6().f185352e == 1) {
            ListView listView = addressUIFragment.f193377o;
            ArrayList arrayList = new ArrayList();
            arrayList.add(listView);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment", "doubleTap", "()V", "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_", "scrollToTop", "(Landroid/widget/ListView;)V");
            com.tencent.mm.sdk.platformtools.m.a((ListView) arrayList.get(0));
            ie0.a.f(obj, "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment", "doubleTap", "()V", "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_", "scrollToTop", "(Landroid/widget/ListView;)V");
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(new j(addressUIFragment), 300L);
        }
    }
}
