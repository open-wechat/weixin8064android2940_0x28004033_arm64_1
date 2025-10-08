package com.google.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class q8 {
    public static final String a(String str) {
        StringBuilder sb6 = new StringBuilder();
        for (int i16 = 0; i16 < str.length(); i16++) {
            char cCharAt = str.charAt(i16);
            if (Character.isUpperCase(cCharAt)) {
                sb6.append("_");
            }
            sb6.append(Character.toLowerCase(cCharAt));
        }
        return sb6.toString();
    }

    public static final void b(StringBuilder sb6, int i16, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                b(sb6, i16, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it5 = ((Map) obj).entrySet().iterator();
            while (it5.hasNext()) {
                b(sb6, i16, str, (Map.Entry) it5.next());
            }
            return;
        }
        sb6.append('\n');
        int i17 = 0;
        for (int i18 = 0; i18 < i16; i18++) {
            sb6.append(' ');
        }
        sb6.append(str);
        if (obj instanceof String) {
            sb6.append(": \"");
            sb6.append(ma.a(y.j((String) obj)));
            sb6.append('\"');
            return;
        }
        if (obj instanceof y) {
            sb6.append(": \"");
            sb6.append(ma.a((y) obj));
            sb6.append('\"');
            return;
        }
        if (obj instanceof n5) {
            sb6.append(" {");
            c((n5) obj, sb6, i16 + 2);
            sb6.append("\n");
            while (i17 < i16) {
                sb6.append(' ');
                i17++;
            }
            sb6.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb6.append(": ");
            sb6.append(obj.toString());
            return;
        }
        sb6.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i19 = i16 + 2;
        b(sb6, i19, "key", entry.getKey());
        b(sb6, i19, "value", entry.getValue());
        sb6.append("\n");
        while (i17 < i16) {
            sb6.append(' ');
            i17++;
        }
        sb6.append("}");
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(com.google.protobuf.o8 r13, java.lang.StringBuilder r14, int r15) {
        /*
            Method dump skipped, instructions count: 651
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.q8.c(com.google.protobuf.o8, java.lang.StringBuilder, int):void");
    }
}
