package so;

import ai5.q;
import android.app.Application;
import android.util.Base64;
import com.tencent.cso.CsoLoader;
import com.tencent.mm.cso.log.CsoLog;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.io.File;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes6.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final oh5.g f357641a = oh5.h.a(e.f357639d);

    /* renamed from: b, reason: collision with root package name */
    public static volatile String f357642b;

    static {
        oh5.h.a(f.f357640d);
    }

    public static final void a(Application application, String revision) throws NoSuchAlgorithmException {
        o.g(application, "application");
        o.g(revision, "revision");
        String str = null;
        if (!z.f182635t) {
            m2.j("MicroMsg.CsoStartup", "skip initialize because cso is not enabled", null);
            return;
        }
        if (a3.u()) {
            CsoLoader csoLoader = CsoLoader.f27464a;
            CsoLoader.f27470g = c.f357637d;
            CsoLoader.f27472i = d.f357638d;
            return;
        }
        long logEnginePointer = CsoLog.getLogEnginePointer();
        CsoLoader csoLoader2 = CsoLoader.f27464a;
        zb.f fVar = new zb.f(logEnginePointer);
        if (CsoLoader.f27465b) {
            fVar.invoke();
        } else {
            synchronized (CsoLoader.f27466c) {
                if (CsoLoader.f27465b) {
                    fVar.invoke();
                } else {
                    CsoLoader.f27468e = fVar;
                }
            }
        }
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        String str2 = vj0.a.f383342b;
        o.f(str2, "baseRevision(...)");
        Charset charset = wk5.c.f393260a;
        byte[] bytes = str2.getBytes(charset);
        o.f(bytes, "getBytes(...)");
        messageDigest.update(bytes);
        String sourceDir = application.getApplicationInfo().sourceDir;
        o.f(sourceDir, "sourceDir");
        byte[] bytes2 = sourceDir.getBytes(charset);
        o.f(bytes2, "getBytes(...)");
        messageDigest.update(bytes2);
        String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
        o.f(strEncodeToString, "run(...)");
        if (32 < strEncodeToString.length()) {
            strEncodeToString = strEncodeToString.substring(0, 32);
            o.f(strEncodeToString, "substring(...)");
        }
        String str3 = strEncodeToString;
        if (!o.b(revision, vj0.a.f383342b)) {
            if (32 < revision.length()) {
                String strSubstring = revision.substring(0, 32);
                o.f(strSubstring, "substring(...)");
                str = strSubstring;
            } else {
                str = revision;
            }
        }
        String str4 = str;
        f357642b = str3.concat(revision);
        boolean zQ = a3.q();
        List listI = c0.i(application.getApplicationInfo().sourceDir, application.getApplicationInfo().nativeLibraryDir);
        if (CsoLoader.f27465b) {
            return;
        }
        synchronized (CsoLoader.f27466c) {
            if (CsoLoader.f27465b) {
                return;
            }
            String str5 = application.getApplicationInfo().sourceDir;
            File dataDir = application.getDataDir();
            o.d(dataDir);
            String absolutePath = q.g(dataDir, "cso").getAbsolutePath();
            oh5.l lVarA = zb.h.a(application);
            String[] strArr = (String[]) lVarA.f319907d;
            String[] strArr2 = (String[]) lVarA.f319908e;
            boolean z16 = (application.getApplicationInfo().flags & 268435456) != 0;
            o.d(str5);
            o.d(absolutePath);
            CsoLoader.f27467d = new zb.d(str5, absolutePath, str3, str4, (String[]) listI.toArray(new String[0]), zQ, strArr, strArr2, z16);
        }
    }
}
