package com.tencent.mm.plugin.appbrand;

import android.database.Cursor;
import android.text.TextUtils;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class p implements so4.a {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:692:0x0b74  */
    /* JADX WARN: Type inference failed for: r1v139 */
    /* JADX WARN: Type inference failed for: r1v140 */
    /* JADX WARN: Type inference failed for: r1v148 */
    /* JADX WARN: Type inference failed for: r1v153 */
    /* JADX WARN: Type inference failed for: r1v154 */
    /* JADX WARN: Type inference failed for: r1v176 */
    /* JADX WARN: Type inference failed for: r3v72 */
    /* JADX WARN: Type inference failed for: r3v73 */
    /* JADX WARN: Type inference failed for: r3v74 */
    /* JADX WARN: Type inference failed for: r3v75 */
    /* JADX WARN: Type inference failed for: r3v76 */
    /* JADX WARN: Type inference failed for: r3v85 */
    /* JADX WARN: Type inference failed for: r5v185 */
    /* JADX WARN: Type inference failed for: r5v189 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    @Override // so4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(final android.content.Context r18, java.lang.String[] r19, java.lang.String r20) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 4700
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.p.a(android.content.Context, java.lang.String[], java.lang.String):boolean");
    }

    public List b(String str) {
        LinkedList linkedList = new LinkedList();
        com.tencent.mm.plugin.appbrand.appcache.z9 z9VarGa = com.tencent.mm.plugin.appbrand.app.h9.ga();
        z9VarGa.getClass();
        Locale locale = Locale.ENGLISH;
        String str2 = String.format(locale, "select * from %s where %s", z9VarGa.p(), String.format(locale, "%s =?", "appId"));
        LinkedList<com.tencent.mm.plugin.appbrand.appcache.w8> linkedList2 = new LinkedList();
        Cursor cursorA = z9VarGa.f71696d.a(str2, new String[]{str + "$__PLUGINCODE__"}, 2);
        if (cursorA != null) {
            try {
                if (cursorA.moveToFirst()) {
                    do {
                        com.tencent.mm.plugin.appbrand.appcache.w8 w8Var = new com.tencent.mm.plugin.appbrand.appcache.w8();
                        w8Var.convertFrom(cursorA);
                        linkedList2.add(w8Var);
                    } while (cursorA.moveToNext());
                }
            } catch (Throwable th6) {
                try {
                    cursorA.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
                throw th6;
            }
        }
        if (cursorA != null) {
            cursorA.close();
        }
        for (com.tencent.mm.plugin.appbrand.appcache.w8 w8Var2 : linkedList2) {
            if (com.tencent.mm.plugin.appbrand.appcache.g0.b(w8Var2.field_debugType)) {
                String strX0 = ((com.tencent.mm.plugin.appbrand.appcache.na) com.tencent.mm.plugin.appbrand.app.h9.Ma(com.tencent.mm.plugin.appbrand.appcache.na.class)).x0(str, w8Var2.field_version);
                if (!TextUtils.isEmpty(strX0)) {
                    linkedList.add(String.format("v%s(%d)", strX0, Integer.valueOf(w8Var2.field_version)));
                }
            }
        }
        return linkedList;
    }
}
