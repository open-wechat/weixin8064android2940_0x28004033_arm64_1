package cd3;

import android.app.ActivityManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import java.util.Locale;

/* loaded from: classes11.dex */
public final class e implements q {

    /* renamed from: i, reason: collision with root package name */
    public static final b f23046i;

    /* renamed from: a, reason: collision with root package name */
    public long f23047a;

    /* renamed from: b, reason: collision with root package name */
    public long f23048b;

    /* renamed from: c, reason: collision with root package name */
    public long f23049c;

    /* renamed from: d, reason: collision with root package name */
    public long f23050d;

    /* renamed from: e, reason: collision with root package name */
    public long f23051e;

    /* renamed from: f, reason: collision with root package name */
    public int f23052f = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f23053g = false;

    /* renamed from: h, reason: collision with root package name */
    public long f23054h = 0;

    static {
        b bVar = new b(null);
        f23046i = bVar;
        bVar.add("");
        bVar.add(":tools");
        bVar.add(":appbrand0");
        bVar.add(":appbrand1");
        bVar.add(":appbrand2");
        bVar.add(":appbrand3");
        bVar.add(":appbrand4");
    }

    public e(a aVar) {
        DataInputStream dataInputStream;
        this.f23047a = 0L;
        this.f23048b = 0L;
        this.f23049c = 0L;
        this.f23050d = 0L;
        this.f23051e = 0L;
        synchronized (this) {
            try {
                dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(new File(a3.f181960a.getCacheDir(), e0.b("\u00e3\u0082\u00e7\u0083\u00dc\u00ba\u00c8\u00ad\u00dc\u00f2\u0090\u00f9\u0097")))));
            } catch (Throwable th6) {
                th = th6;
                dataInputStream = null;
            }
            try {
            } catch (Throwable th7) {
                th = th7;
                try {
                    m2.n("MircoMsg.AEDHLP", th, "[tomys] failure to load rec.", new Object[0]);
                    this.f23047a = 0L;
                    this.f23048b = 0L;
                    this.f23049c = 0L;
                    this.f23050d = System.currentTimeMillis();
                    this.f23051e = 0L;
                    e();
                } finally {
                    x8.v1(dataInputStream);
                }
            }
            if (dataInputStream.readInt() != -606158847) {
                throw new IllegalStateException("bad magic.");
            }
            this.f23047a = dataInputStream.readLong();
            this.f23048b = dataInputStream.readLong();
            this.f23049c = dataInputStream.readLong();
            this.f23050d = dataInputStream.readLong();
            long j16 = dataInputStream.readLong();
            if (j16 > 0 && this.f23051e <= 0) {
                this.f23051e = j16;
            }
        }
    }

    public static String a(String str, String str2) {
        return qy1.d.g().j(str, str2, false, true);
    }

    public static String b(int i16) {
        BufferedReader bufferedReader;
        String line;
        ActivityManager activityManager = (ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (activityManager == null) {
            return "";
        }
        try {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == i16) {
                        return runningAppProcessInfo.processName;
                    }
                }
            }
        } catch (Throwable th6) {
            m2.n("MircoMsg.AEDHLP", th6, "[tomys] failure on step1.", new Object[0]);
        }
        try {
            List<ActivityManager.RunningServiceInfo> runningServices = activityManager.getRunningServices(16384);
            if (runningServices != null) {
                for (ActivityManager.RunningServiceInfo runningServiceInfo : runningServices) {
                    if (runningServiceInfo.pid == i16) {
                        return runningServiceInfo.process;
                    }
                }
            }
        } catch (Throwable th7) {
            m2.n("MircoMsg.AEDHLP", th7, "[tomys] failure on step2.", new Object[0]);
        }
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader(String.format(Locale.ENGLISH, e0.b("\u00c3\u00ec\u009c\u00ee\u0081\u00e2\u00cd\u00e8\u008c\u00a3\u00c0\u00ad\u00c9\u00a5\u00cc\u00a2\u00c7"), Integer.valueOf(i16))));
        } catch (Throwable th8) {
            th = th8;
        }
        try {
            line = bufferedReader.readLine();
        } catch (Throwable th9) {
            th = th9;
            bufferedReader2 = bufferedReader;
            try {
                m2.n("MircoMsg.AEDHLP", th, "[tomys] failure on step3.", new Object[0]);
                return "";
            } finally {
                x8.v1(bufferedReader2);
            }
        }
        if (line == null) {
            x8.v1(bufferedReader);
            return "";
        }
        String strTrim = line.trim();
        x8.v1(bufferedReader);
        return strTrim;
    }

    public final synchronized void c(Throwable th6) {
        PrintWriter printWriter;
        if (th6 == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f23049c > 86400000) {
            StringWriter stringWriter = new StringWriter();
            try {
                printWriter = new PrintWriter(stringWriter);
                try {
                    th6.printStackTrace(printWriter);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                printWriter = null;
            }
            x8.v1(printWriter);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.i("Normsg_AED_Errors", "error:" + stringWriter.toString(), null);
            this.f23049c = jCurrentTimeMillis;
            e();
        }
    }

    public final synchronized void d() {
        if (!this.f23053g) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f23054h < 2000) {
                return;
            }
            this.f23054h = jCurrentTimeMillis;
            this.f23053g = true;
            yo3.l.INSTANCE.me(-2147483647);
        }
    }

    public final synchronized void e() {
        DataOutputStream dataOutputStream;
        DataOutputStream dataOutputStream2 = null;
        try {
            dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(new File(a3.f181960a.getCacheDir(), e0.b("\u00e3\u0082\u00e7\u0083\u00dc\u00ba\u00c8\u00ad\u00dc\u00f2\u0090\u00f9\u0097")))));
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            dataOutputStream.writeInt(-606158847);
            dataOutputStream.writeLong(this.f23047a);
            dataOutputStream.writeLong(this.f23048b);
            dataOutputStream.writeLong(this.f23049c);
            dataOutputStream.writeLong(this.f23050d);
            dataOutputStream.writeLong(this.f23051e);
            x8.v1(dataOutputStream);
        } catch (Throwable th7) {
            th = th7;
            dataOutputStream2 = dataOutputStream;
            try {
                m2.n("MircoMsg.AEDHLP", th, "[tomys] failure to save rec.", new Object[0]);
            } finally {
                x8.v1(dataOutputStream2);
            }
        }
    }
}
