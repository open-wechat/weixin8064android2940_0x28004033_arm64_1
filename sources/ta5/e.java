package ta5;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public class e {

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f362872b = Pattern.compile("-?(?:0|[1-9]\\d*)(?:\\.\\d+)?(?:[eE][+-]?\\d+)?");

    /* renamed from: c, reason: collision with root package name */
    public static final Object f362873c = new d(null);

    /* renamed from: a, reason: collision with root package name */
    public final Map f362874a;

    public e() {
        this.f362874a = new HashMap();
    }

    public static Annotation b(Method method, Class cls) {
        if (method != null && cls != null) {
            if (method.isAnnotationPresent(cls)) {
                return method.getAnnotation(cls);
            }
            Class<?> declaringClass = method.getDeclaringClass();
            if (declaringClass.getSuperclass() == null) {
                return null;
            }
            for (Class<?> cls2 : declaringClass.getInterfaces()) {
                try {
                    return b(cls2.getMethod(method.getName(), method.getParameterTypes()), cls);
                } catch (NoSuchMethodException | SecurityException unused) {
                }
            }
            try {
                return b(declaringClass.getSuperclass().getMethod(method.getName(), method.getParameterTypes()), cls);
            } catch (NoSuchMethodException | SecurityException unused2) {
            }
        }
        return null;
    }

    public static int c(Method method, Class cls) {
        int iC;
        if (method != null && cls != null) {
            if (method.isAnnotationPresent(cls)) {
                return 1;
            }
            Class<?> declaringClass = method.getDeclaringClass();
            if (declaringClass.getSuperclass() == null) {
                return -1;
            }
            for (Class<?> cls2 : declaringClass.getInterfaces()) {
                try {
                    iC = c(cls2.getMethod(method.getName(), method.getParameterTypes()), cls);
                } catch (NoSuchMethodException | SecurityException unused) {
                }
                if (iC > 0) {
                    return iC + 1;
                }
            }
            try {
                int iC2 = c(declaringClass.getSuperclass().getMethod(method.getName(), method.getParameterTypes()), cls);
                if (iC2 > 0) {
                    return iC2 + 1;
                }
            } catch (NoSuchMethodException | SecurityException unused2) {
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.Writer f(java.lang.String r8, java.io.Writer r9) throws java.io.IOException {
        /*
            if (r8 == 0) goto L99
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto La
            goto L99
        La:
            int r0 = r8.length()
            r1 = 34
            r9.write(r1)
            r2 = 0
            r3 = r2
            r4 = r3
        L16:
            if (r3 >= r0) goto L95
            char r5 = r8.charAt(r3)
            r6 = 12
            if (r5 == r6) goto L8c
            r6 = 13
            if (r5 == r6) goto L86
            r6 = 92
            if (r5 == r1) goto L7f
            r7 = 47
            if (r5 == r7) goto L74
            if (r5 == r6) goto L7f
            switch(r5) {
                case 8: goto L6e;
                case 9: goto L68;
                case 10: goto L62;
                default: goto L31;
            }
        L31:
            r4 = 32
            if (r5 < r4) goto L4a
            r4 = 128(0x80, float:1.8E-43)
            if (r5 < r4) goto L3d
            r4 = 160(0xa0, float:2.24E-43)
            if (r5 < r4) goto L4a
        L3d:
            r4 = 8192(0x2000, float:1.148E-41)
            if (r5 < r4) goto L46
            r4 = 8448(0x2100, float:1.1838E-41)
            if (r5 >= r4) goto L46
            goto L4a
        L46:
            r9.write(r5)
            goto L91
        L4a:
            java.lang.String r4 = "\\u"
            r9.write(r4)
            java.lang.String r4 = java.lang.Integer.toHexString(r5)
            int r6 = r4.length()
            int r6 = 4 - r6
            java.lang.String r7 = "0000"
            r9.write(r7, r2, r6)
            r9.write(r4)
            goto L91
        L62:
            java.lang.String r4 = "\\n"
            r9.write(r4)
            goto L91
        L68:
            java.lang.String r4 = "\\t"
            r9.write(r4)
            goto L91
        L6e:
            java.lang.String r4 = "\\b"
            r9.write(r4)
            goto L91
        L74:
            r7 = 60
            if (r4 != r7) goto L7b
            r9.write(r6)
        L7b:
            r9.write(r5)
            goto L91
        L7f:
            r9.write(r6)
            r9.write(r5)
            goto L91
        L86:
            java.lang.String r4 = "\\r"
            r9.write(r4)
            goto L91
        L8c:
            java.lang.String r4 = "\\f"
            r9.write(r4)
        L91:
            int r3 = r3 + 1
            r4 = r5
            goto L16
        L95:
            r9.write(r1)
            return r9
        L99:
            java.lang.String r8 = "\"\""
            r9.write(r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ta5.e.f(java.lang.String, java.io.Writer):java.io.Writer");
    }

    public static String g(String str) {
        String string;
        StringWriter stringWriter = new StringWriter();
        synchronized (stringWriter.getBuffer()) {
            try {
                try {
                    string = f(str, stringWriter).toString();
                } catch (IOException unused) {
                    return "";
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
        return string;
    }

    public static Number h(String str) throws NumberFormatException {
        char cCharAt = str.charAt(0);
        if ((cCharAt < '0' || cCharAt > '9') && cCharAt != '-') {
            throw new NumberFormatException("val [" + str + "] is not a valid number.");
        }
        if (str.indexOf(46) > -1 || str.indexOf(101) > -1 || str.indexOf(69) > -1 || "-0".equals(str)) {
            try {
                try {
                    BigDecimal bigDecimal = new BigDecimal(str);
                    return (cCharAt == '-' && BigDecimal.ZERO.compareTo(bigDecimal) == 0) ? Double.valueOf(-0.0d) : bigDecimal;
                } catch (NumberFormatException unused) {
                    Double dValueOf = Double.valueOf(str);
                    if (!dValueOf.isNaN() && !dValueOf.isInfinite()) {
                        return dValueOf;
                    }
                    throw new NumberFormatException("val [" + str + "] is not a valid number.");
                }
            } catch (NumberFormatException unused2) {
                throw new NumberFormatException("val [" + str + "] is not a valid number.");
            }
        }
        if (cCharAt == '0' && str.length() > 1) {
            char cCharAt2 = str.charAt(1);
            if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                throw new NumberFormatException("val [" + str + "] is not a valid number.");
            }
        } else if (cCharAt == '-' && str.length() > 2) {
            char cCharAt3 = str.charAt(1);
            char cCharAt4 = str.charAt(2);
            if (cCharAt3 == '0' && cCharAt4 >= '0' && cCharAt4 <= '9') {
                throw new NumberFormatException("val [" + str + "] is not a valid number.");
            }
        }
        BigInteger bigInteger = new BigInteger(str);
        return bigInteger.bitLength() <= 31 ? Integer.valueOf(bigInteger.intValue()) : bigInteger.bitLength() <= 63 ? Long.valueOf(bigInteger.longValue()) : bigInteger;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void i(java.lang.Object r3) {
        /*
            boolean r0 = r3 instanceof java.lang.Number
            if (r0 == 0) goto L3a
            java.lang.Number r3 = (java.lang.Number) r3
            boolean r0 = r3 instanceof java.lang.Double
            r1 = 0
            if (r0 == 0) goto L1b
            r0 = r3
            java.lang.Double r0 = (java.lang.Double) r0
            boolean r2 = r0.isInfinite()
            if (r2 != 0) goto L2f
            boolean r0 = r0.isNaN()
            if (r0 == 0) goto L1b
            goto L2f
        L1b:
            boolean r0 = r3 instanceof java.lang.Float
            if (r0 == 0) goto L2e
            java.lang.Float r3 = (java.lang.Float) r3
            boolean r0 = r3.isInfinite()
            if (r0 != 0) goto L2f
            boolean r3 = r3.isNaN()
            if (r3 == 0) goto L2e
            goto L2f
        L2e:
            r1 = 1
        L2f:
            if (r1 == 0) goto L32
            goto L3a
        L32:
            ta5.b r3 = new ta5.b
            java.lang.String r0 = "JSON does not allow non-finite numbers."
            r3.<init>(r0)
            throw r3
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ta5.e.i(java.lang.Object):void");
    }

    public static Object j(Object obj) {
        try {
            Object obj2 = f362873c;
            if (obj2.equals(obj)) {
                return obj2;
            }
            if (!(obj instanceof e) && !(obj instanceof a) && !obj2.equals(obj) && !(obj instanceof Byte) && !(obj instanceof Character) && !(obj instanceof Short) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Boolean) && !(obj instanceof Float) && !(obj instanceof Double) && !(obj instanceof String) && !(obj instanceof BigInteger) && !(obj instanceof BigDecimal) && !(obj instanceof Enum)) {
                if (obj instanceof Collection) {
                    return new a((Collection) obj);
                }
                if (obj.getClass().isArray()) {
                    return new a(obj);
                }
                if (obj instanceof Map) {
                    return new e((Map) obj);
                }
                Package r06 = obj.getClass().getPackage();
                String name = r06 != null ? r06.getName() : "";
                if (!name.startsWith("java.") && !name.startsWith("javax.") && obj.getClass().getClassLoader() != null) {
                    return new e(obj);
                }
                return obj.toString();
            }
            return obj;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Writer l(Writer writer, Object obj, int i16, int i17) {
        if (obj == null || obj.equals(null)) {
            writer.write("null");
        } else if (obj instanceof Number) {
            Number number = (Number) obj;
            i(number);
            String string = number.toString();
            if (string.indexOf(46) > 0 && string.indexOf(101) < 0 && string.indexOf(69) < 0) {
                while (string.endsWith("0")) {
                    string = string.substring(0, string.length() - 1);
                }
                if (string.endsWith(".")) {
                    string = string.substring(0, string.length() - 1);
                }
            }
            if (f362872b.matcher(string).matches()) {
                writer.write(string);
            } else {
                f(string, writer);
            }
        } else if (obj instanceof Boolean) {
            writer.write(obj.toString());
        } else if (obj instanceof Enum) {
            writer.write(g(((Enum) obj).name()));
        } else if (obj instanceof e) {
            ((e) obj).k(writer, i16, i17);
        } else if (obj instanceof a) {
            ((a) obj).h(writer, i16, i17);
        } else if (obj instanceof Map) {
            new e((Map) obj).k(writer, i16, i17);
        } else if (obj instanceof Collection) {
            new a((Collection) obj).h(writer, i16, i17);
        } else if (obj.getClass().isArray()) {
            new a(obj).h(writer, i16, i17);
        } else {
            f(obj.toString(), writer);
        }
        return writer;
    }

    public e a(String str, Object obj) {
        i(obj);
        Object objD = d(str);
        if (objD == null) {
            if (obj instanceof a) {
                a aVar = new a();
                aVar.g(obj);
                obj = aVar;
            }
            e(str, obj);
        } else if (objD instanceof a) {
            ((a) objD).g(obj);
        } else {
            a aVar2 = new a();
            aVar2.g(objD);
            aVar2.g(obj);
            e(str, aVar2);
        }
        return this;
    }

    public Object d(String str) {
        if (str == null) {
            return null;
        }
        return this.f362874a.get(str);
    }

    public e e(String str, Object obj) {
        if (str == null) {
            throw new NullPointerException("Null key.");
        }
        Map map = this.f362874a;
        if (obj != null) {
            i(obj);
            ((HashMap) map).put(str, obj);
        } else {
            ((HashMap) map).remove(str);
        }
        return this;
    }

    public Writer k(Writer writer, int i16, int i17) throws IOException {
        Map map = this.f362874a;
        try {
            int size = ((HashMap) map).size();
            writer.write(123);
            if (size == 1) {
                Map.Entry entry = (Map.Entry) ((HashMap) map).entrySet().iterator().next();
                String str = (String) entry.getKey();
                writer.write(g(str));
                writer.write(58);
                if (i16 > 0) {
                    writer.write(32);
                }
                try {
                    l(writer, entry.getValue(), i16, i17);
                } catch (Exception e16) {
                    throw new b("Unable to write JSONObject value for key: " + str, e16);
                }
            } else if (size != 0) {
                int i18 = i17 + i16;
                boolean z16 = false;
                for (Map.Entry entry2 : ((HashMap) map).entrySet()) {
                    if (z16) {
                        writer.write(44);
                    }
                    if (i16 > 0) {
                        writer.write(10);
                    }
                    for (int i19 = 0; i19 < i18; i19++) {
                        writer.write(32);
                    }
                    String str2 = (String) entry2.getKey();
                    writer.write(g(str2));
                    writer.write(58);
                    if (i16 > 0) {
                        writer.write(32);
                    }
                    try {
                        l(writer, entry2.getValue(), i16, i18);
                        z16 = true;
                    } catch (Exception e17) {
                        throw new b("Unable to write JSONObject value for key: " + str2, e17);
                    }
                }
                if (i16 > 0) {
                    writer.write(10);
                }
                for (int i26 = 0; i26 < i17; i26++) {
                    writer.write(32);
                }
            }
            writer.write(125);
            return writer;
        } catch (IOException e18) {
            throw new b(e18);
        }
    }

    public String toString() {
        String string;
        try {
            StringWriter stringWriter = new StringWriter();
            synchronized (stringWriter.getBuffer()) {
                k(stringWriter, 0, 0);
                string = stringWriter.toString();
            }
            return string;
        } catch (Exception unused) {
            return null;
        }
    }

    public e(h hVar) throws IOException {
        this();
        if (hVar.d() != '{') {
            throw hVar.f("A JSONObject text must begin with '{'");
        }
        while (true) {
            char cD = hVar.d();
            if (cD == 0) {
                throw hVar.f("A JSONObject text must end with '}'");
            }
            if (cD == '}') {
                return;
            }
            hVar.a();
            String string = hVar.e().toString();
            if (hVar.d() == ':') {
                if (string != null) {
                    if (d(string) == null) {
                        Object objE = hVar.e();
                        if (objE != null) {
                            e(string, objE);
                        }
                    } else {
                        throw hVar.f("Duplicate key \"" + string + "\"");
                    }
                }
                char cD2 = hVar.d();
                if (cD2 != ',' && cD2 != ';') {
                    if (cD2 != '}') {
                        throw hVar.f("Expected a ',' or '}'");
                    }
                    return;
                } else if (hVar.d() == '}') {
                    return;
                } else {
                    hVar.a();
                }
            } else {
                throw hVar.f("Expected a ':' after a key");
            }
        }
    }

    public e(Map map) {
        if (map == null) {
            this.f362874a = new HashMap();
            return;
        }
        this.f362874a = new HashMap(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Object value = entry.getValue();
                if (value != null) {
                    this.f362874a.put(String.valueOf(entry.getKey()), j(value));
                }
            } else {
                throw new NullPointerException("Null key.");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public e(java.lang.Object r11) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ta5.e.<init>(java.lang.Object):void");
    }
}
