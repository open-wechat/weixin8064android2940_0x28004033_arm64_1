package dh;

import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes11.dex */
public abstract class u1 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f211452a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    public static r1 f211453b;

    /* renamed from: c, reason: collision with root package name */
    public static AtomicReference f211454c;

    public static boolean a(int i16) {
        return new File("/proc/" + i16 + "/stat").exists();
    }

    public static boolean b(int i16, int i17) {
        AtomicReference atomicReference;
        Method declaredMethod;
        Method method = null;
        try {
            AtomicReference atomicReference2 = f211454c;
            if (atomicReference2 == null) {
                Class cls = Integer.TYPE;
                declaredMethod = Process.class.getDeclaredMethod("isThreadInProcess", cls, cls);
            } else {
                declaredMethod = (Method) atomicReference2.get();
            }
        } catch (Throwable th6) {
            th = th6;
        }
        if (method == null) {
            if (f211454c == null) {
                atomicReference = new AtomicReference(method);
                f211454c = atomicReference;
            }
            return new File("/proc/" + i16 + "/task/" + i17 + "/stat").exists();
        }
        try {
            return ((Boolean) method.invoke(null, Integer.valueOf(i17), Integer.valueOf(i16))).booleanValue();
        } catch (Throwable th7) {
            Method method2 = method;
            th = th7;
            method = method2;
            try {
                vi.j.d("Matrix.battery.ProcStatUtil", th, "reflectMethoErr: " + th.getMessage(), new Object[0]);
                if (f211454c == null) {
                    atomicReference = new AtomicReference(method);
                    f211454c = atomicReference;
                }
                return new File("/proc/" + i16 + "/task/" + i17 + "/stat").exists();
            } finally {
                if (f211454c == null) {
                    f211454c = new AtomicReference(method);
                }
            }
        }
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("-") ? TextUtils.isDigitsOnly(str.substring(1)) : TextUtils.isDigitsOnly(str);
    }

    public static t1 d(int i16) {
        if (!a(i16)) {
            return null;
        }
        return f("/proc/" + i16 + "/stat");
    }

    public static t1 e(int i16, int i17) {
        if (!b(i16, i17)) {
            return null;
        }
        return f("/proc/" + i16 + "/task/" + i17 + "/stat");
    }

    public static t1 f(String str) {
        t1 t1VarG;
        ThreadLocal threadLocal = f211452a;
        try {
            try {
                if (threadLocal.get() == null) {
                    threadLocal.set(new byte[128]);
                }
                t1VarG = q1.a(str, (byte[]) threadLocal.get());
            } catch (s1 e16) {
                r1 r1Var = f211453b;
                if (r1Var != null) {
                    ((nh.g) r1Var).a(3, e16.f211444d);
                }
                try {
                    if (threadLocal.get() == null) {
                        threadLocal.set(new byte[128]);
                    }
                    t1VarG = g(str, (byte[]) threadLocal.get());
                } catch (s1 e17) {
                    r1 r1Var2 = f211453b;
                    if (r1Var2 != null) {
                        ((nh.g) r1Var2).a(1, e17.f211444d);
                    }
                    t1VarG = null;
                }
            }
            if (t1VarG == null || t1VarG.f211446a == null) {
                vi.j.f("Matrix.battery.ProcStatUtil", "#parseJiffies read with buffer fail, fallback with spilts", new Object[0]);
                try {
                    t1VarG = h(m.a(str));
                } catch (s1 e18) {
                    r1 r1Var3 = f211453b;
                    if (r1Var3 != null) {
                        ((nh.g) r1Var3).a(2, e18.f211444d);
                    }
                }
                if (t1VarG != null) {
                    if (t1VarG.f211446a == null) {
                    }
                }
                vi.j.f("Matrix.battery.ProcStatUtil", "#parseJiffies read with splits fail", new Object[0]);
                return null;
            }
            return t1VarG;
        } catch (Throwable th6) {
            vi.j.f("Matrix.battery.ProcStatUtil", "#parseJiffies fail: " + th6.getMessage(), new Object[0]);
            r1 r1Var4 = f211453b;
            if (r1Var4 != null) {
                ((nh.g) r1Var4).a(0, m.a(str) + "\n" + th6.getMessage());
            }
            return null;
        }
    }

    public static t1 g(String str, byte[] bArr) throws s1, IOException {
        int i16;
        int i17;
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                i16 = fileInputStream.read(bArr);
                fileInputStream.close();
            } finally {
            }
        } catch (IOException e16) {
            vi.j.d("Matrix.battery.ProcStatUtil", e16, "read buffer from file fail", new Object[0]);
            i16 = -1;
        }
        if (i16 <= 0) {
            return null;
        }
        t1 t1Var = new t1();
        int length = bArr.length;
        int i18 = 0;
        int i19 = 0;
        while (i18 < length) {
            if (Character.isSpaceChar(bArr[i18])) {
                i19++;
            } else if (i19 == 1) {
                int i26 = 0;
                int i27 = i18;
                while (i27 < length && 41 != bArr[i27]) {
                    i27++;
                    i26++;
                }
                if (40 == bArr[i18]) {
                    i18++;
                    i26--;
                }
                if (41 == bArr[(i18 + i26) - 1]) {
                    i26--;
                }
                if (i26 > 0) {
                    t1Var.f211446a = i(bArr, i18, i26);
                }
                int i28 = i27;
                i19 = 2;
                i18 = i28;
            } else if (i19 != 3) {
                switch (i19) {
                    case 14:
                        int i29 = 0;
                        i17 = i18;
                        while (i17 < length && !Character.isSpaceChar(bArr[i17])) {
                            i17++;
                            i29++;
                        }
                        String strI = i(bArr, i18, i29);
                        if (!c(strI)) {
                            throw new s1(i(bArr, 0, bArr.length) + "\nutime: " + strI);
                        }
                        t1Var.f211448c = vi.m.d(strI, 0L);
                        i18 = i17;
                        break;
                    case 15:
                        int i36 = 0;
                        i17 = i18;
                        while (i17 < length && !Character.isSpaceChar(bArr[i17])) {
                            i17++;
                            i36++;
                        }
                        String strI2 = i(bArr, i18, i36);
                        if (!c(strI2)) {
                            throw new s1(i(bArr, 0, bArr.length) + "\nstime: " + strI2);
                        }
                        t1Var.f211449d = vi.m.d(strI2, 0L);
                        i18 = i17;
                        break;
                    case 16:
                        int i37 = 0;
                        i17 = i18;
                        while (i17 < length && !Character.isSpaceChar(bArr[i17])) {
                            i17++;
                            i37++;
                        }
                        String strI3 = i(bArr, i18, i37);
                        if (!c(strI3)) {
                            throw new s1(i(bArr, 0, bArr.length) + "\ncutime: " + strI3);
                        }
                        t1Var.f211450e = vi.m.d(strI3, 0L);
                        i18 = i17;
                        break;
                    case 17:
                        int i38 = 0;
                        i17 = i18;
                        while (i17 < length && !Character.isSpaceChar(bArr[i17])) {
                            i17++;
                            i38++;
                        }
                        String strI4 = i(bArr, i18, i38);
                        if (!c(strI4)) {
                            throw new s1(i(bArr, 0, bArr.length) + "\ncstime: " + strI4);
                        }
                        t1Var.f211451f = vi.m.d(strI4, 0L);
                        i18 = i17;
                        break;
                }
            } else {
                int i39 = 0;
                int i46 = i18;
                while (i46 < length && !Character.isSpaceChar(bArr[i46])) {
                    i46++;
                    i39++;
                }
                t1Var.f211447b = i(bArr, i18, i39);
                i18 = i46;
            }
            i18++;
        }
        return t1Var;
    }

    public static t1 h(String str) throws s1 {
        t1 t1Var = new t1();
        if (!TextUtils.isEmpty(str)) {
            int iIndexOf = str.indexOf(")");
            if (iIndexOf <= 0) {
                throw new IllegalStateException(str.concat(" has not ')'"));
            }
            String strSubstring = str.substring(0, iIndexOf);
            t1Var.f211446a = strSubstring.substring(strSubstring.indexOf("(") + 1, iIndexOf);
            String[] strArrSplit = str.substring(iIndexOf + 1).split(" ");
            if (!c(strArrSplit[12])) {
                throw new s1(str + "\nutime: " + strArrSplit[12]);
            }
            if (!c(strArrSplit[13])) {
                throw new s1(str + "\nstime: " + strArrSplit[13]);
            }
            if (!c(strArrSplit[14])) {
                throw new s1(str + "\ncutime: " + strArrSplit[14]);
            }
            if (!c(strArrSplit[15])) {
                throw new s1(str + "\ncstime: " + strArrSplit[15]);
            }
            t1Var.f211447b = strArrSplit[1];
            t1Var.f211448c = vi.m.d(strArrSplit[12], 0L);
            t1Var.f211449d = vi.m.d(strArrSplit[13], 0L);
            t1Var.f211450e = vi.m.d(strArrSplit[14], 0L);
            t1Var.f211451f = vi.m.d(strArrSplit[15], 0L);
        }
        return t1Var;
    }

    public static String i(byte[] bArr, int i16, int i17) {
        try {
            CharBuffer charBufferDecode = StandardCharsets.UTF_8.decode(ByteBuffer.wrap(bArr, i16, i17));
            return String.valueOf(charBufferDecode.array(), 0, charBufferDecode.limit());
        } catch (IndexOutOfBoundsException e16) {
            vi.j.f("Matrix.battery.ProcStatUtil", "#safeBytesToString failed: " + e16.getMessage(), new Object[0]);
            return "";
        }
    }
}
