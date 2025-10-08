package vi;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import com.tencent.mapsdk.internal.rv;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.wcdb.core.Database;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static c f381908a;

    /* renamed from: b, reason: collision with root package name */
    public static long f381909b;

    /* renamed from: c, reason: collision with root package name */
    public static long f381910c;

    /* renamed from: d, reason: collision with root package name */
    public static int f381911d;

    /* renamed from: e, reason: collision with root package name */
    public static final FileFilter f381912e = new b();

    /* JADX WARN: Can't wrap try/catch for region: R(16:0|2|89|3|(5:80|4|5|(2:74|6)|10)|87|24|85|25|26|(2:78|27)|46|(1:48)(1:49)|50|51|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e9, code lost:
    
        r1 = r0;
        r13 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ec, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ed, code lost:
    
        r16 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00f1, code lost:
    
        r13 = null;
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f4, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f5, code lost:
    
        r16 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f7, code lost:
    
        vi.j.c("Matrix.DeviceUtil", "RandomAccessFile(App Stat) reader fail, error: %s", r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0104, code lost:
    
        if (r16 != null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0106, code lost:
    
        r16.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x010a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x010b, code lost:
    
        vi.j.c("Matrix.DeviceUtil", "close app reader %s", r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0117, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0146, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0147, code lost:
    
        r1 = r0;
        r13 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x014a, code lost:
    
        if (r13 == null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x014c, code lost:
    
        r13.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0150, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0151, code lost:
    
        vi.j.c("Matrix.DeviceUtil", "close app reader %s", r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x015d, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:?, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:?, code lost:
    
        throw r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static double a() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vi.d.a():double");
    }

    public static Debug.MemoryInfo b(Context context) {
        try {
            Debug.MemoryInfo[] processMemoryInfo = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getProcessMemoryInfo(new int[]{Process.myPid()});
            if (processMemoryInfo.length > 0) {
                return processMemoryInfo[0];
            }
            return null;
        } catch (Exception e16) {
            j.c("Matrix.DeviceUtil", "getProcessMemoryInfo fail, error: %s", e16.toString());
            return null;
        }
    }

    public static int c(String str) throws Throwable {
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2, rv.f32703b));
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    if (line != null && line.matches("0-[\\d]+$")) {
                        int i16 = Integer.parseInt(line.substring(2)) + 1;
                        try {
                            fileInputStream2.close();
                        } catch (IOException e16) {
                            j.c("Matrix.DeviceUtil", "[getCoresFromFile] error! %s", e16.toString());
                        }
                        return i16;
                    }
                    try {
                        fileInputStream2.close();
                    } catch (IOException e17) {
                        j.c("Matrix.DeviceUtil", "[getCoresFromFile] error! %s", e17.toString());
                    }
                    return 0;
                } catch (IOException e18) {
                    e = e18;
                    fileInputStream = fileInputStream2;
                    j.c("Matrix.DeviceUtil", "[getCoresFromFile] error! %s", e.toString());
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e19) {
                            j.c("Matrix.DeviceUtil", "[getCoresFromFile] error! %s", e19.toString());
                        }
                    }
                    return 0;
                } catch (Throwable th6) {
                    th = th6;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e26) {
                            j.c("Matrix.DeviceUtil", "[getCoresFromFile] error! %s", e26.toString());
                        }
                    }
                    throw th;
                }
            } catch (IOException e27) {
                e = e27;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public static JSONObject d(JSONObject jSONObject, Application application) throws JSONException {
        try {
            jSONObject.put("machine", e(application));
            jSONObject.put("cpu_app", a());
            jSONObject.put("mem", g(application));
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) application.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getMemoryInfo(memoryInfo);
            jSONObject.put("mem_free", memoryInfo.availMem / 1024);
        } catch (JSONException e16) {
            j.b("Matrix.DeviceUtil", "[JSONException for stack, error: %s", e16);
        }
        return jSONObject;
    }

    public static c e(Context context) throws Throwable {
        int length;
        c cVar = f381908a;
        if (cVar != null) {
            return cVar;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jG = g(context);
        try {
            length = c("/sys/devices/system/cpu/possible");
            if (length == 0) {
                length = c("/sys/devices/system/cpu/present");
            }
        } catch (Exception unused) {
        }
        if (length == 0) {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(f381912e);
            length = fileArrListFiles == null ? 0 : fileArrListFiles.length;
        }
        if (length == 0) {
            length = 1;
        }
        j.c("Matrix.DeviceUtil", "[getLevel] totalMemory:%s coresNum:%s", Long.valueOf(jG), Integer.valueOf(length));
        if (jG >= 8589934592L) {
            f381908a = c.BEST;
        } else if (jG >= 6442450944L) {
            f381908a = c.HIGH;
        } else {
            c cVar2 = c.MIDDLE;
            if (jG >= 4294967296L) {
                f381908a = cVar2;
            } else if (jG >= 2147483648L) {
                if (length >= 4) {
                    f381908a = cVar2;
                } else if (length > 0) {
                    f381908a = c.LOW;
                }
            } else if (jG >= 0) {
                f381908a = c.BAD;
            } else {
                f381908a = c.UN_KNOW;
            }
        }
        j.c("Matrix.DeviceUtil", "getLevel, cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", level:" + f381908a, new Object[0]);
        return f381908a;
    }

    public static String f(String str) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th6;
        File file = new File(str);
        BufferedReader bufferedReader = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                StringBuilder sb6 = new StringBuilder();
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(fileInputStream, rv.f32703b));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                bufferedReader2.close();
                                String string = sb6.toString();
                                fileInputStream.close();
                                return string;
                            }
                            sb6.append(line);
                            sb6.append('\n');
                        } catch (Throwable th7) {
                            th = th7;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                }
            } catch (Throwable th9) {
                th6 = th9;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th6;
            }
        } catch (Throwable th10) {
            fileInputStream = null;
            th6 = th10;
        }
    }

    public static long g(Context context) {
        long j16 = f381909b;
        if (0 != j16) {
            return j16;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        activityManager.getMemoryInfo(memoryInfo);
        f381909b = memoryInfo.totalMem;
        f381910c = memoryInfo.threshold;
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        if (jMaxMemory == Database.DictDefaultMatchValue) {
            f381911d = activityManager.getMemoryClass();
        } else {
            f381911d = (int) (jMaxMemory / 1048576);
        }
        j.c("Matrix.DeviceUtil", "getTotalMemory cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", total_mem:" + f381909b + ", LowMemoryThresold:" + f381910c + ", Memory Class:" + f381911d, new Object[0]);
        return f381909b;
    }

    public static boolean h() {
        String str = Build.CPU_ABI;
        return "arm64-v8a".equalsIgnoreCase(str) || "x86_64".equalsIgnoreCase(str) || "mips64".equalsIgnoreCase(str);
    }
}
