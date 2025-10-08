package com.tencent.mm.ui.contact;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class i6 {

    /* renamed from: a */
    public static int f193879a;

    /* renamed from: b */
    public static List f193880b;

    /* renamed from: c */
    public static List f193881c;

    public static void a(List list) {
        List list2;
        if (f193880b != null && (list2 = f193881c) != null && list2.size() > 0 && list != null && list.size() > 0) {
            LinkedList linkedList = new LinkedList();
            LinkedList linkedList2 = new LinkedList();
            LinkedList linkedList3 = new LinkedList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!((LinkedList) f193880b).contains(str)) {
                    if (f193881c.contains(str)) {
                        linkedList.add(str);
                    } else {
                        linkedList2.add(str);
                    }
                }
            }
            for (int i16 = 0; i16 < f193881c.size(); i16++) {
                if (linkedList.contains(f193881c.get(i16))) {
                    linkedList3.add("" + i16);
                }
            }
            if (linkedList.size() > 0 || linkedList2.size() > 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18637, Integer.valueOf(f193879a), TextUtils.join(";", f193880b), TextUtils.join(";", f193881c), TextUtils.join(";", linkedList), TextUtils.join(";", linkedList2), TextUtils.join(";", linkedList3));
            }
        }
        f193880b = null;
        f193881c = null;
    }
}
