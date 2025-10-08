package com.tencent.mapsdk.internal;

import com.tencent.tmassistantsdk.downloadservice.DownloadSetting;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static ClassLoader f30188a = null;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f30189b = true;

    private static void a(boolean z16, ClassLoader classLoader) {
        f30189b = z16;
        f30188a = classLoader;
    }

    private static Object b(String str, boolean z16, ClassLoader classLoader) throws ClassNotFoundException {
        Class<?> cls;
        if (str.equals("java.lang.Integer")) {
            return 0;
        }
        if (str.equals("java.lang.Boolean")) {
            return Boolean.FALSE;
        }
        if (str.equals("java.lang.Byte")) {
            return (byte) 0;
        }
        if (str.equals("java.lang.Double")) {
            return Double.valueOf(0.0d);
        }
        if (str.equals("java.lang.Float")) {
            return Float.valueOf(0.0f);
        }
        if (str.equals("java.lang.Long")) {
            return 0L;
        }
        if (str.equals("java.lang.Short")) {
            return (short) 0;
        }
        if (str.equals("java.lang.Character")) {
            throw new IllegalArgumentException("can not support java.lang.Character");
        }
        if (str.equals("java.lang.String")) {
            return "";
        }
        if (str.equals("java.util.List")) {
            return new ArrayList();
        }
        if (str.equals("java.util.Map")) {
            return new HashMap();
        }
        if (str.equals("Array")) {
            return "Array";
        }
        if (str.equals("?")) {
            return str;
        }
        try {
            if (classLoader != null) {
                cls = Class.forName(str, z16, classLoader);
            } else {
                ClassLoader classLoader2 = f30188a;
                cls = classLoader2 != null ? Class.forName(str, f30189b, classLoader2) : Class.forName(str);
            }
            return cls.getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e16) {
            throw new b(e16);
        }
    }

    private static String c(String str) {
        return str.equals("int32") ? "java.lang.Integer" : str.equals("bool") ? "java.lang.Boolean" : str.equals("char") ? "java.lang.Byte" : str.equals("double") ? "java.lang.Double" : str.equals("float") ? "java.lang.Float" : str.equals("int64") ? "java.lang.Long" : str.equals("short") ? "java.lang.Short" : str.equals("string") ? "java.lang.String" : str.equals("list") ? "java.util.List" : str.equals("map") ? "java.util.Map" : str;
    }

    private static boolean d(String str) {
        return str.equals("int") || str.equals(DownloadSetting.TYPE_BOOLEAN) || str.equals("byte") || str.equals("double") || str.equals("float") || str.equals("long") || str.equals("short") || str.equals("char") || str.equals(DownloadSetting.TYPE_INTEGER) || str.equals("Boolean") || str.equals("Byte") || str.equals("Double") || str.equals("Float") || str.equals("Long") || str.equals("Short") || str.equals("Char");
    }

    private static String e(String str) {
        return str.equals("int") ? DownloadSetting.TYPE_INTEGER : str.equals(DownloadSetting.TYPE_BOOLEAN) ? "Boolean" : str.equals("byte") ? "Byte" : str.equals("double") ? "Double" : str.equals("float") ? "Float" : str.equals("long") ? "Long" : str.equals("short") ? "Short" : str.equals("char") ? "Character" : str;
    }

    private static void a(ArrayList<String> arrayList, String str) {
        int length = str.length();
        while (str.charAt(length - 1) == '>' && length - 1 != 0) {
        }
        String strSubstring = str.substring(0, length);
        if (strSubstring.equals("int32")) {
            strSubstring = "java.lang.Integer";
        } else if (strSubstring.equals("bool")) {
            strSubstring = "java.lang.Boolean";
        } else if (strSubstring.equals("char")) {
            strSubstring = "java.lang.Byte";
        } else if (strSubstring.equals("double")) {
            strSubstring = "java.lang.Double";
        } else if (strSubstring.equals("float")) {
            strSubstring = "java.lang.Float";
        } else if (strSubstring.equals("int64")) {
            strSubstring = "java.lang.Long";
        } else if (strSubstring.equals("short")) {
            strSubstring = "java.lang.Short";
        } else if (strSubstring.equals("string")) {
            strSubstring = "java.lang.String";
        } else if (strSubstring.equals("list")) {
            strSubstring = "java.util.List";
        } else if (strSubstring.equals("map")) {
            strSubstring = "java.util.Map";
        }
        arrayList.add(0, strSubstring);
    }

    private static ArrayList<String> a(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        int iIndexOf = str.indexOf("<");
        int i16 = 0;
        while (i16 < iIndexOf) {
            a(arrayList, str.substring(i16, iIndexOf));
            i16 = iIndexOf + 1;
            iIndexOf = str.indexOf("<", i16);
            int iIndexOf2 = str.indexOf(",", i16);
            if (iIndexOf == -1) {
                iIndexOf = iIndexOf2;
            }
            if (iIndexOf2 != -1 && iIndexOf2 < iIndexOf) {
                iIndexOf = iIndexOf2;
            }
        }
        a(arrayList, str.substring(i16, str.length()));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00c5 A[PHI: r7
  0x00c5: PHI (r7v2 java.lang.String) = 
  (r7v1 java.lang.String)
  (r7v1 java.lang.String)
  (r7v3 java.lang.String)
  (r7v3 java.lang.String)
  (r7v4 java.lang.String)
  (r7v4 java.lang.String)
 binds: [B:21:0x0055, B:23:0x005b, B:26:0x0067, B:28:0x006d, B:36:0x0089, B:38:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(java.util.ArrayList<java.lang.String> r9) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.a.a(java.util.ArrayList):java.lang.String");
    }

    private static String b(String str) {
        if (str.equals("java.lang.Integer") || str.equals("int")) {
            return "int32";
        }
        if (str.equals("java.lang.Boolean") || str.equals(DownloadSetting.TYPE_BOOLEAN)) {
            return "bool";
        }
        if (str.equals("java.lang.Byte") || str.equals("byte")) {
            return "char";
        }
        String str2 = "double";
        if (!str.equals("java.lang.Double") && !str.equals("double")) {
            str2 = "float";
            if (!str.equals("java.lang.Float") && !str.equals("float")) {
                if (str.equals("java.lang.Long") || str.equals("long")) {
                    return "int64";
                }
                if (str.equals("java.lang.Short") || str.equals("short")) {
                    return "short";
                }
                if (str.equals("java.lang.Character")) {
                    throw new IllegalArgumentException("can not support java.lang.Character");
                }
                return str.equals("java.lang.String") ? "string" : str.equals("java.util.List") ? "list" : str.equals("java.util.Map") ? "map" : str;
            }
        }
        return str2;
    }

    private static String a(String str, String str2) {
        if (str2.equals("int")) {
            return str2 + " " + str + "=0 ;\n";
        }
        if (str2.equals(DownloadSetting.TYPE_BOOLEAN)) {
            return str2 + " " + str + "=false ;\n";
        }
        if (str2.equals("byte")) {
            return str2 + " " + str + " ;\n";
        }
        if (str2.equals("double")) {
            return str2 + " " + str + "=0 ;\n";
        }
        if (str2.equals("float")) {
            return str2 + " " + str + "=0 ;\n";
        }
        if (str2.equals("long")) {
            return str2 + " " + str + "=0 ;\n";
        }
        if (str2.equals("short")) {
            return str2 + " " + str + "=0 ;\n";
        }
        if (str2.equals("char")) {
            return str2 + " " + str + " ;\n";
        }
        return str2 + " " + str + " = null ;\n";
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object a(java.lang.String r8, boolean r9, java.lang.ClassLoader r10) throws java.lang.ClassNotFoundException, java.lang.ArrayIndexOutOfBoundsException, java.lang.IllegalArgumentException, java.lang.NegativeArraySizeException {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = "<"
            int r2 = r8.indexOf(r1)
            r3 = 0
            r4 = r3
        Ld:
            if (r4 >= r2) goto L2c
            java.lang.String r4 = r8.substring(r4, r2)
            a(r0, r4)
            int r4 = r2 + 1
            int r2 = r8.indexOf(r1, r4)
            java.lang.String r5 = ","
            int r5 = r8.indexOf(r5, r4)
            r6 = -1
            if (r2 != r6) goto L26
            r2 = r5
        L26:
            if (r5 == r6) goto Ld
            if (r5 >= r2) goto Ld
            r2 = r5
            goto Ld
        L2c:
            int r1 = r8.length()
            java.lang.String r8 = r8.substring(r4, r1)
            a(r0, r8)
            java.util.Iterator r8 = r0.iterator()
            r0 = 0
            r1 = r0
            r2 = r1
        L3e:
            r4 = r2
        L3f:
            boolean r5 = r8.hasNext()
            if (r5 == 0) goto Lad
            java.lang.Object r1 = r8.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r1 = b(r1, r9, r10)
            boolean r5 = r1 instanceof java.lang.String
            java.lang.Class<java.lang.Byte> r6 = java.lang.Byte.class
            if (r5 == 0) goto L74
            r5 = r1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r7 = "Array"
            boolean r7 = r7.equals(r5)
            if (r7 == 0) goto L67
            if (r2 != 0) goto L3f
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r6, r3)
            goto L3f
        L67:
            java.lang.String r6 = "?"
            boolean r5 = r6.equals(r5)
            if (r5 != 0) goto L3f
            if (r2 != 0) goto L72
            goto Lab
        L72:
            r4 = r2
            goto Lab
        L74:
            boolean r5 = r1 instanceof java.util.List
            r7 = 1
            if (r5 == 0) goto L91
            if (r2 == 0) goto L87
            boolean r5 = r2 instanceof java.lang.Byte
            if (r5 == 0) goto L87
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r6, r7)
            java.lang.reflect.Array.set(r1, r3, r2)
            goto L3f
        L87:
            if (r2 == 0) goto L8f
            r5 = r1
            java.util.List r5 = (java.util.List) r5
            r5.add(r2)
        L8f:
            r2 = r0
            goto L3f
        L91:
            boolean r5 = r1 instanceof java.util.Map
            if (r5 == 0) goto La9
            if (r2 == 0) goto L99
            r5 = r7
            goto L9a
        L99:
            r5 = r3
        L9a:
            if (r4 == 0) goto L9d
            goto L9e
        L9d:
            r7 = r3
        L9e:
            r5 = r5 & r7
            if (r5 == 0) goto La7
            r5 = r1
            java.util.Map r5 = (java.util.Map) r5
            r5.put(r2, r4)
        La7:
            r2 = r0
            goto L3e
        La9:
            if (r2 != 0) goto L72
        Lab:
            r2 = r1
            goto L3f
        Lad:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.a.a(java.lang.String, boolean, java.lang.ClassLoader):java.lang.Object");
    }
}
