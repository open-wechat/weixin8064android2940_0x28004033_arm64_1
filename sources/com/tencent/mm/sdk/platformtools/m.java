package com.tencent.mm.sdk.platformtools;

import android.widget.ListView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public abstract class m {
    public static void a(ListView listView) {
        if (listView == null) {
            return;
        }
        if (listView.getFirstVisiblePosition() > 10) {
            listView.setSelection(10);
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(listView, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/SmoothScrollToPosition22", "doScroll", "(Landroid/widget/ListView;)V", "Undefined", "smoothScrollToPosition", "(I)V");
        listView.smoothScrollToPosition(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(listView, "com/tencent/mm/sdk/platformtools/SmoothScrollToPosition22", "doScroll", "(Landroid/widget/ListView;)V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
