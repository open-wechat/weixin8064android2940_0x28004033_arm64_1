package ba4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import rd5.t0;

/* loaded from: classes11.dex */
public abstract class o {
    public static void a(Process process, BufferedReader bufferedReader) {
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (Throwable th6) {
                m2.n("MicroMsg.MMTraceRoute", th6, "close reader failed", new Object[0]);
            }
        }
        if (process != null) {
            try {
                process.destroy();
            } catch (Throwable th7) {
                m2.n("MicroMsg.MMTraceRoute", th7, "destroy process failed", new Object[0]);
            }
        }
    }

    public static String b(String str, boolean z16) {
        int i16;
        int iIndexOf;
        int i17;
        int iIndexOf2;
        m2.j("MicroMsg.MMTraceRoute", "output string: " + str, null);
        if (str == null || str.length() == 0) {
            return null;
        }
        if (z16) {
            int iIndexOf3 = str.indexOf("time=");
            if (iIndexOf3 >= 0 && (iIndexOf2 = str.indexOf(" ", (i17 = iIndexOf3 + 5))) >= 0) {
                return str.substring(i17, iIndexOf2);
            }
            return null;
        }
        int iIndexOf4 = str.indexOf("time ");
        if (iIndexOf4 < 0 || (iIndexOf = str.indexOf("ms", (i16 = iIndexOf4 + 5))) < 0) {
            return null;
        }
        String strSubstring = str.substring(i16, iIndexOf);
        return strSubstring.equalsIgnoreCase("0") ? "<1" : strSubstring;
    }

    public static int c(String str) {
        int i16;
        int iIndexOf;
        int iIndexOf2 = str.indexOf("ttl=");
        if (iIndexOf2 >= 0 && (iIndexOf = str.indexOf(" ", (i16 = iIndexOf2 + 4))) >= 0) {
            return x8.O(str.substring(i16, iIndexOf), 0);
        }
        return -1;
    }

    public static List d(String[] strArr) throws ExecutionException, InterruptedException, TimeoutException {
        String str = " ";
        for (String str2 : strArr) {
            str = str + str2 + " ";
        }
        m2.j("MicroMsg.MMTraceRoute", str, null);
        ArrayList arrayList = new ArrayList();
        n nVar = new n(strArr, arrayList);
        t0 t0Var = (t0) t0.f344539d;
        t0Var.getClass();
        try {
            t0Var.j(nVar, 0L).get(5000L, TimeUnit.MILLISECONDS);
            m2.j("MicroMsg.MMTraceRoute", "watcher thread stopped" + str, null);
        } catch (InterruptedException | ExecutionException | TimeoutException unused) {
        }
        return arrayList;
    }
}
