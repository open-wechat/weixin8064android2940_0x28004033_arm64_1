package com.tencent.mapsdk.internal;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.tencent.mapsdk.internal.kp;
import com.tencent.mapsdk.internal.la;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.maps.model.LoggerConfig;
import java.io.File;
import java.io.FileFilter;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public final class kz extends kw {

    /* renamed from: g, reason: collision with root package name */
    private static File f31665g = null;

    /* renamed from: p, reason: collision with root package name */
    private static final int f31667p = -101;

    /* renamed from: q, reason: collision with root package name */
    private static final int f31668q = -102;

    /* renamed from: r, reason: collision with root package name */
    private static final int f31669r = -103;

    /* renamed from: c, reason: collision with root package name */
    public LoggerConfig.LogCallback f31671c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f31672d;

    /* renamed from: e, reason: collision with root package name */
    public TencentMapOptions f31673e;

    /* renamed from: h, reason: collision with root package name */
    private final Context f31674h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f31675i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f31676j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f31677k;

    /* renamed from: l, reason: collision with root package name */
    private int f31678l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f31679m;

    /* renamed from: n, reason: collision with root package name */
    private final int f31680n;

    /* renamed from: o, reason: collision with root package name */
    private static final HandlerThread f31666o = new HandlerThread("core-log-thread");

    /* renamed from: f, reason: collision with root package name */
    public static Handler f31664f = null;

    /* renamed from: s, reason: collision with root package name */
    private static final Handler.Callback f31670s = new Handler.Callback() { // from class: com.tencent.mapsdk.internal.kz.3

        /* renamed from: a, reason: collision with root package name */
        public static final String f31683a = "LOG-";

        /* renamed from: b, reason: collision with root package name */
        public final SimpleDateFormat f31684b = new SimpleDateFormat("yyyy_MM_dd", Locale.CHINA);

        /* renamed from: c, reason: collision with root package name */
        private Pair<String, StringBuilder> f31685c;

        private String a() {
            return this.f31684b.format(new Date());
        }

        private static String b() {
            return "###########\n" + (tf.f33009j + ", " + tf.f33008i + ", " + tf.f33002c + ", " + tf.f33001b + ", " + tf.f33014o) + "\n###########\n" + (hn.h() + ", " + hn.d() + ", " + hn.e() + ", " + hn.l() + ", " + hn.c() + ", " + hn.j() + ", " + hn.f() + ", " + hn.g() + ", " + hn.m() + ", " + hn.k() + ", " + hn.o() + ", " + hn.b()) + "\n###########\n";
        }

        private String c() {
            return f31683a.concat(String.valueOf(a()));
        }

        private static void d() throws Throwable {
            Calendar calendar = Calendar.getInstance();
            Date date = new Date();
            calendar.setTime(date);
            StringBuilder sb6 = new StringBuilder();
            StringBuilder sb7 = new StringBuilder();
            sb6.append("(");
            sb7.append("(");
            for (int i16 = 2; i16 != 0; i16--) {
                calendar.add(2, -1);
                StringBuilder sb8 = new StringBuilder();
                sb8.append(calendar.get(1));
                String string = sb8.toString();
                String str = String.format(Locale.CHINA, "%02d", Integer.valueOf(calendar.get(2) + 1));
                sb6.append(string);
                sb6.append("|");
                sb7.append(str);
                sb7.append("|");
                String str2 = string + "_" + str;
                File[] fileArrE = ks.e(kz.f31665g, "LOG.*" + str2 + ".*");
                if (fileArrE != null && fileArrE.length > 0) {
                    kv.a(fileArrE, kz.f31665g, "archive-".concat(String.valueOf(str2)));
                }
            }
            calendar.setTime(date);
            sb6.deleteCharAt(sb6.lastIndexOf("|")).append(")");
            sb7.deleteCharAt(sb7.lastIndexOf("|")).append(")");
            String str3 = "archive-" + sb6.toString() + "_" + sb7.toString() + ".zip";
            File[] fileArrE2 = ks.e(kz.f31665g, "archive-.*.zip");
            if (fileArrE2 != null) {
                for (File file : fileArrE2) {
                    if (!file.getName().matches(str3)) {
                        ks.b(file);
                    }
                }
            }
            StringBuilder sb9 = new StringBuilder("(");
            String str4 = "(" + calendar.get(1) + ")";
            sb9.append(String.format(Locale.CHINA, "%02d", Integer.valueOf(calendar.get(2) + 1)));
            sb9.append(")");
            String str5 = f31683a + str4 + "_" + ((Object) sb9) + "_.*";
            File[] fileArrE3 = ks.e(kz.f31665g, "LOG.*");
            if (fileArrE3 == null || fileArrE3.length <= 0) {
                return;
            }
            for (File file2 : fileArrE3) {
                if (!file2.getName().matches(str5)) {
                    ks.b(file2);
                }
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) throws Throwable {
            switch (message.what) {
                case -103:
                    break;
                case -102:
                    a(c());
                    break;
                case -101:
                    Object obj = message.obj;
                    if (obj == null) {
                        return false;
                    }
                    b bVar = (b) obj;
                    String strC = c();
                    Pair<String, StringBuilder> pair = this.f31685c;
                    if (pair != null && !((String) pair.first).equals(strC)) {
                        a((String) this.f31685c.first);
                    }
                    if (this.f31685c == null) {
                        this.f31685c = new Pair<>(strC, new StringBuilder());
                    }
                    StringBuilder sb6 = (StringBuilder) this.f31685c.second;
                    sb6.append(bVar.a());
                    sb6.append(bVar.f31693a);
                    sb6.append("\n");
                    if (sb6.length() < 10240) {
                        return false;
                    }
                    a(strC, sb6.toString());
                    this.f31685c = null;
                    return false;
                default:
                    return false;
            }
            if (kz.f31665g == null) {
                return false;
            }
            d();
            return false;
        }

        private void a(b bVar) throws Throwable {
            String strC = c();
            Pair<String, StringBuilder> pair = this.f31685c;
            if (pair != null && !((String) pair.first).equals(strC)) {
                a((String) this.f31685c.first);
            }
            if (this.f31685c == null) {
                this.f31685c = new Pair<>(strC, new StringBuilder());
            }
            StringBuilder sb6 = (StringBuilder) this.f31685c.second;
            sb6.append(bVar.a());
            sb6.append(bVar.f31693a);
            sb6.append("\n");
            if (sb6.length() >= 10240) {
                a(strC, sb6.toString());
                this.f31685c = null;
            }
        }

        private void a(String str) throws Throwable {
            Object obj;
            Pair<String, StringBuilder> pair = this.f31685c;
            if (pair == null || (obj = pair.second) == null || ((StringBuilder) obj).length() == 0) {
                return;
            }
            StringBuilder sb6 = (StringBuilder) this.f31685c.second;
            sb6.append("\n====================================== \n");
            a(str, sb6.toString());
            this.f31685c = null;
        }

        private static void a(String str, String str2) throws Throwable {
            File file = new File(kz.f31665g, str);
            if (!file.exists()) {
                ks.a(file);
                str2 = b() + str2;
            }
            ks.c(file, str2);
        }
    };

    /* renamed from: com.tencent.mapsdk.internal.kz$2, reason: invalid class name */
    public class AnonymousClass2 implements FileFilter {
        public AnonymousClass2() {
        }

        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            return Pattern.compile("log-.*.log").matcher(file.getName()).matches();
        }
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f31686a = Process.myPid();

        /* renamed from: b, reason: collision with root package name */
        private final String f31687b;

        /* renamed from: c, reason: collision with root package name */
        private final String f31688c;

        /* renamed from: d, reason: collision with root package name */
        private final String f31689d;

        /* renamed from: e, reason: collision with root package name */
        private final Throwable f31690e;

        /* renamed from: f, reason: collision with root package name */
        private final int f31691f;

        public a(int i16, String str, String str2, Throwable th6, int i17) {
            String str3;
            switch (i16) {
                case 2:
                    str3 = "VERBOSE";
                    break;
                case 3:
                    str3 = "DEBUG";
                    break;
                case 4:
                    str3 = "INFO";
                    break;
                case 5:
                    str3 = "WARN";
                    break;
                case 6:
                    str3 = "ERROR";
                    break;
                case 7:
                    str3 = "ASSERT";
                    break;
                default:
                    str3 = "";
                    break;
            }
            this.f31687b = str3;
            this.f31688c = str;
            this.f31689d = str2;
            this.f31690e = th6;
            this.f31691f = i17;
        }

        private static String a(int i16) {
            switch (i16) {
                case 2:
                    return "VERBOSE";
                case 3:
                    return "DEBUG";
                case 4:
                    return "INFO";
                case 5:
                    return "WARN";
                case 6:
                    return "ERROR";
                case 7:
                    return "ASSERT";
                default:
                    return "";
            }
        }

        private String b() {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.f31686a);
            sb6.append('[');
            sb6.append(Thread.currentThread().getName());
            sb6.append('-');
            sb6.append(Thread.currentThread().getId());
            sb6.append("][");
            sb6.append(this.f31691f);
            sb6.append("]|");
            sb6.append(this.f31687b);
            sb6.append('|');
            sb6.append(this.f31688c);
            sb6.append('|');
            sb6.append(this.f31689d);
            if (this.f31690e != null) {
                sb6.append('\n');
                sb6.append(Log.getStackTraceString(this.f31690e));
            }
            return sb6.toString();
        }

        public final b a() {
            b bVar = new b();
            bVar.f31693a = b();
            return bVar;
        }
    }

    public static class b {

        /* renamed from: b, reason: collision with root package name */
        private static final SimpleDateFormat f31692b = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.CHINA);

        /* renamed from: a, reason: collision with root package name */
        public String f31693a;

        /* renamed from: c, reason: collision with root package name */
        private final long f31694c = System.currentTimeMillis();

        public final String a() {
            return f31692b.format(Long.valueOf(this.f31694c)) + " : ";
        }
    }

    public kz(Context context, TencentMapOptions tencentMapOptions, int i16) {
        LoggerConfig loggerConfig;
        super(context, tencentMapOptions);
        this.f31676j = false;
        this.f31677k = false;
        this.f31678l = 6;
        this.f31679m = new String[]{la.a.f31698a, la.a.f31699b, la.a.f31700c, la.a.f31701d, la.a.f31702e, la.a.f31703f, la.a.f31704g, la.a.f31705h, kx.f31642e};
        this.f31671c = null;
        this.f31672d = true;
        this.f31674h = context;
        this.f31673e = tencentMapOptions;
        this.f31680n = i16;
        if (tencentMapOptions != null && (loggerConfig = tencentMapOptions.getLoggerConfig()) != null) {
            boolean zIsToFile = loggerConfig.isToFile();
            boolean zIsToConsole = loggerConfig.isToConsole();
            int level = loggerConfig.getLevel();
            String[] tags = loggerConfig.getTags();
            LoggerConfig.LogCallback logCallback = loggerConfig.getLogCallback();
            if (this.f31672d) {
                this.f31672d = false;
                File file = new File(mz.a(context, this.f31673e).c().getAbsolutePath());
                if (kk.a("5.8.3", "4.3.4", 3) < 0) {
                    ks.a(file, new AnonymousClass2());
                }
                if (zIsToFile || zIsToConsole || logCallback != null) {
                    if (zIsToFile) {
                        f31665g = ks.a(file, "logs");
                    }
                    this.f31676j = zIsToFile;
                    this.f31677k = zIsToConsole;
                    this.f31678l = level;
                    if (tags != null && tags.length > 0) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(Arrays.asList(this.f31679m));
                        arrayList.addAll(Arrays.asList(tags));
                        this.f31679m = (String[]) arrayList.toArray(new String[0]);
                    }
                    this.f31671c = logCallback;
                    HandlerThread handlerThread = f31666o;
                    if (!handlerThread.isAlive()) {
                        handlerThread.start();
                    }
                    Handler handler = new Handler(handlerThread.getLooper(), f31670s);
                    f31664f = handler;
                    handler.sendEmptyMessage(-103);
                }
            }
        }
        if (tf.f33003d) {
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.tencent.mapsdk.internal.kz.1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th6) {
                    kw.a(6, kx.f31641d, "UncaughtException: t[" + thread + "]", th6);
                    throw new RuntimeException(th6);
                }
            });
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void a(Context context, kp.a aVar) {
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void b(String str) {
        if (a(3, kx.f31641d)) {
            b(3, kx.f31641d, str, null);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void c(String str) {
        if (a(4, kx.f31641d)) {
            b(4, kx.f31641d, str, null);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void d(String str) {
        if (a(5, kx.f31641d)) {
            b(5, kx.f31641d, str, null);
        }
    }

    private void a(boolean z16, boolean z17, int i16, String[] strArr, LoggerConfig.LogCallback logCallback) {
        if (this.f31672d) {
            this.f31672d = false;
            File file = new File(mz.a(this.f31674h, this.f31673e).c().getAbsolutePath());
            if (kk.a("5.8.3", "4.3.4", 3) < 0) {
                ks.a(file, new AnonymousClass2());
            }
            if (z16 || z17 || logCallback != null) {
                if (z16) {
                    f31665g = ks.a(file, "logs");
                }
                this.f31676j = z16;
                this.f31677k = z17;
                this.f31678l = i16;
                if (strArr != null && strArr.length > 0) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(Arrays.asList(this.f31679m));
                    arrayList.addAll(Arrays.asList(strArr));
                    this.f31679m = (String[]) arrayList.toArray(new String[0]);
                }
                this.f31671c = logCallback;
                HandlerThread handlerThread = f31666o;
                if (!handlerThread.isAlive()) {
                    handlerThread.start();
                }
                Handler handler = new Handler(handlerThread.getLooper(), f31670s);
                f31664f = handler;
                handler.sendEmptyMessage(-103);
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void e(String str) {
        if (a(6, kx.f31641d)) {
            b(6, kx.f31641d, str, null);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void b(String str, Throwable th6) {
        if (a(3, kx.f31641d)) {
            b(3, kx.f31641d, str, th6);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void c(String str, Throwable th6) {
        if (a(4, kx.f31641d)) {
            b(4, kx.f31641d, str, th6);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void d(String str, Throwable th6) {
        if (a(5, kx.f31641d)) {
            b(5, kx.f31641d, str, th6);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void e(String str, Throwable th6) {
        if (a(6, kx.f31641d)) {
            b(6, kx.f31641d, str, th6);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void b(String str, String str2) {
        if (a(3, str)) {
            b(3, str, str2, null);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void c(String str, String str2) {
        if (a(4, str)) {
            b(4, str, str2, null);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void d(String str, String str2) {
        if (a(5, str)) {
            b(5, str, str2, null);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void e(String str, String str2) {
        if (a(6, str)) {
            b(6, str, str2, null);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void b(String str, String str2, Throwable th6) {
        if (a(3, str)) {
            b(3, str, str2, th6);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void c(String str, String str2, Throwable th6) {
        if (a(4, str)) {
            b(4, str, str2, th6);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void d(String str, String str2, Throwable th6) {
        if (a(5, str)) {
            b(5, str, str2, th6);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void e(String str, String str2, Throwable th6) {
        if (a(6, str)) {
            b(6, str, str2, th6);
        }
    }

    private void b(int i16, String str, String str2, Throwable th6) {
        String str3;
        if (kx.f31641d.equals(str)) {
            str3 = str;
        } else if (TextUtils.isEmpty(str)) {
            str3 = kx.f31641d;
        } else {
            str = "TMS-".concat(String.valueOf(str));
            str3 = str;
        }
        if (this.f31677k) {
            c(i16, str3, str2, th6);
        }
        if (this.f31671c != null || this.f31676j) {
            b bVarA = new a(i16, str3, str2, th6, this.f31680n).a();
            LoggerConfig.LogCallback logCallback = this.f31671c;
            if (logCallback != null) {
                logCallback.onLog(bVarA.a() + bVarA.f31693a);
            }
            if (this.f31676j) {
                Message messageObtain = Message.obtain();
                messageObtain.what = -101;
                messageObtain.obj = bVarA;
                Handler handler = f31664f;
                if (handler != null) {
                    handler.sendMessage(messageObtain);
                }
            }
        }
    }

    private void c(int i16, String str, String str2, Throwable th6) {
        if (th6 != null) {
            switch (i16) {
                case 7:
                    Log.wtf(str, str2, th6);
                    break;
            }
        } else {
            Log.println(i16, str, str2);
        }
        if (this.f31675i) {
            if (th6 != null) {
                str2 = str2 + " [error]:" + th6.getMessage();
            }
            System.out.println("[" + str + "]:" + str2);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void d() {
        if (this.f31672d) {
            return;
        }
        this.f31672d = true;
        this.f31671c = null;
        this.f31673e = null;
        Handler handler = f31664f;
        if (handler != null) {
            handler.sendEmptyMessage(-102);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final String c() {
        return f31665g.getAbsolutePath();
    }

    private boolean a(String str, int i16) {
        boolean z16 = false;
        for (String str2 : this.f31679m) {
            if (str2.equals(str)) {
                z16 = true;
            }
        }
        return z16 && i16 >= this.f31678l;
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void a(String str) {
        if (a(2, kx.f31641d)) {
            b(2, kx.f31641d, str, null);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void a(String str, Throwable th6) {
        if (a(2, kx.f31641d)) {
            b(2, kx.f31641d, str, th6);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void a(String str, String str2) {
        if (a(2, str)) {
            b(2, str, str2, null);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void a(String str, String str2, Throwable th6) {
        if (a(2, str)) {
            b(2, str, str2, th6);
        }
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final void a(boolean z16) {
        this.f31675i = z16;
    }

    @Override // com.tencent.mapsdk.internal.kw, com.tencent.mapsdk.internal.ky
    public final boolean a(int i16, String str) {
        boolean z16 = false;
        for (String str2 : this.f31679m) {
            if (str2.equals(str)) {
                z16 = true;
            }
        }
        return (z16 && i16 >= this.f31678l) || this.f31633b || (tf.f33003d && !kw.f31631a.contains(str));
    }
}
