package c.t.m.sapp.c;

import android.content.Context;
import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.map.geolocation.sapp.TencentLocationManager;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;

/* loaded from: classes11.dex */
public class m implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    public static final String f18899a = TencentLocation.class.getPackage().getName();

    /* renamed from: b */
    public static m f18900b = null;

    /* renamed from: c */
    public Context f18901c;

    /* renamed from: d */
    public Thread.UncaughtExceptionHandler f18902d;

    /* renamed from: e */
    public volatile boolean f18903e = false;

    public m(Context context) {
        this.f18901c = context;
    }

    public static m a(Context context) {
        if (f18900b == null) {
            synchronized (m.class) {
                if (f18900b == null) {
                    f18900b = new m(context);
                }
            }
        }
        return f18900b;
    }

    public final String b(Throwable th6) {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th6.printStackTrace(printWriter);
            for (Throwable cause = th6.getCause(); cause != null; cause = cause.getCause()) {
                cause.printStackTrace(printWriter);
            }
            printWriter.close();
            stringBuffer.append(stringWriter.toString());
        } catch (Throwable unused) {
        }
        return stringBuffer.toString();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th6) {
        if (a(th6) && this.f18901c != null) {
            String strB = b(th6);
            if (!strB.contains("onLocationChanged") && !strB.contains("onStatusUpdate")) {
                q.d(this.f18901c, "__bad_dex_info___sapp", q.f18910d);
                q.b(this.f18901c, "__loc_sdk_run_duration___sapp", Long.valueOf(System.currentTimeMillis() - q.f18911e));
                String strReplaceAll = "EXP:" + q.f18910d + "," + strB;
                if (strReplaceAll.contains("\n")) {
                    strReplaceAll = strReplaceAll.replaceAll("\n", "\\$");
                }
                i.a(strReplaceAll);
                TencentLocationManager.getInstance(this.f18901c).removeUpdates(null);
                return;
            }
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f18902d;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th6);
        }
    }

    public final boolean a(Throwable th6) {
        if (th6 == null) {
            return false;
        }
        while (th6 != null) {
            for (StackTraceElement stackTraceElement : th6.getStackTrace()) {
                if ("TLSAPP".equals(stackTraceElement.getFileName())) {
                    return true;
                }
            }
            th6 = th6.getCause();
        }
        return false;
    }

    public void a() {
        if (this.f18903e) {
            return;
        }
        this.f18902d = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(f18900b);
        this.f18903e = true;
    }
}
