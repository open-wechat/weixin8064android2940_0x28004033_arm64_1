package com.tencent.mm.contact;

import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class a {
    public static String a(ArrayList arrayList) {
        if (arrayList == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            stringBuffer.append((String) it.next());
            stringBuffer.append("\uff0c");
        }
        return stringBuffer.toString();
    }

    public static String[] b(d3 d3Var) {
        String str;
        if (d3Var == null || (str = d3Var.f248423x1) == null) {
            return null;
        }
        return str.split(d3Var.D1 == 0 ? "," : "\uff0c");
    }

    public static String[] c(d3 d3Var, String str) {
        if (str == null) {
            return null;
        }
        String str2 = ",";
        if (d3Var != null && d3Var.D1 != 0) {
            str2 = "\uff0c";
        }
        return str.split(str2);
    }

    public static void d(d3 d3Var) {
        if (d3Var != null) {
            d3Var.D1 = 1;
            d3Var.f248415u = true;
        }
    }
}
