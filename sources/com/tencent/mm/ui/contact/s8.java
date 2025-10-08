package com.tencent.mm.ui.contact;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class s8 {
    public static final boolean a(ArrayList arrayList) {
        kotlin.jvm.internal.o.g(arrayList, "<this>");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((u8) it.next()).f194261e == 0) {
                return true;
            }
        }
        return false;
    }
}
