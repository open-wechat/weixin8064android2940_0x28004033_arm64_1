package com.tencent.mm.vfs;

import android.os.Parcel;
import com.tencent.stubs.logger.Log;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public abstract class e8 {

    /* renamed from: a */
    public static final Pattern f199603a;

    /* renamed from: b */
    public static final Pattern f199604b;

    static {
        Pattern.compile("\\$\\{([A-Za-z0-9_]+)\\}");
        f199603a = Pattern.compile("([0-9.]+)\\s*([A-Za-z]*)");
        f199604b = Pattern.compile("\\s*,\\s*");
    }

    public static void a(Parcel parcel, Class cls, int i16) {
        int iHashCode = i16 ^ cls.getName().hashCode();
        int i17 = parcel.readInt();
        if (i17 != iHashCode) {
            throw new d8(cls, i17, iHashCode);
        }
    }

    public static Iterable b(q2 q2Var, b8 b8Var) {
        return !(q2Var instanceof p2) ? Collections.emptyList() : new j65.b(((p2) q2Var).A(), new a8(b8Var));
    }

    public static void c(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e16) {
            Log.w("VFS.Utils", "Failed to close object: " + e16.toString());
        }
    }

    public static String d(Map map, String str) {
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof String[]) {
            return ((String[]) obj)[0];
        }
        return null;
    }

    public static boolean e(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static String f(long j16) {
        return j16 >= 1073741824 ? String.format("%.1f GB", Double.valueOf((j16 * 1.0d) / 1.073741824E9d)) : j16 >= 1048576 ? String.format("%.1f MB", Double.valueOf((j16 * 1.0d) / 1048576.0d)) : j16 >= 1024 ? String.format("%.0f KB", Double.valueOf((j16 * 1.0d) / 1024.0d)) : String.format("%d Bytes", Long.valueOf(j16));
    }

    public static String g(long j16) {
        return j16 >= 86400000 ? String.format("%.1f days", Double.valueOf((j16 * 1.0d) / 8.64E7d)) : j16 >= 3600000 ? String.format("%.1f hr", Double.valueOf((j16 * 1.0d) / 3600000.0d)) : j16 >= 60000 ? String.format("%.1f min", Double.valueOf((j16 * 1.0d) / 60000.0d)) : j16 >= 1000 ? String.format("%.1f s", Double.valueOf((j16 * 1.0d) / 1000.0d)) : String.format("%d ms", Long.valueOf(j16));
    }

    public static String h(String str) {
        int iLastIndexOf = str.lastIndexOf(47);
        if (iLastIndexOf <= 0) {
            return null;
        }
        return str.substring(0, iLastIndexOf);
    }

    public static long i(String str) {
        if (str == null || str.isEmpty()) {
            return 0L;
        }
        return new File(a3.f199467a.f199509q, str.concat(".timestamp")).lastModified();
    }

    public static List j(Iterable iterable) {
        if (iterable == null) {
            return null;
        }
        if (iterable instanceof List) {
            return (List) iterable;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    public static String k(String str, boolean z16, boolean z17) {
        if (str.isEmpty()) {
            return str;
        }
        ?? StartsWith = str.startsWith("/");
        if (str.endsWith("/") && str.length() > 1) {
            str = str.substring(0, str.length() - 1);
        }
        ArrayList arrayList = new ArrayList();
        int i16 = StartsWith == true ? 1 : 0;
        boolean z18 = true;
        while (true) {
            int iIndexOf = str.indexOf(47, i16);
            if (iIndexOf < 0) {
                break;
            }
            String strSubstring = str.substring(i16, iIndexOf);
            if (!z16 || !"..".equals(strSubstring)) {
                if ((!z16 || !".".equals(strSubstring)) && !strSubstring.isEmpty()) {
                    arrayList.add(strSubstring);
                }
                i16 = iIndexOf + 1;
                z18 = z18;
            } else if (!arrayList.isEmpty()) {
                arrayList.remove(arrayList.size() - 1);
            }
            z18 = false;
            i16 = iIndexOf + 1;
            z18 = z18;
        }
        if (z18) {
            return z17 ? str.substring(StartsWith == true ? 1 : 0) : str;
        }
        if (i16 < str.length()) {
            arrayList.add(str.substring(i16));
        }
        StringBuilder sb6 = new StringBuilder();
        if (!z17 && StartsWith > 0) {
            sb6.append('/');
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            sb6.append(it.next());
            while (it.hasNext()) {
                sb6.append('/');
                sb6.append(it.next());
            }
        }
        return sb6.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long l(java.lang.String r6, long r7) throws java.lang.NumberFormatException {
        /*
            if (r6 != 0) goto L3
            return r7
        L3:
            java.util.regex.Pattern r0 = com.tencent.mm.vfs.e8.f199603a
            java.util.regex.Matcher r6 = r0.matcher(r6)
            boolean r0 = r6.find()
            if (r0 != 0) goto L10
            return r7
        L10:
            r0 = 1
            java.lang.String r1 = r6.group(r0)     // Catch: java.lang.Throwable -> Laa
            double r1 = java.lang.Double.parseDouble(r1)     // Catch: java.lang.Throwable -> Laa
            r3 = 2
            java.lang.String r6 = r6.group(r3)     // Catch: java.lang.Throwable -> Laa
            java.lang.String r6 = r6.toLowerCase()     // Catch: java.lang.Throwable -> Laa
            int r4 = r6.hashCode()     // Catch: java.lang.Throwable -> Laa
            if (r4 == 0) goto L8a
            r5 = 98
            if (r4 == r5) goto L81
            r0 = 103(0x67, float:1.44E-43)
            if (r4 == r0) goto L77
            r0 = 107(0x6b, float:1.5E-43)
            if (r4 == r0) goto L6d
            r0 = 109(0x6d, float:1.53E-43)
            if (r4 == r0) goto L63
            r0 = 3291(0xcdb, float:4.612E-42)
            if (r4 == r0) goto L59
            r0 = 3415(0xd57, float:4.785E-42)
            if (r4 == r0) goto L4f
            r0 = 3477(0xd95, float:4.872E-42)
            if (r4 == r0) goto L45
            goto L94
        L45:
            java.lang.String r0 = "mb"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Throwable -> Laa
            if (r6 == 0) goto L94
            r0 = 5
            goto L95
        L4f:
            java.lang.String r0 = "kb"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Throwable -> Laa
            if (r6 == 0) goto L94
            r0 = 3
            goto L95
        L59:
            java.lang.String r0 = "gb"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Throwable -> Laa
            if (r6 == 0) goto L94
            r0 = 7
            goto L95
        L63:
            java.lang.String r0 = "m"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Throwable -> Laa
            if (r6 == 0) goto L94
            r0 = 4
            goto L95
        L6d:
            java.lang.String r0 = "k"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Throwable -> Laa
            if (r6 == 0) goto L94
            r0 = r3
            goto L95
        L77:
            java.lang.String r0 = "g"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Throwable -> Laa
            if (r6 == 0) goto L94
            r0 = 6
            goto L95
        L81:
            java.lang.String r3 = "b"
            boolean r6 = r6.equals(r3)     // Catch: java.lang.Throwable -> Laa
            if (r6 == 0) goto L94
            goto L95
        L8a:
            java.lang.String r0 = ""
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Throwable -> Laa
            if (r6 == 0) goto L94
            r0 = 0
            goto L95
        L94:
            r0 = -1
        L95:
            switch(r0) {
                case 0: goto La4;
                case 1: goto La4;
                case 2: goto La1;
                case 3: goto La1;
                case 4: goto L9d;
                case 5: goto L9d;
                case 6: goto L99;
                case 7: goto L99;
                default: goto L98;
            }
        L98:
            return r7
        L99:
            r6 = 1073741824(0x40000000, double:5.304989477E-315)
            goto La6
        L9d:
            r6 = 1048576(0x100000, double:5.180654E-318)
            goto La6
        La1:
            r6 = 1024(0x400, double:5.06E-321)
            goto La6
        La4:
            r6 = 1
        La6:
            double r6 = (double) r6
            double r1 = r1 * r6
            long r6 = (long) r1
            return r6
        Laa:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.e8.l(java.lang.String, long):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long m(java.lang.String r6, long r7) throws java.lang.NumberFormatException {
        /*
            if (r6 != 0) goto L3
            return r7
        L3:
            java.util.regex.Pattern r0 = com.tencent.mm.vfs.e8.f199603a
            java.util.regex.Matcher r6 = r0.matcher(r6)
            boolean r0 = r6.find()
            if (r0 != 0) goto L10
            return r7
        L10:
            r0 = 1
            java.lang.String r1 = r6.group(r0)     // Catch: java.lang.Throwable -> Ld0
            double r1 = java.lang.Double.parseDouble(r1)     // Catch: java.lang.Throwable -> Ld0
            r3 = 2
            java.lang.String r6 = r6.group(r3)     // Catch: java.lang.Throwable -> Ld0
            java.lang.String r6 = r6.toLowerCase()     // Catch: java.lang.Throwable -> Ld0
            int r4 = r6.hashCode()     // Catch: java.lang.Throwable -> Ld0
            if (r4 == 0) goto Lac
            r5 = 100
            if (r4 == r5) goto La1
            r5 = 104(0x68, float:1.46E-43)
            if (r4 == r5) goto L97
            r5 = 109(0x6d, float:1.53E-43)
            if (r4 == r5) goto L8d
            r5 = 115(0x73, float:1.61E-43)
            if (r4 == r5) goto L83
            r3 = 3338(0xd0a, float:4.678E-42)
            if (r4 == r3) goto L79
            r3 = 3494(0xda6, float:4.896E-42)
            if (r4 == r3) goto L70
            r0 = 99228(0x1839c, float:1.39048E-40)
            if (r4 == r0) goto L65
            r0 = 108114(0x1a652, float:1.515E-40)
            if (r4 == r0) goto L5b
            r0 = 113745(0x1bc51, float:1.5939E-40)
            if (r4 == r0) goto L51
            goto Lb6
        L51:
            java.lang.String r0 = "sec"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Throwable -> Ld0
            if (r6 == 0) goto Lb6
            r0 = 3
            goto Lb7
        L5b:
            java.lang.String r0 = "min"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Throwable -> Ld0
            if (r6 == 0) goto Lb6
            r0 = 5
            goto Lb7
        L65:
            java.lang.String r0 = "day"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Throwable -> Ld0
            if (r6 == 0) goto Lb6
            r0 = 9
            goto Lb7
        L70:
            java.lang.String r3 = "ms"
            boolean r6 = r6.equals(r3)     // Catch: java.lang.Throwable -> Ld0
            if (r6 == 0) goto Lb6
            goto Lb7
        L79:
            java.lang.String r0 = "hr"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Throwable -> Ld0
            if (r6 == 0) goto Lb6
            r0 = 7
            goto Lb7
        L83:
            java.lang.String r0 = "s"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Throwable -> Ld0
            if (r6 == 0) goto Lb6
            r0 = r3
            goto Lb7
        L8d:
            java.lang.String r0 = "m"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Throwable -> Ld0
            if (r6 == 0) goto Lb6
            r0 = 4
            goto Lb7
        L97:
            java.lang.String r0 = "h"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Throwable -> Ld0
            if (r6 == 0) goto Lb6
            r0 = 6
            goto Lb7
        La1:
            java.lang.String r0 = "d"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Throwable -> Ld0
            if (r6 == 0) goto Lb6
            r0 = 8
            goto Lb7
        Lac:
            java.lang.String r0 = ""
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Throwable -> Ld0
            if (r6 == 0) goto Lb6
            r0 = 0
            goto Lb7
        Lb6:
            r0 = -1
        Lb7:
            switch(r0) {
                case 0: goto Lca;
                case 1: goto Lca;
                case 2: goto Lc7;
                case 3: goto Lc7;
                case 4: goto Lc3;
                case 5: goto Lc3;
                case 6: goto Lbf;
                case 7: goto Lbf;
                case 8: goto Lbb;
                case 9: goto Lbb;
                default: goto Lba;
            }
        Lba:
            return r7
        Lbb:
            r6 = 86400000(0x5265c00, double:4.2687272E-316)
            goto Lcc
        Lbf:
            r6 = 3600000(0x36ee80, double:1.7786363E-317)
            goto Lcc
        Lc3:
            r6 = 60000(0xea60, double:2.9644E-319)
            goto Lcc
        Lc7:
            r6 = 1000(0x3e8, double:4.94E-321)
            goto Lcc
        Lca:
            r6 = 1
        Lcc:
            double r6 = (double) r6
            double r1 = r1 * r6
            long r6 = (long) r1
            return r6
        Ld0:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.e8.m(java.lang.String, long):long");
    }

    public static Iterable n(q2 q2Var, String str) {
        return o(q2Var, str, false, null);
    }

    public static Iterable o(q2 q2Var, String str, boolean z16, b8 b8Var) {
        Iterable list = q2Var.list(str);
        if (list == null) {
            return null;
        }
        return new j65.b(list, new c8(q2Var, z16, b8Var));
    }

    public static q2 p(q2 q2Var, String str, int i16) {
        while (q2Var instanceof m0) {
            q2Var = ((m0) q2Var).I(str, i16);
        }
        return q2Var;
    }

    public static String q(z7 z7Var, boolean z16) {
        z2 z2VarO = a3.f199467a.o(z7Var, null);
        if (!z2VarO.a()) {
            return null;
        }
        q2 q2Var = z2VarO.f199952a;
        if ((q2Var.p() & 2) != 0) {
            return q2Var.z(z2VarO.f199953b, z16);
        }
        return null;
    }

    public static long r(String str) {
        return System.currentTimeMillis() - i(str);
    }

    public static void s(String str) throws IOException {
        if (str == null || str.isEmpty()) {
            return;
        }
        File file = new File(a3.f199467a.f199509q, str.concat(".timestamp"));
        try {
            file.createNewFile();
            file.setLastModified(System.currentTimeMillis());
        } catch (IOException e16) {
            Log.w("VFS.Utils", e16, "Unable to update timestamp: ".concat(str));
        }
    }

    public static void t(Parcel parcel, Class cls, int i16) {
        parcel.writeInt(cls.getName().hashCode() ^ i16);
    }
}
