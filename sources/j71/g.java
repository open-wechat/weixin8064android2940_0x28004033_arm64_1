package j71;

import android.net.ConnectivityManager;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ServerSocket;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public abstract class g {

    /* renamed from: a */
    public static final int f278081a = Build.VERSION.SDK_INT;

    /* renamed from: b */
    public static final HashMap f278082b = new HashMap();

    /* renamed from: c */
    public static final HashMap f278083c;

    static {
        new AtomicInteger(1);
        f278083c = new HashMap();
    }

    public static int a() throws Throwable {
        ServerSocket serverSocket;
        Throwable th6;
        ServerSocket serverSocket2 = null;
        try {
            serverSocket = new ServerSocket(0);
        } catch (IOException unused) {
        } catch (Throwable th7) {
            serverSocket = null;
            th6 = th7;
        }
        try {
            try {
                serverSocket.setReuseAddress(true);
                int localPort = serverSocket.getLocalPort();
                try {
                    serverSocket.close();
                } catch (IOException unused2) {
                }
                try {
                    serverSocket.close();
                } catch (IOException unused3) {
                }
                return localPort;
            } catch (Throwable th8) {
                th6 = th8;
                if (serverSocket != null) {
                    try {
                        serverSocket.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th6;
            }
        } catch (IOException unused5) {
            serverSocket2 = serverSocket;
            if (serverSocket2 != null) {
                try {
                    serverSocket2.close();
                } catch (IOException unused6) {
                }
            }
            throw new IllegalStateException("Could not find a free TCP/IP port to start video proxy");
        }
    }

    public static int b(int i16) {
        try {
            return a();
        } catch (IllegalStateException unused) {
            for (int i17 = 0; i17 < i16; i17++) {
                try {
                    return a();
                } catch (IllegalStateException unused2) {
                    p(5, "PlayerUtils", "retry findFreePort i=" + i17, null);
                }
            }
            throw new IllegalStateException("Could not find a free TCP/IP port to start video proxy, maxRetry=" + i16);
        }
    }

    public static String c(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return str;
        }
        if (str2.startsWith("http")) {
            return str2;
        }
        try {
            return new URL(new URL(str), str2).toString();
        } catch (MalformedURLException unused) {
            if (str.endsWith("/")) {
                str = str.substring(0, str.length() - 1);
            }
            int iLastIndexOf = str.lastIndexOf(47);
            if (iLastIndexOf > 0) {
                str = str.substring(0, iLastIndexOf);
            }
            return str + str2;
        }
    }

    public static long d(String str) {
        long jD = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        r6 r6Var = new r6(z7.a(str));
        if (r6Var.x()) {
            return r6Var.z();
        }
        r6[] r6VarArrE = r6Var.E();
        if (r6VarArrE != null) {
            for (r6 r6Var2 : r6VarArrE) {
                if (r6Var2 != null) {
                    jD += d(r6Var2.o());
                }
            }
        }
        return jD;
    }

    public static long e(long j16, long j17) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i16;
        String[] strArrJ = j();
        if (strArrJ != null) {
            p(4, "PlayerUtils", "proxy setting " + n(Arrays.asList(strArrJ).iterator(), "|"), null);
            i16 = -3;
        } else {
            i16 = -2;
        }
        return ((j16 - j17) - (i16 * 100000000)) / 100000;
    }

    public static long f(long j16, long j17) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i16;
        String[] strArrJ = j();
        if (strArrJ != null) {
            p(4, "PlayerUtils", "proxy setting " + n(Arrays.asList(strArrJ).iterator(), "|"), null);
            i16 = -3;
        } else {
            i16 = -2;
        }
        return (i16 * 100000000) + (j16 * 100000) + j17;
    }

    public static String g(Throwable th6) {
        return h(th6, false);
    }

    public static String h(Throwable th6, boolean z16) {
        if (th6 == null) {
            return "";
        }
        Thread threadCurrentThread = Thread.currentThread();
        StringBuilder sb6 = new StringBuilder();
        if (!z16) {
            sb6.append("Exception in thread \"");
            sb6.append(threadCurrentThread.getName());
            sb6.append("\"");
            sb6.append(th6.toString());
        }
        for (StackTraceElement stackTraceElement : th6.getStackTrace()) {
            sb6.append("\tat ");
            sb6.append(stackTraceElement);
            sb6.append("\n");
        }
        Throwable targetException = th6 instanceof InvocationTargetException ? ((InvocationTargetException) th6).getTargetException() : th6.getCause();
        if (targetException != null) {
            sb6.append("caused by: ");
            sb6.append(targetException.toString());
            sb6.append("\n");
            sb6.append(h(targetException, true));
        }
        return sb6.toString();
    }

    public static long i(Map map) {
        if (map == null) {
            return -99999L;
        }
        long jR = r((List) map.get("x-server-error"));
        if (jR != -1 && jR != 0) {
            return jR;
        }
        long jR2 = r((List) map.get("x-proxy-error"));
        if (jR2 != -1) {
            return jR2 - 20000;
        }
        long jR3 = r((List) map.get("error"));
        if (jR3 != -1) {
            return jR3;
        }
        return -99999L;
    }

    public static String[] j() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Method method = ConnectivityManager.class.getMethod("getProxy", new Class[0]);
            e71.a.a().getClass();
            Object objInvoke = method.invoke((ConnectivityManager) a3.f181960a.getSystemService("connectivity"), new Object[0]);
            if (objInvoke == null) {
                return null;
            }
            return k(objInvoke);
        } catch (NoSuchMethodException | Exception unused) {
            return null;
        }
    }

    public static String[] k(Object obj) throws ClassNotFoundException {
        Class<?> cls = Class.forName("android.net.ProxyProperties");
        String[] strArr = {(String) cls.getMethod("getHost", new Class[0]).invoke(obj, new Object[0]), String.valueOf((Integer) cls.getMethod("getPort", new Class[0]).invoke(obj, new Object[0])), (String) cls.getMethod("getExclusionList", new Class[0]).invoke(obj, new Object[0])};
        if (strArr[0] != null) {
            return strArr;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:87:0x004c  */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String l(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j71.g.l(java.lang.String):java.lang.String");
    }

    public static boolean m(String str) {
        HashMap map = f278083c;
        if (map.containsKey(str)) {
            return ((Boolean) map.get(str)).booleanValue();
        }
        boolean z16 = str.contains("m3u8") || str.contains("m3u");
        map.put(str, Boolean.valueOf(z16));
        return z16;
    }

    public static String n(Iterator it, String str) {
        String str2 = "";
        if (it != null) {
            while (it.hasNext()) {
                str2 = str2 + ((String) it.next());
                if (it.hasNext()) {
                    str2 = str2 + str;
                }
            }
        }
        return str2;
    }

    public static void o(int i16, String str, String str2) {
        p(i16, str, str2, null);
    }

    public static void p(int i16, String str, String str2, Throwable th6) {
        int i17 = 0;
        if (th6 != null) {
            str2 = str2 + ":" + h(th6, false);
        }
        if (str2.length() > 1000) {
            ArrayList arrayList = new ArrayList(((str2.length() + 1000) - 1) / 1000);
            while (i17 < str2.length()) {
                int i18 = i17 + 1000;
                arrayList.add(str2.substring(i17, Math.min(str2.length(), i18)));
                i17 = i18;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                o(i16, str, (String) it.next());
            }
            return;
        }
        if (e71.a.a().f219504m == null) {
            return;
        }
        if (i16 == 4) {
            m2.j("WxPlayer/" + str, str2, null);
        } else if (i16 == 5) {
            m2.s("WxPlayer/" + str, str2, null);
        } else {
            if (i16 != 6) {
                return;
            }
            m2.e("WxPlayer/" + str, str2, null);
        }
    }

    public static void q(HttpURLConnection httpURLConnection, long j16) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i16 = f278081a;
        if (i16 == 19 || i16 == 20) {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                if (j16 == -1) {
                    if (inputStream.read() == -1) {
                        return;
                    }
                } else if (j16 <= 2048) {
                    return;
                }
                String name = inputStream.getClass().getName();
                if (name.equals("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream") || name.equals("com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream")) {
                    Method declaredMethod = inputStream.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(inputStream, new Object[0]);
                }
            } catch (IOException | Exception unused) {
            }
        }
    }

    public static long r(List list) {
        if (list == null || list.isEmpty()) {
            return -1L;
        }
        String str = (String) list.get(0);
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            p(6, "PlayerUtils", "getSubErrorCode: long string is ill-format", null);
            return -1L;
        }
    }

    public static int s(String str) throws NumberFormatException {
        int i16;
        String strT = t(str);
        if (TextUtils.isEmpty(strT)) {
            return -1;
        }
        try {
            i16 = Integer.parseInt(strT);
        } catch (Exception e16) {
            p(6, "PlayerUtils", "parseM3u8Number error " + e16, null);
            i16 = -1;
        }
        if (i16 != -1) {
            return i16;
        }
        try {
            return (int) Float.parseFloat(strT);
        } catch (Exception e17) {
            p(6, "PlayerUtils", "parseM3u8Number error " + e17, null);
            return i16;
        }
    }

    public static String t(String str) {
        int iIndexOf;
        if (TextUtils.isEmpty(str) || !str.startsWith("#") || (iIndexOf = str.indexOf(":")) == -1) {
            return "";
        }
        String strSubstring = str.substring(iIndexOf + 1);
        return str.lastIndexOf(",") != -1 ? strSubstring.substring(0, strSubstring.length() - 1) : strSubstring;
    }

    public static String u(String str) {
        String strSubstring;
        URL url;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        HashMap map = f278082b;
        if (!zIsEmpty) {
            String str2 = (String) map.get(str);
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
        }
        f71.h hVar = e71.a.a().f219507p;
        if (URLUtil.isNetworkUrl(str)) {
            String strSubstring2 = (str == null || !str.startsWith("http://mpvideo.qpic.cn")) ? str : str.substring(0, str.indexOf("?"));
            strSubstring = null;
            try {
                url = new URL(strSubstring2);
            } catch (MalformedURLException e16) {
                p(6, "DefaultCacheKeyGenerator", h(e16, false), null);
                url = null;
            }
            if (url != null) {
                strSubstring = z2.a(strSubstring2).substring(0, 20);
            }
        } else {
            strSubstring = str;
        }
        map.put(str, strSubstring);
        return strSubstring;
    }

    public static String v(String str, String str2) {
        if (str2 == null) {
            str2 = "|";
        }
        return str != null ? str.replaceAll("\\r\\n", str2).replaceAll("\\r|\\n", str2) : str;
    }
}
