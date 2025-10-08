package com.tencent.mm.app;

import android.content.Context;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.support.feature_service.ServiceDefException;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.concurrent.Callable;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes11.dex */
public final class k4 implements vs4.d {

    /* renamed from: a */
    public static final k4[] f50895a = {null};

    /* renamed from: b */
    public static final ParcelFileDescriptor[] f50896b = {null};

    public static String c(Context context, String str, String str2) {
        File file = new File(new File(new File(context.getFilesDir(), AppMeasurement.CRASH_ORIGIN).getAbsolutePath()), "java_" + str.replace(':', '_') + "_" + System.currentTimeMillis() + "_" + str2 + ".dmp");
        if (!file.exists()) {
            file.getParentFile().mkdirs();
        }
        return file.getAbsolutePath();
    }

    public static String d(Context context, String str, String str2) {
        File file = new File(new File(new File(context.getFilesDir(), AppMeasurement.CRASH_ORIGIN).getAbsolutePath()), "NativeCrash_" + str.replace(':', '_') + "_" + System.currentTimeMillis() + "_" + str2 + ".dmp");
        if (!file.exists()) {
            file.getParentFile().mkdirs();
        }
        return file.getAbsolutePath();
    }

    public static void e(String str, Throwable th6) {
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCrashReporter", "Crash msg content size: %s", Integer.valueOf(str.length()));
            if ((th6 instanceof ServiceDefException) || (th6.getCause() instanceof ServiceDefException)) {
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                th6.printStackTrace(printWriter);
                printWriter.close();
                str = stringWriter.toString();
            }
            g(MMCrashReportContents.b("", str, true, false), 0, false, true);
        } catch (Throwable th7) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMCrashReporter", th7, "Failed reporting java crash.", new Object[0]);
            throw th7;
        }
    }

    public static void f(final Context context, ParcelFileDescriptor parcelFileDescriptor) {
        k4[] k4VarArr = f50895a;
        if (k4VarArr[0] != null) {
            return;
        }
        synchronized (k4VarArr) {
            if (k4VarArr[0] != null) {
                return;
            }
            k4 k4Var = new k4();
            k4VarArr[0] = k4Var;
            vs4.c.f385907c = k4Var;
            ParcelFileDescriptor[] parcelFileDescriptorArr = f50896b;
            synchronized (parcelFileDescriptorArr) {
                parcelFileDescriptorArr[0] = parcelFileDescriptor;
            }
            MMCrashReportContents.f50594e.e((String) p3.b(new k4$$a()));
            MMCrashReportContents.f50596f.e(com.tencent.mm.sdk.platformtools.z.f182622g);
            MMCrashReportContents.f50600h.e(com.tencent.mm.sdk.platformtools.z.f182620e);
            MMCrashReportContents.f50602i.f(new k4$$b());
            MMCrashReportContents.f50604j.e((String) p3.b(new k4$$d()));
            MMCrashReportContents.f50606k.e(com.tencent.mm.sdk.platformtools.z.f182618c);
            MMCrashReportContents.f50608l.e(com.tencent.mm.sdk.platformtools.z.f182617b);
            MMCrashReportContents.f50611o.e(Long.valueOf(z.f51271b));
            MMCrashReportContents.f50615s.e((String) p3.b(new k4$$e()));
            MMCrashReportContents.f50616t.e(Build.CPU_ABI);
            MMCrashReportContents.f50621y.e((Integer) p3.b(new k4$$f()));
            MMCrashReportContents.f50622z.e((Boolean) p3.b(new k4$$g()));
            try {
                x.INSTANCE.a(new l4());
            } catch (Throwable unused) {
            }
            MMCrashReportContents.B.f(new k4$$h());
            MMCrashReportContents.A.f(new k4$$i());
            MMCrashReportContents.f50612p.f(new k4$$j());
            try {
                MMCrashReportContents.K.e(Integer.valueOf(com.tencent.xweb.z2.f(context)));
                if (com.tencent.xweb.z2.n()) {
                    MMCrashReportContents.L.e(Integer.valueOf(gg5.f.e()));
                }
                MMCrashReportContents.M.e(Integer.valueOf(XWalkEnvironment.k()));
                MMCrashReportContents.N.e(Boolean.valueOf(XWalkEnvironment.e()));
            } catch (Throwable unused2) {
            }
            try {
                new k4$$k().run();
            } catch (Throwable unused3) {
            }
            MMCrashReportContents.W.f(new k4$$l());
            MMCrashReportContents.Z.e((Integer) p3.b(new k4$$m()));
            MMCrashReportContents.f50587a0.e((String) p3.b(new Callable() { // from class: com.tencent.mm.app.k4$$n
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return com.tencent.mm.sdk.platformtools.g7.c(context);
                }
            }));
            MMCrashReportContents.f50589b0.e((String) p3.b(new Callable() { // from class: com.tencent.mm.app.k4$$o
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return com.tencent.mm.sdk.platformtools.g7.a(context);
                }
            }));
            MMCrashReportContents.f50599g0.e((String) p3.b(new k4$$p()));
            MMCrashReportContents.f50601h0.f(new k4$$q());
            MMCrashReportContents.f50603i0.f(new k4$$r());
            MMCrashReportContents.X.f(new k4$$s());
            MMCrashReportContents.f50605j0.f(new k4$$c());
        }
    }

    public static void g(String str, int i16, boolean z16, boolean z17) {
        String strTrim;
        PrintWriter printWriter;
        if (str == null || str.isEmpty()) {
            return;
        }
        p3.a("MicroMsg.MMCrashReporter", str);
        ParcelFileDescriptor[] parcelFileDescriptorArr = f50896b;
        synchronized (parcelFileDescriptorArr) {
            if (parcelFileDescriptorArr[0] != null) {
                PrintWriter printWriter2 = null;
                try {
                    if (str.length() > 3072) {
                        str = str.substring(0, 3072);
                    }
                    if (i16 > 0 && str.length() > i16) {
                        str = str.substring(0, i16);
                    }
                    strTrim = str.trim();
                    printWriter = new PrintWriter(new FileWriter(parcelFileDescriptorArr[0].getFileDescriptor()));
                } catch (Throwable th6) {
                    th = th6;
                }
                try {
                    printWriter.print("version:" + ((String) MMCrashReportContents.f50596f.c(true)));
                    printWriter.println(strTrim);
                    x8.v1(printWriter);
                } catch (Throwable th7) {
                    th = th7;
                    printWriter2 = printWriter;
                    try {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMCrashReporter", th, "writeException", new Object[0]);
                        x8.v1(printWriter2);
                    } catch (Throwable th8) {
                        x8.v1(printWriter2);
                        throw th8;
                    }
                }
            }
        }
    }

    @Override // vs4.d
    public void a(String str, String str2, boolean z16, String str3, String str4) {
    }

    @Override // vs4.d
    public void b(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        ParcelFileDescriptor[] parcelFileDescriptorArr = f50896b;
        synchronized (parcelFileDescriptorArr) {
            if (parcelFileDescriptorArr[0] != null) {
                try {
                    PrintWriter printWriter = new PrintWriter(new FileWriter(parcelFileDescriptorArr[0].getFileDescriptor()));
                    try {
                        printWriter.print("version:" + ((String) MMCrashReportContents.f50596f.c(true)));
                        printWriter.println(str);
                        printWriter.close();
                    } finally {
                    }
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMCrashReporter", th6, "reportRawMessage", new Object[0]);
                }
            }
        }
    }
}
