package com.tencent.midas.plugin;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.webkit.WebView;
import com.tencent.midas.comm.APLog;
import com.tencent.midas.comm.APLogUtil;
import com.tencent.midas.control.APMidasPayHelper;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.midas.data.APPluginReportManager;
import com.tencent.midas.jsbridge.APX5;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import dalvik.system.DexClassLoader;
import ie0.a;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import je0.c;

/* loaded from: classes11.dex */
public class APPluginProxyActivity extends HellActivity {
    private static final String TAG = "APPluginProxyActivity";
    private static boolean cutOutEnable = false;
    private static String gPluginApkFilePath = null;
    protected static String gPluginName = "MidasPay";
    public static boolean mAppForground = true;
    private static Field sMMapField;
    private static Method sUnparcelMethod;
    private String mLaunchActivity = null;
    private IAPPluginActivity mPluginActivity = null;
    private String mPluginApkFilePath = null;
    private String mPluginName = null;
    protected int mStopFlag = 0;
    protected String mCreateErrorInfo = null;

    private String initPlugin() {
        PackageInfo packageInfo = APPluginStatic.sPackageInfoMap.get(this.mPluginApkFilePath);
        if (packageInfo == null) {
            packageInfo = APApkFileParser.getPackageInfo(this, this.mPluginApkFilePath, 1);
            if (packageInfo == null) {
                return "Get Package Info Failed!";
            }
            if (Build.VERSION.SDK_INT >= 28 && APPluginUtils.isInNewProcess(this)) {
                try {
                    WebView.setDataDirectorySuffix("midaspay");
                } catch (Throwable unused) {
                }
            }
            try {
                if (!APX5.isX5WebView(this)) {
                    new WebView(this);
                }
                packageInfo.applicationInfo.sharedLibraryFiles = getApplicationInfo().sharedLibraryFiles;
                packageInfo.applicationInfo.sourceDir = getApplicationInfo().sourceDir;
                packageInfo.applicationInfo.publicSourceDir = getApplicationInfo().publicSourceDir;
            } catch (Exception unused2) {
            }
            APPluginStatic.sPackageInfoMap.put(this.mPluginApkFilePath, packageInfo);
        }
        PackageInfo packageInfo2 = packageInfo;
        String str = this.mLaunchActivity;
        if (str == null || str.length() == 0) {
            ActivityInfo[] activityInfoArr = packageInfo2.activities;
            if (activityInfoArr == null || activityInfoArr.length == 0) {
                return "Activity Not Found!";
            }
            this.mLaunchActivity = activityInfoArr[0].name;
        }
        DexClassLoader orCreateClassLoaderByPath = APPluginLoader.getOrCreateClassLoaderByPath(this, this.mPluginName, this.mPluginApkFilePath);
        getIntent().setExtrasClassLoader(orCreateClassLoaderByPath);
        IAPPluginActivity iAPPluginActivity = (IAPPluginActivity) orCreateClassLoaderByPath.loadClass(this.mLaunchActivity).newInstance();
        this.mPluginActivity = iAPPluginActivity;
        iAPPluginActivity.IInit(this.mPluginName, this.mPluginApkFilePath, this, orCreateClassLoaderByPath, packageInfo2);
        this.mPluginActivity.ISetIntent(getIntent());
        return null;
    }

    public static boolean isMoveTaskToBack(Context context, Intent intent) {
        return intent.getComponent() == null || !intent.getComponent().getPackageName().equals(context.getPackageName());
    }

    private boolean isStart3rdApp(Intent intent) {
        String action = intent.getAction();
        if (!TextUtils.isEmpty(action) && action.equals("android.media.action.IMAGE_CAPTURE")) {
            return true;
        }
        if (!TextUtils.isEmpty(action) && action.equals("android.intent.action.GET_CONTENT")) {
            return true;
        }
        ComponentName component = intent.getComponent();
        if (component == null) {
            return false;
        }
        String packageName = component.getPackageName();
        if (!TextUtils.isEmpty(packageName) && packageName.equals("com.tencent.midas.pay")) {
            return true;
        }
        String className = component.getClassName();
        return !TextUtils.isEmpty(className) && className.equals("com.qzone");
    }

