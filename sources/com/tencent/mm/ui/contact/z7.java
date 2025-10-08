package com.tencent.mm.ui.contact;

import android.widget.ListView;
import com.tencent.mm.ui.contact.OpenIMAddressUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class z7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ OpenIMAddressUI.OpenIMAddressUIFragment f194332d;

    public z7(OpenIMAddressUI.OpenIMAddressUIFragment openIMAddressUIFragment) {
        this.f194332d = openIMAddressUIFragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        OpenIMAddressUI.OpenIMAddressUIFragment openIMAddressUIFragment = this.f194332d;
        ListView listView = openIMAddressUIFragment.f193594e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(listView);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/contact/OpenIMAddressUI$OpenIMAddressUIFragment", "doubleTap", "()V", "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_", "scrollToTop", "(Landroid/widget/ListView;)V");
        com.tencent.mm.sdk.platformtools.m.a((ListView) arrayList.get(0));
        ie0.a.f(obj, "com/tencent/mm/ui/contact/OpenIMAddressUI$OpenIMAddressUIFragment", "doubleTap", "()V", "com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory_EXEC_", "scrollToTop", "(Landroid/widget/ListView;)V");
        new com.tencent.mm.sdk.platformtools.q3().postDelayed(new j7(openIMAddressUIFragment), 300L);
    }
}
