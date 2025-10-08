package com.tencent.mm.contact;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class b {
    public static ArrayList a(String str) {
        if (x8.K0(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = str.split(",");
        if (strArrSplit != null) {
            for (String str2 : strArrSplit) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    public static String b(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() < 1) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            stringBuffer.append((String) it.next());
            stringBuffer.append(",");
        }
        return stringBuffer.toString();
    }
}