    private void logStartPluginErrInfo(String str) {
        if (!str.contains("permission") && !str.contains("filenotfoundexception")) {
            if (str.contains("resources$notfoundexception") || str.contains("resourcesnotfoundexception")) {
                return;
            }
            str.contains("classnotfoundexception");
            return;
        }
        APLog.i("logStartPluginErrInfo", "mPluginApkFilePath" + this.mPluginApkFilePath);
        ApplicationInfo applicationInfo = getApplicationInfo();
        if (applicationInfo != null) {
            int i16 = applicationInfo.flags;
            APLog.d("", "UID: " + applicationInfo.uid + ", IsSystemApp: " + ((i16 & 1) > 0) + ", IsUpdateSystemApp: " + ((i16 & 128) > 0));
        }
    }

    public static void openActivityForResult(Activity activity, String str, String str2, String str3, Intent intent, int i16) {
        APLog.i("APPLuginProxyActivity", "APPluginProxyActivity openActivityForResult pluginName\uff1a" + str);
        APLog.i("APPLuginProxyActivity", "APPluginProxyActivity openActivityForResult contextActivity\uff1a" + activity);
        APLog.i("APPLuginProxyActivity", "APPluginProxyActivity openActivityForResult apkFilePath\uff1a" + str2);
        APLog.i("APPLuginProxyActivity", "APPluginProxyActivity openActivityForResult startIntent\uff1a".concat(intent.getClass().getSimpleName()));
        APLog.i("APPLuginProxyActivity", "APPluginProxyActivity openActivityForResult startIntent\uff1a" + intent.getClass().getCanonicalName());
        APLog.i("APPLuginProxyActivity", "APPluginProxyActivity openActivityForResult startIntent\uff1a" + intent.getClass().getClassLoader());
        gPluginName = str;
        try {
            gPluginApkFilePath = APPluginInstallerAndUpdater.getInstallPath(activity, str).getCanonicalPath();
        } catch (IOException unused) {
        }
        intent.putExtra(APPluginStatic.PARAM_PLUGIN_NAME, str);
        intent.putExtra(APPluginStatic.PARAM_LAUNCH_ACTIVITY, str3);
        intent.putExtra(APPluginStatic.PARAM_PLUGIN_PATH, str2);
        APLog.d("APPLuginProxyActivity", "put is new process: " + APMidasPayHelper.isNewProcess);
        APLog.d("APPLuginProxyActivity", "put is log enable: " + APMidasPayHelper.isLogEnable());
        intent.putExtra(APPluginStatic.PARAM_PLUGIN_IS_NEW_PROCESS, APMidasPayHelper.isNewProcess);
        intent.putExtra(APPluginStatic.PARAM_PLUGIN_LOG_ENABLE, APMidasPayHelper.isLogEnable());
        intent.putExtra(APPluginStatic.PARAM_PLUGIN_LOG_CALLBACK_CLASS_NAME, APMidasPayHelper.getLogCallbackClassName());
        intent.putExtra(APPluginStatic.PARAM_PLUGIN_CutOut_ENABLE, APMidasPayHelper.cutoutEnable);
        try {
            Class<?> cls = Class.forName("com.tencent.tauth.Tencent");
            Method method = cls.getMethod("isPermissionNotGranted", new Class[0]);
            method.setAccessible(true);
            intent.putExtra(APPluginStatic.PARAM_PLUGIN_OPENSDK_ENABLE, ((Boolean) method.invoke(cls, new Object[0])).booleanValue() ? false : true);
        } catch (Throwable unused2) {
        }
        try {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(intent);
            Collections.reverse(arrayList);
            a.k(activity, arrayList.toArray(), "com/tencent/midas/plugin/APPluginProxyActivity", "openActivityForResult", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        } catch (Throwable th6) {
            APLog.i("APPLuginProxyActivity", "APPluginProxyActivity openActivityForResult Throwable:" + th6.toString());
        }
    }

    private static void setClassLoaderToEveryBundle(Bundle bundle, ClassLoader classLoader) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (sUnparcelMethod == null || sMMapField == null) {
            Class<?> cls = bundle.getClass();
            Method declaredMethod = cls.getDeclaredMethod("unparcel", new Class[0]);
            sUnparcelMethod = declaredMethod;
            declaredMethod.setAccessible(true);
            Field declaredField = cls.getDeclaredField("mMap");
            sMMapField = declaredField;
            declaredField.setAccessible(true);
        }
        sUnparcelMethod.invoke(bundle, new Object[0]);
        Map map = (Map) sMMapField.get(bundle);
        if (map != null) {
            for (Object obj : map.values()) {
                if (obj instanceof Bundle) {
                    setClassLoaderToEveryBundle((Bundle) obj, classLoader);
                }
            }
        }
    }

