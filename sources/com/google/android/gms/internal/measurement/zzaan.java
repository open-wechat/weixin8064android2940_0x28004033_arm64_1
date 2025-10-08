package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
final class zzaan {
    public static String zza(zzaal zzaalVar, String str) throws SecurityException {
        StringBuilder sb6 = new StringBuilder();
        sb6.append("# ");
        sb6.append(str);
        zza(zzaalVar, sb6, 0);
        return sb6.toString();
    }

    public static final void zzb(StringBuilder sb6, int i16, String str, Object obj) throws SecurityException {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                zzb(sb6, i16, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it5 = ((Map) obj).entrySet().iterator();
            while (it5.hasNext()) {
                zzb(sb6, i16, str, (Map.Entry) it5.next());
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
            sb6.append(zzabg.zza(zzyw.zzfi((String) obj)));
            sb6.append('\"');
            return;
        }
        if (obj instanceof zzyw) {
            sb6.append(": \"");
            sb6.append(zzabg.zza((zzyw) obj));
            sb6.append('\"');
            return;
        }
        if (obj instanceof zzzq) {
            sb6.append(" {");
            zza((zzzq) obj, sb6, i16 + 2);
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
        zzb(sb6, i19, "key", entry.getKey());
        zzb(sb6, i19, "value", entry.getValue());
        sb6.append("\n");
        while (i17 < i16) {
            sb6.append(' ');
            i17++;
        }
        sb6.append("}");
    }

    private static final String zzfk(String str) {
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

    /* JADX WARN: Removed duplicated region for block: B:239:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void zza(com.google.android.gms.internal.measurement.zzaal r18, java.lang.StringBuilder r19, int r20) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 651
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzaan.zza(com.google.android.gms.internal.measurement.zzaal, java.lang.StringBuilder, int):void");
    }
}
