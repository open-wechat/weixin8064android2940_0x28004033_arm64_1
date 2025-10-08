package com.tencent.mm.booter.notification;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes6.dex */
public abstract class e {
    public static String a(String str) {
        try {
            int length = str.length();
            int i16 = 0;
            int i17 = 9;
            StringBuilder sb6 = null;
            byte bCharAt = 0;
            while (i17 != 1) {
                if (i17 == 3) {
                    i17 = i16 >= length ? i17 - 2 : i17 + 2;
                } else if (i17 != 5) {
                    if (i17 != 7) {
                        if (i17 == 9) {
                            sb6 = new StringBuilder();
                        } else if (i17 == 11) {
                            sb6.append((char) bCharAt);
                        } else if (i17 == 13) {
                            bCharAt = (byte) (bCharAt ^ 60);
                            i17 += 4;
                        } else if (i17 == 15) {
                            bCharAt = (byte) (bCharAt ^ (i16 - length));
                        } else {
                            if (i17 != 17) {
                                throw new IllegalStateException();
                            }
                            bCharAt = (byte) (bCharAt & 255);
                        }
                        i17 -= 6;
                    } else {
                        i16++;
                    }
                    i17 -= 4;
                } else {
                    bCharAt = (byte) str.charAt(i16);
                    i17 += 10;
                }
            }
            return sb6.toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    public static Field b(Class cls, String str) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod(a("\u00ab\u00a8\u00ba\u008b\u00ad\u00aa\u00a6\u00aa\u00b6\u00a0\u00a2\u0081\u00a9\u00a4\u00ae\u00a7"), String.class);
            Class superclass = cls;
            do {
                try {
                    Field field = (Field) declaredMethod.invoke(superclass, str);
                    field.setAccessible(true);
                    return field;
                } catch (IllegalAccessException unused) {
                    throw new NoSuchFieldException("E2: " + cls.getName() + "," + str);
                } catch (InvocationTargetException e16) {
                    if (!(e16.getTargetException() instanceof NoSuchFieldException)) {
                        throw new NoSuchFieldException("E3: " + cls.getName() + "," + str);
                    }
                    superclass = superclass.getSuperclass();
                    if (superclass == Object.class) {
                        break;
                    }
                    throw new NoSuchFieldException(a("\u0085\u00ab\u00e5\u00a0\u00ae\u00a5\u00ad\u00a6\u00e3") + str + a("\u00ea\u00a2\u00aa\u00e5\u00a5\u00ab\u00a1\u00b2\u00b1\u00e3") + cls.getName() + a("\u00f6\u00b8\u00a2\u00f1\u00bb\u00a7\u00bf\u00ed\u00bd\u00ba\u00b8\u00ac\u00b8\u00eb\u00a7\u00a9\u00a7\u00b4\u00b3\u00a4\u00b1\u00ed"));
                }
            } while (superclass != null);
            throw new NoSuchFieldException(a("\u0085\u00ab\u00e5\u00a0\u00ae\u00a5\u00ad\u00a6\u00e3") + str + a("\u00ea\u00a2\u00aa\u00e5\u00a5\u00ab\u00a1\u00b2\u00b1\u00e3") + cls.getName() + a("\u00f6\u00b8\u00a2\u00f1\u00bb\u00a7\u00bf\u00ed\u00bd\u00ba\u00b8\u00ac\u00b8\u00eb\u00a7\u00a9\u00a7\u00b4\u00b3\u00a4\u00b1\u00ed"));
        } catch (NoSuchMethodException unused2) {
            throw new NoSuchFieldException("E1: " + cls.getName() + "," + str);
        }
    }
}