    private void startPluginActivityForResult(Activity activity, String str, Intent intent, int i16) {
        APLog.i("APPLuginProxyActivity", "APPluginProxyActivity startPluginActivityForResult.private");
        Intent intent2 = new Intent(activity, getProxyActivity(str));
        intent2.putExtra(APPluginStatic.PARAM_PLUGIN_NAME, this.mPluginName);
        intent2.putExtra(APPluginStatic.PARAM_PLUGIN_PATH, this.mPluginApkFilePath);
        intent2.putExtra(APPluginStatic.PARAM_LAUNCH_ACTIVITY, str);
        APLog.i("APPLuginProxyActivity", "APPluginProxyActivity setExtrasClassLoader before");
        intent2.setExtrasClassLoader(intent.getExtras().getClassLoader());
        APLog.i("APPLuginProxyActivity", "APPluginProxyActivity setExtrasClassLoader after");
        intent2.addFlags(intent.getFlags());
        intent2.putExtras(intent);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        a.k(activity, arrayList.toArray(), "com/tencent/midas/plugin/APPluginProxyActivity", "startPluginActivityForResult", "(Landroid/app/Activity;Ljava/lang/String;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        IAPPluginActivity iAPPluginActivity = this.mPluginActivity;
        return iAPPluginActivity != null ? iAPPluginActivity.IDispatchTouchEvent(motionEvent) : super.dispatchTouchEvent(motionEvent);
    }

    public Class<? extends APPluginProxyActivity> getProxyActivity(String str) {
        return getClass();
    }

    public boolean isWrapContent() {
        IAPPluginActivity iAPPluginActivity = this.mPluginActivity;
        if (iAPPluginActivity != null) {
            return iAPPluginActivity.IIsWrapContent();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        APLog.i("APPLuginProxyActivity", "onActivityResult requestCode:" + i16 + " resultCode:" + i17 + " mPluginActivity:" + this.mPluginActivity);
        super.onActivityResult(i16, i17, intent);
        if (this.mPluginActivity != null) {
            try {
                ClassLoader classLoader = APPluginLoader.getClassLoader(this.mPluginName, APPluginUtils.getMD5FromPath(APPluginInstallerAndUpdater.getInstallPath(this, this.mPluginName).getCanonicalPath()));
                if (classLoader != null && intent != null) {
                    intent.setExtrasClassLoader(classLoader);
                }
                this.mPluginActivity.IOnActivityResult(i16, i17, intent);
            } catch (Exception e16) {
                APLog.w("APPLuginProxyActivity onActivityResult", e16.toString());
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        try {
            super.onBackPressed();
        } catch (IllegalStateException unused) {
            finish();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        IAPPluginActivity iAPPluginActivity = this.mPluginActivity;
        if (iAPPluginActivity != null) {
            try {
                iAPPluginActivity.IOnConfigurationChanged(configuration);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0213 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r17) {
        /*
            Method dump skipped, instructions count: 729
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.midas.plugin.APPluginProxyActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        IAPPluginActivity iAPPluginActivity = this.mPluginActivity;
        return iAPPluginActivity != null ? iAPPluginActivity.IOnCreateOptionsMenu(menu) : super.onCreateOptionsMenu(menu);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        APLog.i(TAG, "onDestroy mPluginActivity:" + this.mPluginActivity);
        APLogUtil.flushIfNewProcess();
        IAPPluginActivity iAPPluginActivity = this.mPluginActivity;
        if (iAPPluginActivity != null) {
            try {
                iAPPluginActivity.IOnDestroy();
            } catch (Exception unused) {
            }
        }
        APPluginReportManager.getInstance().dataReport(APMidasPluginInfo.LAUNCH_INTERFACE_LAUNCHPAY);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        IAPPluginActivity iAPPluginActivity = this.mPluginActivity;
        boolean zIOnKeyDown = iAPPluginActivity != null ? iAPPluginActivity.IOnKeyDown(i16, keyEvent) : false;
        return !zIOnKeyDown ? super.onKeyDown(i16, keyEvent) : zIOnKeyDown;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i16, MenuItem menuItem) {
        IAPPluginActivity iAPPluginActivity = this.mPluginActivity;
        return iAPPluginActivity != null ? iAPPluginActivity.IOnMenuItemSelected(i16, menuItem) : super.onMenuItemSelected(i16, menuItem);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ClassLoader classLoader = APPluginLoader.getClassLoader(this.mPluginName, APPluginUtils.getMD5FromPath(APPluginInstallerAndUpdater.getInstallPathString(this, this.mPluginName)));
        APLog.i("APPLuginProxyActivity", "APPluginProxyActivity onNewIntent mPluginName:" + this.mPluginName + " classLoader: " + classLoader);
        if (classLoader != null) {
            intent.setExtrasClassLoader(classLoader);
        }
        if (this.mPluginActivity == null || !intent.getBooleanExtra(APPluginStatic.PARAM_CLEAR_TOP, false)) {
            return;
        }
        this.mPluginActivity.IOnNewIntent(intent);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        IAPPluginActivity iAPPluginActivity = this.mPluginActivity;
        return iAPPluginActivity != null ? iAPPluginActivity.IOnOptionsItemSelected(menuItem) : super.onOptionsItemSelected(menuItem);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        IAPPluginActivity iAPPluginActivity = this.mPluginActivity;
        if (iAPPluginActivity != null) {
            iAPPluginActivity.IOnPause();
        }
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        IAPPluginActivity iAPPluginActivity = this.mPluginActivity;
        return iAPPluginActivity != null ? iAPPluginActivity.IOnPrepareOptionsMenu(menu) : super.onPrepareOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        APLog.i("APPLuginProxyActivity", "onRequestPermissionsResult requestCode:" + i16 + " permissions:" + strArr + " grantResults:" + iArr);
        super.onRequestPermissionsResult(i16, strArr, iArr);
        if (this.mPluginActivity != null) {
            try {
                APPluginLoader.getClassLoader(this.mPluginName, APPluginUtils.getMD5FromPath(APPluginInstallerAndUpdater.getInstallPath(this, this.mPluginName).getCanonicalPath()));
                this.mPluginActivity.IOnRequestPermissionsResult(i16, strArr, iArr);
            } catch (Exception e16) {
                APLog.w("APPLuginProxyActivity onRequestPermissionsResult", e16.toString());
            }
        }
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        ClassLoader classLoader = APPluginLoader.getClassLoader(this.mPluginName, APPluginUtils.getMD5FromPath(APPluginInstallerAndUpdater.getInstallPathString(this, this.mPluginName)));
        if (classLoader != null) {
            try {
                setClassLoaderToEveryBundle(bundle, classLoader);
            } catch (Exception unused) {
            }
        }
        try {
            super.onRestoreInstanceState(bundle);
        } catch (Exception unused2) {
        }
        IAPPluginActivity iAPPluginActivity = this.mPluginActivity;
        if (iAPPluginActivity != null) {
            iAPPluginActivity.IOnRestoreInstanceState(bundle);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        IAPPluginActivity iAPPluginActivity = this.mPluginActivity;
        if (iAPPluginActivity != null) {
            iAPPluginActivity.IOnResume();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        IAPPluginActivity iAPPluginActivity = this.mPluginActivity;
        if (iAPPluginActivity != null) {
            iAPPluginActivity.IOnSaveInstanceState(bundle);
        }
        bundle.putString(APPluginStatic.PARAM_PLUGIN_NAME, this.mPluginName);
        bundle.putString(APPluginStatic.PARAM_PLUGIN_LOCATION, this.mPluginName);
        bundle.putString(APPluginStatic.PARAM_PLUGIN_PATH, this.mPluginApkFilePath);
        bundle.putString(APPluginStatic.PARAM_LAUNCH_ACTIVITY, this.mLaunchActivity);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        IAPPluginActivity iAPPluginActivity = this.mPluginActivity;
        if (iAPPluginActivity != null) {
            iAPPluginActivity.IOnStart();
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        IAPPluginActivity iAPPluginActivity = this.mPluginActivity;
        if (iAPPluginActivity != null) {
            iAPPluginActivity.IOnStop();
        }
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        IAPPluginActivity iAPPluginActivity = this.mPluginActivity;
        return iAPPluginActivity != null ? iAPPluginActivity.IOnTouchEvent(motionEvent) : super.onTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void onUserInteraction() {
        IAPPluginActivity iAPPluginActivity = this.mPluginActivity;
        if (iAPPluginActivity != null) {
            iAPPluginActivity.IOnUserInteraction();
        } else {
            super.onUserInteraction();
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        IAPPluginActivity iAPPluginActivity = this.mPluginActivity;
        if (iAPPluginActivity != null) {
            iAPPluginActivity.IOnWindowFocusChanged(z16);
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i16) {
        APLog.i(TAG, "setRequestedOrientation requestedOrientation:" + i16);
        super.setRequestedOrientation(i16);
    }

    public boolean shouldHandleStartPluginFailed(String str) {
        if (str.contains("permission") || str.contains("filenotfoundexception")) {
            showNeedUninstanllAndInstallDialog();
            return true;
        }
        if (!str.contains("resources$notfoundexception") && !str.contains("resourcesnotfoundexception")) {
            return false;
        }
        showNeedUninstanllAndInstallDialog();
        return true;
    }

    public void showNeedUninstanllAndInstallDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("\u6e29\u99a8\u63d0\u793a");
        builder.setMessage("\u7cfb\u7edf\u7e41\u5fd9" + this.mPluginName + "\u5931\u8d25\uff0c\u8bf7\u5378\u8f7d\u91cd\u88c5~");
        builder.setPositiveButton("\u6211\u77e5\u9053\u4e86", new DialogInterface.OnClickListener() { // from class: com.tencent.midas.plugin.APPluginProxyActivity.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                APPluginProxyActivity.this.finish();
            }
        });
        try {
            builder.create().show();
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i16) {
        if (intent.getBooleanExtra("pluginsdk_IsPluginActivity", false)) {
            ComponentName component = intent.getComponent();
            String className = component != null ? component.getClassName() : null;
            intent.putExtra("pluginsdk_IsPluginActivity", false);
            if (className != null && className.length() > 0) {
                startPluginActivityForResult(this, className, intent, i16);
            }
        } else {
            super.startActivityForResult(intent, i16);
        }
        this.mStopFlag = 2;
    }

    public void startActivityForResult(Intent intent, int i16, int i17) {
        APLog.i("APPLuginProxyActivity", "startActivityForResult.public");
        this.mStopFlag = 2;
        isStart3rdApp(intent);
        if (!isMoveTaskToBack(this, intent)) {
            intent.addFlags(262144);
        }
        super.startActivityForResult(intent, i16);
    }
}
