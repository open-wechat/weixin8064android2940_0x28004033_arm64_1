package com.tencent.midas.plugin;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import com.tencent.midas.comm.APLog;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* loaded from: classes6.dex */
class APPluginContext extends ContextThemeWrapper {
    private AssetManager mAsset;
    private ClassLoader mClassLoader;
    private Resources mResources;
    private Resources.Theme mTheme;
    private int mThemeResId;

    public APPluginContext(Context context, int i16, String str, ClassLoader classLoader) {
        this(context, i16, str, classLoader, null);
    }

    private static String getApplicationPackageName(Context context) {
        if (context == null) {
            return "";
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager != null ? packageManager.getPackageInfo(context.getPackageName(), 0).packageName : "";
        } catch (Exception e16) {
            APLog.i("APMidasCommMethod", "getApplicationPackageName error:" + e16.toString());
            return "";
        }
    }

    private int getInnerRIdValue(String str) {
        int i16 = -1;
        try {
            String strSubstring = str.substring(0, str.indexOf(".R.") + 2);
            int iLastIndexOf = str.lastIndexOf(".");
            String strSubstring2 = str.substring(iLastIndexOf + 1, str.length());
            String strSubstring3 = str.substring(0, iLastIndexOf);
            String str2 = strSubstring + "$" + strSubstring3.substring(strSubstring3.lastIndexOf(".") + 1, strSubstring3.length());
            i16 = Class.forName(str2).getDeclaredField(strSubstring2).getInt(null);
            APLog.i("APPluginContext", "getInnderR rStrnig:" + strSubstring3 + ", className:" + str2 + ", fieldName:" + strSubstring2);
            return i16;
        } catch (Throwable unused) {
            return i16;
        }
    }

    private AssetManager getSelfAssets(Context context, String str) {
        AssetManager assetManager;
        boolean z16;
        boolean zEquals;
        AssetManager assetManager2 = null;
        try {
            assetManager = (AssetManager) AssetManager.class.newInstance();
        } catch (Throwable unused) {
        }
        try {
            try {
                Class.forName("com.tencent.theme.SkinEngine").getMethod("getInstances", new Class[0]);
                z16 = true;
            } catch (Exception e16) {
                APLog.w("APPluginContext", " is not has com.tencent.theme.SkinEngine e:" + e16.toString());
                z16 = false;
            }
            if (!z16) {
                try {
                    Class.forName("com.tencent.component.theme.SkinEngine").getMethod("getInstances", new Class[0]);
                    z16 = true;
                } catch (Exception e17) {
                    APLog.w("APPluginContext", " is not has com.tencent.component.theme.SkinEngine e:" + e17.toString());
                    z16 = false;
                }
            }
            try {
                zEquals = "com.tencent.weread".equals(getApplicationPackageName(context));
            } catch (Exception unused2) {
                zEquals = false;
            }
            if (z16 || zEquals) {
                ArrayList<String> midasEmptyPaht = APPluginUtils.getMidasEmptyPaht(context);
                APLog.i("APPluginContext", "loadEmptyResAPK emptyList.size:" + midasEmptyPaht.size());
                for (int i16 = 0; i16 < midasEmptyPaht.size(); i16++) {
                    String str2 = midasEmptyPaht.get(i16);
                    APLog.i("APPluginContext", "loadEmptyResAPK emptyResFirstPath:" + str2);
                    if (!TextUtils.isEmpty(str2)) {
                        APLog.i("APPluginContext", "loadEmptyResAPK id:" + ((Integer) AssetManager.class.getDeclaredMethod("addAssetPath", String.class).invoke(assetManager, str2)).intValue());
                    }
                }
            }
            AssetManager.class.getDeclaredMethod("addAssetPath", String.class).invoke(assetManager, str);
            try {
                for (String str3 : context.getApplicationInfo().sharedLibraryFiles) {
                    if (str3.endsWith(".apk")) {
                        AssetManager.class.getDeclaredMethod("addAssetPathAsSharedLibrary", String.class).invoke(assetManager, str3);
                    }
                }
                return assetManager;
            } catch (Exception unused3) {
                return assetManager;
            }
        } catch (Throwable unused4) {
            assetManager2 = assetManager;
            return assetManager2;
        }
    }

    private Resources getSelfRes(Context context, AssetManager assetManager) {
        return new Resources(assetManager, context.getResources().getDisplayMetrics(), context.getResources().getConfiguration());
    }

    private Resources.Theme getSelfTheme(Context context, Resources resources) throws NoSuchMethodException, SecurityException {
        Resources.Theme themeNewTheme = resources.newTheme();
        int themeId = getThemeId(context);
        this.mThemeResId = themeId;
        themeNewTheme.applyStyle(themeId, true);
        return themeNewTheme;
    }

    private static int getThemeId(Context context) throws NoSuchMethodException, SecurityException {
        try {
            Method method = ContextThemeWrapper.class.getMethod("getThemeResId", new Class[0]);
            method.setAccessible(true);
            return ((Integer) method.invoke(context, new Object[0])).intValue();
        } catch (Exception unused) {
            return -1;
        }
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.mAsset;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ClassLoader getClassLoader() {
        ClassLoader classLoader = this.mClassLoader;
        return classLoader != null ? classLoader : super.getClassLoader();
    }

    public Resources getRes() {
        return this.mResources;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.mResources;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        return this.mTheme;
    }

    public void setClassLoader(ClassLoader classLoader) {
        this.mClassLoader = classLoader;
    }

    public APPluginContext(Context context, int i16, String str, ClassLoader classLoader, Resources resources) {
        super(context, i16);
        this.mAsset = null;
        this.mResources = null;
        this.mTheme = null;
        this.mClassLoader = classLoader;
        APLog.i("APPluginContext", "APPluginContext mClassLoader:" + this.mClassLoader + " apkPath:" + str);
        if (resources != null) {
            this.mAsset = resources.getAssets();
            APLog.i("APPluginContext", "APPluginActivity APPluginContext 1 mAsset:" + this.mAsset);
            this.mResources = resources;
        } else {
            AssetManager selfAssets = getSelfAssets(context, str);
            this.mAsset = selfAssets;
            this.mResources = getSelfRes(context, selfAssets);
            APLog.i("APPluginContext", "APPluginActivity APPluginContext 2 mAsset:" + this.mAsset + ", mResources:" + this.mResources);
        }
        this.mTheme = getSelfTheme(context, this.mResources);
    }
}
