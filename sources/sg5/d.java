package sg5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public class d {

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f356081d = Pattern.compile("(?<=\\[).*?(?=\\])");

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f356082e = Pattern.compile("(?<=\\()-?[0-9]*,-?[0-9]*(?=\\))");

    /* renamed from: f, reason: collision with root package name */
    public static final c f356083f = new c(null);

    /* renamed from: a, reason: collision with root package name */
    public final String f356084a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f356085b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public int f356086c;

    public d(String str) {
        this.f356084a = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [int] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tg5.a a() throws java.lang.Throwable {
        /*
            r6 = this;
            r0 = 0
            java.lang.String r1 = r6.f356084a
            if (r1 == 0) goto Lcd
            java.lang.String r2 = "LyricContent"
            boolean r3 = r1.contains(r2)
            r4 = -1
            if (r3 == 0) goto L13
            int r2 = r1.indexOf(r2)
            goto L14
        L13:
            r2 = r4
        L14:
            if (r2 == r4) goto Lcd
            int r3 = r1.length()
            int r2 = r2 + 12
            int r5 = r2 + 1
            if (r3 <= r5) goto Lcd
            java.lang.String r1 = r1.substring(r2)
            java.lang.String r2 = r1.trim()
            java.lang.String r3 = "="
            boolean r2 = r2.startsWith(r3)
            if (r2 != 0) goto L31
            return r0
        L31:
            int r2 = r1.indexOf(r3)
            int r2 = r2 + 1
            java.lang.String r1 = r1.substring(r2)
            java.lang.String r2 = r1.trim()
            java.lang.String r3 = "\""
            boolean r2 = r2.startsWith(r3)
            if (r2 != 0) goto L48
            return r0
        L48:
            int r2 = r1.indexOf(r3)
            int r2 = r2 + 1
            java.lang.String r1 = r1.substring(r2)
            java.lang.String r2 = "/>"
            boolean r5 = r1.contains(r2)
            if (r5 == 0) goto L5f
            int r2 = r1.lastIndexOf(r2)
            goto L60
        L5f:
            r2 = r4
        L60:
            if (r2 != r4) goto L63
            return r0
        L63:
            r5 = 0
            java.lang.String r1 = r1.substring(r5, r2)
            boolean r2 = r1.contains(r3)
            if (r2 == 0) goto L73
            int r2 = r1.lastIndexOf(r3)
            goto L74
        L73:
            r2 = r4
        L74:
            if (r2 != r4) goto L77
            return r0
        L77:
            java.lang.String r1 = r1.substring(r5, r2)
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Lb1
            java.io.StringReader r3 = new java.io.StringReader     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Lb1
            r3.<init>(r1)     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Lb1
            r2.<init>(r3)     // Catch: java.lang.Throwable -> Lad java.lang.Exception -> Lb1
        L85:
            java.lang.String r1 = r2.readLine()     // Catch: java.lang.Exception -> Lab java.lang.Throwable -> Lc1
            if (r1 == 0) goto L93
            java.lang.String r1 = r1.trim()     // Catch: java.lang.Exception -> Lab java.lang.Throwable -> Lc1
            r6.b(r1)     // Catch: java.lang.Exception -> Lab java.lang.Throwable -> Lc1
            goto L85
        L93:
            java.util.ArrayList r1 = r6.f356085b
            sg5.c r3 = sg5.d.f356083f     // Catch: java.lang.Exception -> Lab java.lang.Throwable -> Lc1
            java.util.Collections.sort(r1, r3)     // Catch: java.lang.Exception -> Lab java.lang.Throwable -> Lc1
            tg5.a r3 = new tg5.a     // Catch: java.lang.Exception -> Lab java.lang.Throwable -> Lc1
            int r4 = r6.f356086c     // Catch: java.lang.Exception -> Lab java.lang.Throwable -> Lc1
            r5 = 2
            r3.<init>(r5, r4, r1)     // Catch: java.lang.Exception -> Lab java.lang.Throwable -> Lc1
            r2.close()     // Catch: java.io.IOException -> La6
            goto Laa
        La6:
            r0 = move-exception
            r0.toString()
        Laa:
            return r3
        Lab:
            r1 = move-exception
            goto Lb3
        Lad:
            r1 = move-exception
            r2 = r0
            r0 = r1
            goto Lc2
        Lb1:
            r1 = move-exception
            r2 = r0
        Lb3:
            r1.toString()     // Catch: java.lang.Throwable -> Lc1
            if (r2 == 0) goto Lcd
            r2.close()     // Catch: java.io.IOException -> Lbc
            goto Lcd
        Lbc:
            r1 = move-exception
            r1.toString()
            goto Lcd
        Lc1:
            r0 = move-exception
        Lc2:
            if (r2 == 0) goto Lcc
            r2.close()     // Catch: java.io.IOException -> Lc8
            goto Lcc
        Lc8:
            r1 = move-exception
            r1.toString()
        Lcc:
            throw r0
        Lcd:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sg5.d.a():tg5.a");
    }

    public final void b(String str) throws NumberFormatException {
        ArrayList arrayList;
        if (str == null || str.equals("")) {
            return;
        }
        Matcher matcher = f356081d.matcher(str);
        ArrayList arrayList2 = new ArrayList();
        int length = -1;
        int i16 = -1;
        while (true) {
            boolean zFind = matcher.find();
            arrayList = this.f356085b;
            if (!zFind) {
                break;
            }
            String strGroup = matcher.group();
            if (strGroup == null) {
                strGroup = "";
            }
            int iIndexOf = str.indexOf("[" + strGroup + "]");
            if (i16 != -1 && iIndexOf - i16 > length + 2) {
                String strSubstring = str.substring(i16 + length + 2, iIndexOf);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    tg5.c cVar = new tg5.c();
                    if (d(str2, cVar) != -1) {
                        c(strSubstring, cVar);
                        arrayList.add(cVar);
                    }
                }
                arrayList2.clear();
            }
            arrayList2.add(strGroup);
            length = strGroup.length();
            i16 = iIndexOf;
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        int length2 = length + 2 + i16;
        try {
            if (length2 > str.length()) {
                length2 = str.length();
            }
            String strTrim = str.substring(length2).trim();
            if (strTrim.length() != 0 || this.f356086c != 0) {
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    String str3 = (String) it5.next();
                    tg5.c cVar2 = new tg5.c();
                    if (d(str3, cVar2) != -1) {
                        c(strTrim, cVar2);
                        arrayList.add(cVar2);
                    }
                }
                return;
            }
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                String[] strArrSplit = ((String) it6.next()).split("\\:");
                int i17 = 0;
                try {
                    if (strArrSplit.length == 2 && "offset".equalsIgnoreCase(strArrSplit[0])) {
                        i17 = Integer.parseInt(strArrSplit[1].trim());
                    }
                } catch (Exception e16) {
                    e16.toString();
                }
                if (i17 != Integer.MAX_VALUE) {
                    this.f356086c = i17;
                    return;
                }
            }
        } catch (Exception e17) {
            e17.toString();
        }
    }

    public void c(String str, tg5.c cVar) throws NumberFormatException {
        String strSubstring = str;
        try {
            cVar.f364359a = "";
            if (strSubstring != null && !strSubstring.equals("")) {
                Matcher matcher = f356082e.matcher(strSubstring);
                ArrayList arrayList = new ArrayList();
                String str2 = "";
                while (matcher.find()) {
                    String strGroup = matcher.group();
                    if (strGroup == null) {
                        strGroup = "";
                    }
                    int iIndexOf = strSubstring.indexOf("(" + strGroup + ")");
                    int length = str2.length();
                    String str3 = str2 + strSubstring.substring(0, iIndexOf);
                    strSubstring = strSubstring.substring(iIndexOf + strGroup.length() + 2, strSubstring.length());
                    if (arrayList.size() > 0) {
                    }
                    int length2 = str3.length();
                    String[] strArrSplit = strGroup.split("\\,");
                    tg5.b bVar = null;
                    if (strArrSplit.length >= 2 && strArrSplit.length == 2) {
                        long j16 = Long.parseLong(strArrSplit[1]);
                        long j17 = Long.parseLong(strArrSplit[0]);
                        long j18 = 0;
                        long j19 = j16 < 0 ? 0L : j16;
                        if (j17 >= 0) {
                            j18 = j17;
                        }
                        bVar = new tg5.b(j18, j19, length, length2);
                    }
                    if (bVar != null) {
                        arrayList.add(bVar);
                    }
                    str2 = str3;
                }
                cVar.f364359a = str2;
                cVar.f364362d = arrayList;
            }
        } catch (Exception unused) {
        }
    }

    public final long d(String str, tg5.c cVar) throws NumberFormatException {
        String[] strArrSplit = str.split("\\,");
        if (strArrSplit.length < 2) {
            String[] strArrSplit2 = str.split("\\:");
            if (this.f356086c == 0 && strArrSplit2[0].equalsIgnoreCase("offset")) {
                this.f356086c = Integer.parseInt(strArrSplit2[1]);
            }
            return -1L;
        }
        if (strArrSplit.length == 2) {
            try {
                long j16 = Long.parseLong(strArrSplit[1]);
                long j17 = Long.parseLong(strArrSplit[0]);
                cVar.f364361c = j16;
                cVar.f364360b = j17;
                return j17;
            } catch (Exception unused) {
            }
        }
        return -1L;
    }
}
