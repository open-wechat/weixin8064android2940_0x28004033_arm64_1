package c.t.m.sapp.c;

import android.content.Context;
import android.os.Build;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static b f18853a;

    /* renamed from: b, reason: collision with root package name */
    public Context f18854b;

    /* renamed from: c, reason: collision with root package name */
    public List<a> f18855c;

    /* renamed from: d, reason: collision with root package name */
    public String f18856d = "";

    public b(Context context) {
        this.f18855c = null;
        this.f18854b = context;
        this.f18855c = new ArrayList();
    }

    public static b a(Context context) {
        if (f18853a == null) {
            f18853a = new b(context);
        }
        return f18853a;
    }

    public final synchronized DexClassLoader a() {
        DexClassLoader dexClassLoader;
        File[] fileArrListFiles;
        k.a(this.f18854b);
        List<a> list = this.f18855c;
        if (list != null && list.size() > 0) {
            q.f18910d = q.a(this.f18855c);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.f18854b.getFilesDir().getAbsolutePath());
            String str = File.separator;
            sb6.append(str);
            sb6.append(this.f18856d);
            String string = sb6.toString();
            String str2 = this.f18854b.getFilesDir().getAbsolutePath() + str + q.f18909c;
            StringBuilder sb7 = new StringBuilder();
            String str3 = "";
            for (a aVar : this.f18855c) {
                if (aVar != null) {
                    sb7.append(string);
                    String str4 = File.separator;
                    sb7.append(str4);
                    sb7.append(aVar.f18849c);
                    sb7.append(File.pathSeparator);
                    if (aVar.f18849c.contains(ShareConstants.DEX_SUFFIX)) {
                        str3 = string + str4 + aVar.f18849c;
                    }
                }
            }
            try {
                if (Build.VERSION.SDK_INT >= 34) {
                    try {
                        new File(str3).setReadOnly();
                    } catch (Throwable th6) {
                        i.a("setReadOnly", th6);
                    }
                }
                System.currentTimeMillis();
                dexClassLoader = new DexClassLoader(sb7.toString(), str2, null, getClass().getClassLoader());
                String str5 = "";
                try {
                    File file = new File(string);
                    if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
                        for (File file2 : fileArrListFiles) {
                            str5 = str5 + (file2.getName() + "," + file2.length() + "," + q.a(file2)) + ";";
                        }
                    }
                    i.a("before load ,private dir files:" + str5);
                    e.a(this.f18854b).a("CPL", "suc:" + q.f18910d);
                    return dexClassLoader;
                } catch (Exception e16) {
                    e = e16;
                    i.a("try once", e);
                    e.a(this.f18854b).a("CPL", "fail:" + q.f18910d + ",exc:" + e.toString());
                    k.a(this.f18854b);
                    try {
                        System.currentTimeMillis();
                        DexClassLoader dexClassLoader2 = new DexClassLoader(sb7.toString(), str2, null, getClass().getClassLoader());
                        try {
                            e.a(this.f18854b).a("CPL", "suc:c" + q.f18910d);
                            return dexClassLoader2;
                        } catch (Throwable unused) {
                            dexClassLoader = dexClassLoader2;
                            i.a("try once failed", e);
                            return dexClassLoader;
                        }
                    } catch (Throwable unused2) {
                    }
                }
            } catch (Exception e17) {
                e = e17;
                dexClassLoader = null;
            }
        }
        return null;
    }

    public DexClassLoader a(List<a> list, String str) throws NumberFormatException {
        this.f18855c = list;
        this.f18856d = str;
        int i16 = 0;
        DexClassLoader dexClassLoaderA = null;
        while (true) {
            int i17 = i16 + 1;
            if (i16 >= 3) {
                break;
            }
            try {
                dexClassLoaderA = a();
                e.b().a("CPL", "lcn:" + i17);
                if (dexClassLoaderA != null) {
                    k.f(this.f18854b);
                    return dexClassLoaderA;
                }
                i16 = i17;
            } catch (Throwable th6) {
                e.b().a("CPL", "fail:" + th6.toString());
                k.f(this.f18854b);
                return dexClassLoaderA;
            }
        }
    }
}
