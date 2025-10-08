package ql5;

import bm5.h0;
import bm5.k;
import bm5.o;
import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mapsdk.internal.rv;
import com.tencent.wcdb.core.Database;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import pl5.b1;
import pl5.c1;
import pl5.i0;
import pl5.k0;
import pl5.o0;

/* loaded from: classes14.dex */
public abstract class e {

    /* renamed from: a */
    public static final byte[] f338036a;

    /* renamed from: b */
    public static final String[] f338037b = new String[0];

    /* renamed from: c */
    public static final c1 f338038c;

    /* renamed from: d */
    public static final Charset f338039d;

    /* renamed from: e */
    public static final TimeZone f338040e;

    /* renamed from: f */
    public static final Comparator f338041f;

    /* renamed from: g */
    public static final Method f338042g;

    /* renamed from: h */
    public static final Pattern f338043h;

    static {
        byte[] bArr = new byte[0];
        f338036a = bArr;
        k kVar = new k();
        kVar.B(bArr);
        long j16 = 0;
        Method declaredMethod = null;
        f338038c = new b1(null, j16, kVar);
        if ((j16 | j16) < 0 || j16 > j16 || j16 - j16 < j16) {
            throw new ArrayIndexOutOfBoundsException();
        }
        o.j("efbbbf");
        o.j("feff");
        o.j("fffe");
        o.j("0000ffff");
        o.j("ffff0000");
        f338039d = Charset.forName(rv.f32703b);
        Charset.forName(KindaConfigCacheStg.SAVE_CHARSET);
        Charset.forName("UTF-16BE");
        Charset.forName("UTF-16LE");
        Charset.forName("UTF-32BE");
        Charset.forName("UTF-32LE");
        f338040e = TimeZone.getTimeZone("GMT");
        f338041f = new c();
        try {
            declaredMethod = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
        }
        f338042g = declaredMethod;
        f338043h = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    public static AssertionError a(String str, Exception exc) {
        AssertionError assertionError = new AssertionError(str);
        try {
            assertionError.initCause(exc);
        } catch (IllegalStateException unused) {
        }
        return assertionError;
    }

    public static String b(String str) {
        int i16 = -1;
        int i17 = 0;
        if (!str.contains(":")) {
            try {
                String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
                if (lowerCase.isEmpty()) {
                    return null;
                }
                for (int i18 = 0; i18 < lowerCase.length(); i18++) {
                    char cCharAt = lowerCase.charAt(i18);
                    if (cCharAt > 31 && cCharAt < '\u007f' && " #%/:?@[\\]".indexOf(cCharAt) == -1) {
                    }
                    i17 = 1;
                }
                if (i17 != 0) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressF = (str.startsWith("[") && str.endsWith("]")) ? f(str, 1, str.length() - 1) : f(str, 0, str.length());
        if (inetAddressF == null) {
            return null;
        }
        byte[] address = inetAddressF.getAddress();
        if (address.length != 16) {
            throw new AssertionError("Invalid IPv6 address: '" + str + "'");
        }
        int i19 = 0;
        int i26 = 0;
        while (i19 < address.length) {
            int i27 = i19;
            while (i27 < 16 && address[i27] == 0 && address[i27 + 1] == 0) {
                i27 += 2;
            }
            int i28 = i27 - i19;
            if (i28 > i26 && i28 >= 4) {
                i16 = i19;
                i26 = i28;
            }
            i19 = i27 + 2;
        }
        k kVar = new k();
        while (i17 < address.length) {
            if (i17 == i16) {
                kVar.E(58);
                i17 += i26;
                if (i17 == 16) {
                    kVar.E(58);
                }
            } else {
                if (i17 > 0) {
                    kVar.E(58);
                }
                kVar.U(((address[i17] & 255) << 8) | (address[i17 + 1] & 255));
                i17 += 2;
            }
        }
        return kVar.v();
    }

    public static void c(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e16) {
                throw e16;
            } catch (Exception unused) {
            }
        }
    }

    public static void d(Socket socket) throws IOException {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e16) {
                if (!o(e16)) {
                    throw e16;
                }
            } catch (RuntimeException e17) {
                if (!"bio == null".equals(e17.getMessage())) {
                    throw e17;
                }
            } catch (Exception unused) {
            }
        }
    }

    public static int e(char c16) {
        if (c16 >= '0' && c16 <= '9') {
            return c16 - '0';
        }
        char c17 = 'a';
        if (c16 < 'a' || c16 > 'f') {
            c17 = 'A';
            if (c16 < 'A' || c16 > 'F') {
                return -1;
            }
        }
        return (c16 - c17) + 10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x009a, code lost:
    
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x00d9, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:162:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.net.InetAddress f(java.lang.String r16, int r17, int r18) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ql5.e.f(java.lang.String, int, int):java.net.InetAddress");
    }

    public static int g(String str, int i16, int i17, char c16) {
        while (i16 < i17) {
            if (str.charAt(i16) == c16) {
                return i16;
            }
            i16++;
        }
        return i17;
    }

    public static int h(String str, int i16, int i17, String str2) {
        while (i16 < i17) {
            if (str2.indexOf(str.charAt(i16)) != -1) {
                return i16;
            }
            i16++;
        }
        return i17;
    }

    public static boolean i(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static String j(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static String k(k0 k0Var, boolean z16) {
        boolean zContains = k0Var.f328509d.contains(":");
        String str = k0Var.f328509d;
        if (zContains) {
            str = "[" + str + "]";
        }
        int i16 = k0Var.f328510e;
        if (!z16 && i16 == k0.c(k0Var.f328506a)) {
            return str;
        }
        return str + ":" + i16;
    }

    public static List l(List list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static List m(Object... objArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) objArr.clone()));
    }

    public static String[] n(Comparator comparator, String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i16]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i16++;
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean o(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static boolean p(Comparator comparator, String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean q(h0 h0Var, int i16, TimeUnit timeUnit) {
        long jNanoTime = System.nanoTime();
        long jC = h0Var.h().e() ? h0Var.h().c() - jNanoTime : Long.MAX_VALUE;
        h0Var.h().d(Math.min(jC, timeUnit.toNanos(i16)) + jNanoTime);
        try {
            k kVar = new k();
            while (h0Var.f0(kVar, 8192L) != -1) {
                kVar.skip(kVar.f17066e);
            }
            if (jC == Database.DictDefaultMatchValue) {
                h0Var.h().a();
                return true;
            }
            h0Var.h().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Database.DictDefaultMatchValue) {
                h0Var.h().a();
                return false;
            }
            h0Var.h().d(jNanoTime + jC);
            return false;
        } catch (Throwable th6) {
            if (jC == Database.DictDefaultMatchValue) {
                h0Var.h().a();
            } else {
                h0Var.h().d(jNanoTime + jC);
            }
            throw th6;
        }
    }

    public static int r(String str, int i16, int i17) {
        while (i16 < i17) {
            char cCharAt = str.charAt(i16);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i16;
            }
            i16++;
        }
        return i17;
    }

    public static int s(String str, int i16, int i17) {
        for (int i18 = i17 - 1; i18 >= i16; i18--) {
            char cCharAt = str.charAt(i18);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i18 + 1;
            }
        }
        return i16;
    }

    public static i0 t(List list) {
        pl5.h0 h0Var = new pl5.h0();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vl5.c cVar = (vl5.c) it.next();
            a aVar = a.f338032a;
            String strT = cVar.f384434a.t();
            String strT2 = cVar.f384435b.t();
            ((o0) aVar).getClass();
            h0Var.b(strT, strT2);
        }
        return new i0(h0Var);
    }

    public static String u(String str, int i16, int i17) {
        int iR = r(str, i16, i17);
        return str.substring(iR, s(str, iR, i17));
    }
}
