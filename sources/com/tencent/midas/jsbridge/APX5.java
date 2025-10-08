package com.tencent.midas.jsbridge;

import android.content.Context;
import android.text.TextUtils;
import com.eclipsesource.mmv8.Platform;
import com.tencent.midas.comm.APLog;
import com.tencent.midas.comm.APPluginDataStorage;
import com.tencent.midas.data.APPluginDataInterface;
import com.tencent.midas.data.APPluginReportManager;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public class APX5 {

    /* renamed from: com.tencent.midas.jsbridge.APX5$1 */
    /* loaded from: classes10.dex */
    public static class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context val$context;

        public AnonymousClass1(Context context) {
            context = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = Class.forName("com.tencent.smtt.sdk.QbSdk").getMethod("initX5Environment", Context.class, Class.forName("com.tencent.smtt.sdk.QbSdk$PreInitCallback"));
                if (method != null) {
                    method.setAccessible(true);
                    method.invoke(null, context.getApplicationContext(), null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static String getTbsVersion() throws NoSuchFieldException, ClassNotFoundException, SecurityException {
        try {
            Class<?> cls = Class.forName("com.tencent.smtt.sdk.TbsConfig");
            Field field = cls.getField("TBS_SDK_VERSIONNAME");
            field.setAccessible(true);
            return (String) field.get(cls);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return Platform.UNKNOWN;
        }
    }

    private static boolean hasInitX5Method() {
        try {
            return Class.forName("com.tencent.smtt.sdk.QbSdk").getMethod("initX5Environment", Context.class, Class.forName("com.tencent.smtt.sdk.QbSdk$PreInitCallback")) != null;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return false;
        }
    }

    private static boolean initTbs(Context context) {
        APLog.d("APX5", "init Tbs Start");
        APPluginReportManager.getInstance().insertData(APPluginDataInterface.singleton().getLaunchInterface(), APPluginReportManager.MIDASPLUGIN_X5_INIT, "", "");
        boolean z16 = false;
        try {
            String tbsVersion = getTbsVersion();
            APLog.d("APX5", "get tbs version: " + tbsVersion);
            if (hasInitX5Method()) {
                APLog.d("APX5", "tbs has initX5 method");
                initX5Environment(context);
                z16 = true;
                APLog.d("APX5", "init Tbs Success. use X5 instead of Native WebView");
            } else {
                APLog.d("APX5", "tbs has no initX5 method");
                APLog.d("APX5", "unsupported tbs, version: " + tbsVersion);
            }
        } catch (Throwable th6) {
            APLog.e("APX5", "init tbs failed, use native WebView!");
            APLog.e("APX5", "unsupported tbs: exception: " + th6.getMessage());
        }
        APLog.d("APX5", "initTbs End");
        APPluginReportManager.getInstance().insertData(APPluginDataInterface.singleton().getLaunchInterface(), z16 ? APPluginReportManager.MIDASPLUGIN_X5_INIT_SUCCESS : APPluginReportManager.MIDASPLUGIN_X5_INIT_FAIL, "", "");
        return z16;
    }

    public static void initX5(Context context) {
        APLog.d("APX5", ">>>>>>> initX5 Start <<<<<<<");
        if (isX5Enabled(context)) {
            APLog.d("APX5", ">>>>>>> initX5 End <<<<<<<");
        } else {
            APLog.d("APX5", ">>>>>>> X5 is missed or disabled, use native WebView");
        }
    }

    private static void initX5Environment(Context context) {
        new Thread(new Runnable() { // from class: com.tencent.midas.jsbridge.APX5.1
            final /* synthetic */ Context val$context;

            public AnonymousClass1(Context context2) {
                context = context2;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Method method = Class.forName("com.tencent.smtt.sdk.QbSdk").getMethod("initX5Environment", Context.class, Class.forName("com.tencent.smtt.sdk.QbSdk$PreInitCallback"));
                    if (method != null) {
                        method.setAccessible(true);
                        method.invoke(null, context.getApplicationContext(), null);
                    }
                } catch (Throwable unused) {
                }
            }
        }).start();
    }

    public static boolean isX5Enabled(Context context) {
        Context applicationContext = context.getApplicationContext();
        String data = APPluginDataStorage.getData(applicationContext, APPluginDataInterface.SHARE_PREFERENCE_NAME, "enableX5");
        boolean z16 = !TextUtils.isEmpty(data) ? !data.equals("0") : true;
        APLog.d("APX5", "is enable X5: " + data);
        return z16 && initTbs(applicationContext);
    }

    public static boolean isX5WebView(Context context) {
        boolean z16 = !TextUtils.isEmpty(APPluginDataStorage.getData(context.getApplicationContext(), APPluginDataInterface.SHARE_PREFERENCE_NAME, "enableX5")) ? !r2.equals("0") : false;
        APLog.d("APX5", "isX5WebView: " + z16);
        return z16;
    }

    private static boolean needDownloadTbs(Context context) throws NoSuchMethodException, SecurityException {
        try {
            Method method = Class.forName("com.tencent.smtt.sdk.TbsDownloader").getMethod("needDownload", Context.class);
            if (method != null) {
                method.setAccessible(true);
                return ((Boolean) method.invoke(null, context)).booleanValue();
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return false;
    }

    private static void preInit(Context context) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Method method = Class.forName("com.tencent.smtt.sdk.QbSdk").getMethod("preInit", Context.class);
            if (method != null) {
                method.setAccessible(true);
                method.invoke(null, context);
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }
}
