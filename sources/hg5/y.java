package hg5;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.xweb.p1;
import com.tencent.xweb.u1;
import com.tencent.xwebsdk.BuildConfig;
import gg5.t0;
import gg5.w3;
import gg5.x3;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class y extends h {

    /* renamed from: b */
    public Class f261564b = null;

    /* renamed from: c */
    public Class f261565c = null;

    /* renamed from: d */
    public int f261566d = -1;

    /* renamed from: e */
    public final ValueCallback f261567e = new u(this);

    /* renamed from: f */
    public final ValueCallback f261568f = new v(this);

    public static void v(y yVar) {
        SharedPreferences sharedPreferencesE = x3.e(yVar.m());
        if (sharedPreferencesE == null) {
            w3.c(yVar.m(), "recordEnv sp is null");
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesE.edit();
        if (editorEdit == null) {
            w3.c(yVar.m(), "recordEnv sp is null");
        } else {
            editorEdit.putString("lastEnvInfo", yVar.z());
            editorEdit.commit();
        }
    }

    public String A(int i16) {
        String strO = o(i16);
        if (strO == null || strO.isEmpty()) {
            w3.c(m(), "getDexDir, versionDir is empty");
            return "";
        }
        return strO + File.separator + ShareConstants.DEX_PATH;
    }

    public abstract String B();

    public abstract int C(int i16);

    public abstract String D();

    public p1 E(HashMap map) {
        Class cls = this.f261564b;
        if (cls == null) {
            w3.c(m(), "getViewStatus error, loadedReaderClass is null");
            return null;
        }
        try {
            Method method = cls.getMethod("getViewStatus", HashMap.class);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, map);
            if (objInvoke instanceof HashMap) {
                HashMap map2 = (HashMap) objInvoke;
                Object obj = map2.get("get_index");
                Object obj2 = map2.get("get_zoom");
                Object obj3 = map2.get("get_x");
                Object obj4 = map2.get("get_y");
                if ((obj instanceof Integer) && (obj2 instanceof Float) && (obj3 instanceof Integer) && (obj4 instanceof Integer)) {
                    return new p1(((Integer) obj).intValue(), ((Float) obj2).floatValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                }
                w3.c(m(), "getViewStatus error, value invalid");
            }
            return null;
        } catch (Throwable th6) {
            w3.c(m(), "getViewStatus error: " + th6);
            return null;
        }
    }

    public final String F(ClassLoader classLoader) {
        Class<?> clsLoadClass;
        try {
            if (classLoader != null) {
                clsLoadClass = classLoader.loadClass(B());
            } else {
                w();
                clsLoadClass = this.f261565c;
            }
            Method method = clsLoadClass.getMethod("getSupportFormats", new Class[0]);
            method.setAccessible(true);
            String str = (String) method.invoke(null, new Object[0]);
            return str == null ? "" : str;
        } catch (Throwable th6) {
            w3.c(m(), "loadSupportFormatsFromPlugin error: " + th6);
            return "";
        }
    }

    public void G(ValueCallback valueCallback, int i16) {
        int i17 = this.f261519a;
        if (i17 > 0 && (i16 == -3 || i16 == -13)) {
            synchronized (this) {
                this.f261564b = null;
                this.f261565c = null;
                this.f261566d = -1;
            }
            w3.c(m(), "invoke error or abi not match, abandon current version " + i17);
            String strO = o(i17);
            u(-1, true);
            if (strO != null && !strO.isEmpty()) {
                gg5.v.h(strO);
            }
        }
        if (valueCallback != null) {
            valueCallback.onReceiveValue(Integer.valueOf(i16));
        }
    }

    public boolean H(HashMap map, Activity activity, ViewGroup viewGroup, ValueCallback valueCallback, ValueCallback valueCallback2) {
        boolean z16;
        if (map == null || activity == null || viewGroup == null) {
            w3.c(m(), "readFile params is null");
            G(valueCallback2, -5);
            return false;
        }
        String str = (String) map.get("file_ext");
        if (str == null || str.isEmpty()) {
            w3.c(m(), "readFile fileExt is null");
            G(valueCallback2, -5);
            return false;
        }
        int i16 = this.f261519a;
        if (i16 <= 0) {
            w3.c(m(), "readFile plugin not installed");
            G(valueCallback2, -2);
            return false;
        }
        int iC = C(valueCallback != null ? 1 : 0);
        if (i16 < iC) {
            w3.c(m(), "readFile plugin version is too old, require: " + iC);
            G(valueCallback2, -11);
            return false;
        }
        w3.f(m(), "readFile by xweb, plugin version " + i16);
        if (BuildConfig.PLUGIN_NAME_PPT.equalsIgnoreCase(m())) {
            t(i16, 1068, 100, 150);
        } else if (BuildConfig.PLUGIN_NAME_PDF.equalsIgnoreCase(m())) {
            t(i16, 1071, 100, 150);
        } else if (BuildConfig.PLUGIN_NAME_WORD.equalsIgnoreCase(m())) {
            t(i16, 1069, 100, 150);
        } else if (BuildConfig.PLUGIN_NAME_EXCEL.equalsIgnoreCase(m())) {
            t(i16, 1070, 100, 150);
        } else if (BuildConfig.PLUGIN_NAME_OFFICE.equalsIgnoreCase(m())) {
            t(i16, 1544, 100, 150);
        } else if (BuildConfig.PLUGIN_NAME_TXT.equalsIgnoreCase(m())) {
            t(i16, 1889, 100, 150);
        } else {
            w3.c(m(), "unknown report id");
        }
        try {
            SharedPreferences sharedPreferencesE = x3.e(m());
            if (sharedPreferencesE == null) {
                w3.c(m(), "recordEnv sp is null");
                z16 = true;
            } else {
                z16 = !z().equals(sharedPreferencesE.getString("lastEnvInfo", ""));
            }
            if (z16) {
                w3.f(m(), "readFile, env changed");
            }
            map.put("env_changed", String.valueOf(z16));
            map.put("cache_dir", n(i16));
            map.put("res_dir", h(i16));
            map.put("plugin_version", String.valueOf(i16));
            w();
            ValueCallback valueCallback3 = this.f261568f;
            ValueCallback valueCallback4 = this.f261567e;
            if (valueCallback != null) {
                Method method = this.f261564b.getMethod("readFile", Activity.class, ViewGroup.class, ClassLoader.class, HashMap.class, ValueCallback.class, ValueCallback.class, ValueCallback.class, ValueCallback.class);
                method.setAccessible(true);
                com.tencent.xweb.g.b(str);
                method.invoke(null, activity, viewGroup, this.f261564b.getClassLoader(), map, valueCallback, valueCallback4, valueCallback3, new w(this, str, valueCallback2));
                return true;
            }
            Method method2 = this.f261564b.getMethod("readFile", Activity.class, ViewGroup.class, ClassLoader.class, HashMap.class, ValueCallback.class, ValueCallback.class, ValueCallback.class);
            method2.setAccessible(true);
            com.tencent.xweb.g.b(str);
            method2.invoke(null, activity, viewGroup, this.f261564b.getClassLoader(), map, valueCallback4, valueCallback3, new x(this, str, valueCallback2));
            return true;
        } catch (Throwable th6) {
            w3.c(m(), "readFile error: " + th6);
            com.tencent.xweb.n.l(m() + "_" + str, i16, "invoke error ", th6);
            G(valueCallback2, -3);
            return false;
        }
    }

    public boolean I(HashMap map) {
        Class cls = this.f261564b;
        if (cls == null) {
            w3.c(m(), "requestThumbnail error, loadedReaderClass is null");
            return false;
        }
        try {
            Method method = cls.getMethod("requestThumbnail", HashMap.class);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, map);
            if (objInvoke instanceof Boolean) {
                return ((Boolean) objInvoke).booleanValue();
            }
            return false;
        } catch (Throwable th6) {
            w3.c(m(), "requestThumbnail error: " + th6);
            return false;
        }
    }

    public final boolean J(String str) {
        if (XWalkEnvironment.f321769c == null) {
            w3.c(m(), "saveSupportFormats, context is null");
            return false;
        }
        SharedPreferences sharedPreferencesE = x3.e(m());
        if (sharedPreferencesE == null) {
            w3.c(m(), "saveSupportFormats, sp is null");
            return false;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesE.edit();
        editorEdit.putString("supportFormats", str);
        boolean zCommit = editorEdit.commit();
        w3.f(m(), "loadSupportFormat, ret = " + zCommit + ", formats: " + str);
        return zCommit;
    }

    public boolean K(HashMap map) {
        Class cls = this.f261564b;
        if (cls == null) {
            w3.c(m(), "setViewToStatus error, loadedReaderClass is null");
            return false;
        }
        try {
            Method method = cls.getMethod("setViewToStatus", HashMap.class);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, map);
            if (objInvoke instanceof Boolean) {
                return ((Boolean) objInvoke).booleanValue();
            }
            return false;
        } catch (Throwable th6) {
            w3.c(m(), "setViewToStatus error: " + th6);
            return false;
        }
    }

    @Override // hg5.h
    public void b() {
        int i16 = this.f261519a;
        if (i16 < 0) {
            w3.f(m(), "checkFiles, not installed");
            return;
        }
        int iA = a(i16, true, "");
        if (iA != 0) {
            w3.c(m(), "checkFiles failed, abandon version " + i16);
            String strM = m();
            if (t0.f247072c != null) {
                if (BuildConfig.PLUGIN_NAME_PPT.equals(strM)) {
                    t0.f247072c.b(1068L, 66L, 1L);
                } else if (BuildConfig.PLUGIN_NAME_PDF.equals(strM)) {
                    t0.f247072c.b(1071L, 66L, 1L);
                } else if (BuildConfig.PLUGIN_NAME_WORD.equals(strM)) {
                    t0.f247072c.b(1069L, 66L, 1L);
                } else if (BuildConfig.PLUGIN_NAME_EXCEL.equals(strM)) {
                    t0.f247072c.b(1070L, 66L, 1L);
                } else if (BuildConfig.PLUGIN_NAME_OFFICE.equals(strM)) {
                    t0.f247072c.b(1544L, 66L, 1L);
                } else if (BuildConfig.PLUGIN_NAME_TXT.equals(strM)) {
                    t0.f247072c.b(1889L, 66L, 1L);
                }
            }
            dg5.b.a(2, m(), i16, iA, "");
            String strO = o(i16);
            u(-1, true);
            if (strO == null || strO.isEmpty()) {
                return;
            }
            gg5.v.h(strO);
        }
    }

    @Override // hg5.h
    public String g(int i16, boolean z16) {
        String strO = o(i16);
        if (strO == null || strO.isEmpty()) {
            return "";
        }
        if (z16) {
            return strO + File.separator + m() + ".patch";
        }
        return strO + File.separator + m() + ".zip";
    }

    @Override // hg5.h
    public List j(int i16) {
        String strY = y(i16);
        if (strY == null || strY.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(strY);
        return arrayList;
    }

    @Override // hg5.h
    public boolean q() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:179:0x005b A[PHI: r3 r8
  0x005b: PHI (r3v24 java.io.File) = (r3v26 java.io.File), (r3v27 java.io.File), (r3v28 java.io.File), (r3v29 java.io.File) binds: [B:225:0x0134, B:211:0x00f4, B:200:0x00cf, B:178:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x005b: PHI (r8v6 java.util.zip.ZipFile) = 
  (r8v13 java.util.zip.ZipFile)
  (r8v14 java.util.zip.ZipFile)
  (r8v15 java.util.zip.ZipFile)
  (r8v11 java.util.zip.ZipFile)
 binds: [B:225:0x0134, B:211:0x00f4, B:200:0x00cf, B:178:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x014f  */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:225:0x0134 -> B:179:0x005b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:225:0x0134 -> B:180:0x005e). Please report as a decompilation issue!!! */
    @Override // hg5.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int s(gg5.o0 r21) {
        /*
            Method dump skipped, instructions count: 821
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hg5.y.s(gg5.o0):int");
    }

    public void w() {
        synchronized (this) {
            int iF = f(true);
            if (this.f261564b == null || this.f261565c == null || this.f261566d != iF) {
                w3.f(m(), "load class of version " + iF);
                ClassLoader classLoaderA = u1.a(y(iF), A(iF), h(iF));
                this.f261564b = classLoaderA.loadClass(D());
                this.f261565c = classLoaderA.loadClass(B());
                this.f261566d = iF;
            }
        }
    }

    public void x(HashMap map) {
        Class cls = this.f261564b;
        if (cls == null) {
            w3.c(m(), "finishReadFile error, loadedReaderClass is null");
            return;
        }
        try {
            Method method = cls.getMethod("finishReadFile", HashMap.class);
            method.setAccessible(true);
            method.invoke(null, map);
        } catch (Throwable th6) {
            w3.c(m(), "finishReadFile error: " + th6);
        }
    }

    public abstract String y(int i16);

    public final String z() {
        int i16;
        StringBuilder sb6 = new StringBuilder("display_");
        sb6.append(Build.DISPLAY);
        sb6.append(",sdk_");
        sb6.append(Build.VERSION.SDK_INT);
        sb6.append(",release_");
        sb6.append(Build.VERSION.RELEASE);
        sb6.append(",client_");
        Bundle bundle = XWalkEnvironment.f321780n;
        synchronized (bundle) {
            i16 = bundle.getInt("clientVersion", 0);
        }
        sb6.append(i16);
        return sb6.toString();
    }
}
