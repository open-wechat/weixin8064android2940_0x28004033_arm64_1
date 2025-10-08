package com.google.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public abstract class w8 {
    public static String a(List list) {
        StringBuilder sb6 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (sb6.length() > 0) {
                sb6.append(", ");
            }
            sb6.append(str);
        }
        return sb6.toString();
    }

    public static void b(r8 r8Var, String str, List list) {
        for (b4 b4Var : r8Var.getDescriptorForType().n()) {
            if (b4Var.r() && !r8Var.hasField(b4Var)) {
                String strValueOf = String.valueOf(str);
                String strValueOf2 = String.valueOf(b4Var.getName());
                list.add(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
            }
        }
        for (Map.Entry entry : r8Var.getAllFields().entrySet()) {
            b4 b4Var2 = (b4) entry.getKey();
            Object value = entry.getValue();
            if (b4Var2.f26530m.f26475d == z3.MESSAGE) {
                if (b4Var2.l1()) {
                    Iterator it = ((List) value).iterator();
                    int i16 = 0;
                    while (it.hasNext()) {
                        b((r8) it.next(), d(str, b4Var2, i16), list);
                        i16++;
                    }
                } else if (r8Var.hasField(b4Var2)) {
                    b((r8) value, d(str, b4Var2, -1), list);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(com.google.protobuf.d0 r7, com.google.protobuf.sa r8, com.google.protobuf.t4 r9, com.google.protobuf.r3 r10, com.google.protobuf.v8 r11, int r12) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.w8.c(com.google.protobuf.d0, com.google.protobuf.sa, com.google.protobuf.t4, com.google.protobuf.r3, com.google.protobuf.v8, int):boolean");
    }

    public static String d(String str, b4 b4Var, int i16) {
        StringBuilder sb6 = new StringBuilder(str);
        if (b4Var.o()) {
            sb6.append('(');
            sb6.append(b4Var.f26526f);
            sb6.append(')');
        } else {
            sb6.append(b4Var.getName());
        }
        if (i16 != -1) {
            sb6.append('[');
            sb6.append(i16);
            sb6.append(']');
        }
        sb6.append('.');
        return sb6.toString();
    }
}
