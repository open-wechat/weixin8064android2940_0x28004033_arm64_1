package com.tencent.midas.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.tencent.midas.comm.APLog;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import ie0.a;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import je0.c;

/* loaded from: classes11.dex */
public class APPluginActivity extends HellActivity implements IAPPluginActivity {
    private byte _hellAccFlag_;
    public Activity mProxyActivity = null;
    public Activity mActivity = null;
    public Context mContext = null;
    protected View mProxyContentView = null;
    protected String mPluginName = "";
    protected String mApkFilePath = "";
    protected PackageInfo mPackageInfo = null;
    protected boolean mIsRunInPlugin = false;
    private ClassLoader mDexClassLoader = null;
    private boolean mFinished = false;

    public static final Bitmap getDrawableBitmap(Drawable drawable) {
        if (drawable != null && (drawable instanceof BitmapDrawable)) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        return null;
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public boolean IDispatchTouchEvent(MotionEvent motionEvent) {
        try {
            return dispatchTouchEvent(motionEvent);
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void IFinish() {
        finish();
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public View IGetContentView() {
        return this.mProxyContentView;
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public Handler IGetInHandler() {
        return null;
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public Resources IGetResource() {
        Context context = this.mContext;
        return context != null ? context.getResources() : this.mActivity.getResources();
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void IInit(String str, String str2, Activity activity, ClassLoader classLoader, PackageInfo packageInfo) {
        this.mIsRunInPlugin = true;
        this.mDexClassLoader = classLoader;
        this.mProxyActivity = activity;
        this.mPluginName = str;
        this.mApkFilePath = str2;
        this.mPackageInfo = packageInfo;
        APPluginContext aPPluginContext = new APPluginContext(activity, 0, str2, classLoader);
        this.mContext = aPPluginContext;
        attachBaseContext(aPPluginContext);
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public boolean IIsWrapContent() {
        return true;
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void IOnActivityResult(int i16, int i17, Intent intent) {
        onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void IOnConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void IOnCreate(Bundle bundle) {
        onCreate(bundle);
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public boolean IOnCreateOptionsMenu(Menu menu) {
        return onCreateOptionsMenu(menu);
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void IOnDestroy() {
        onDestroy();
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public boolean IOnKeyDown(int i16, KeyEvent keyEvent) {
        return onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public boolean IOnKeyMultiple(int i16, int i17, KeyEvent keyEvent) {
        return onKeyMultiple(i16, i17, keyEvent);
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public boolean IOnKeyUp(int i16, KeyEvent keyEvent) {
        return onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public boolean IOnMenuItemSelected(int i16, MenuItem menuItem) {
        return onMenuItemSelected(i16, menuItem);
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void IOnNewIntent(Intent intent) {
        onNewIntent(intent);
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public boolean IOnOptionsItemSelected(MenuItem menuItem) {
        return onOptionsItemSelected(menuItem);
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void IOnPause() {
        onPause();
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public boolean IOnPrepareOptionsMenu(Menu menu) {
        return onPrepareOptionsMenu(menu);
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void IOnRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        onRequestPermissionsResult(i16, strArr, iArr);
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void IOnRestart() {
        onRestart();
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void IOnRestoreInstanceState(Bundle bundle) {
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void IOnResume() {
        onResume();
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void IOnSaveInstanceState(Bundle bundle) {
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void IOnStart() {
        onStart();
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void IOnStop() {
        onStop();
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public boolean IOnTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void IOnUserInteraction() {
        onUserInteraction();
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void IOnWindowFocusChanged(boolean z16) {
        onWindowFocusChanged(z16);
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void IRequestPermissions(String[] strArr, int i16) {
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(strArr);
        Collections.reverse(arrayList);
        a.d(this, arrayList.toArray(), "com/tencent/midas/plugin/APPluginActivity", "IRequestPermissions", "([Ljava/lang/String;I)V", "Undefined", "requestPermissions", "([Ljava/lang/String;I)V");
        requestPermissions((String[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        a.f(this, "com/tencent/midas/plugin/APPluginActivity", "IRequestPermissions", "([Ljava/lang/String;I)V", "Undefined", "requestPermissions", "([Ljava/lang/String;I)V");
        APLog.i("APPluginActivity", "IRequestPermissions() permissions=" + strArr + ", requestCode=" + i16);
        if (this.mIsRunInPlugin) {
            return;
        }
        super.requestPermissions(strArr, i16);
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void ISetIntent(Intent intent) {
        setIntent(intent);
    }

    @Override // com.tencent.midas.plugin.IAPPluginActivity
    public void ISetOutHandler(Handler handler) {
    }

    @Override // android.app.Activity
    public View findViewById(int i16) {
        View view;
        if (!this.mIsRunInPlugin || (view = this.mProxyContentView) == null) {
            return super.findViewById(i16);
        }
        View viewFindViewById = view.findViewById(i16);
        return viewFindViewById == null ? super.findViewById(i16) : viewFindViewById;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        int iIntValue;
        Intent intent;
        APLog.i("APPluginActivity", "APPluginActivity finish");
        if (!this.mIsRunInPlugin) {
            super.finish();
            return;
        }
        synchronized (this) {
            iIntValue = 0;
            try {
                Field declaredField = Activity.class.getDeclaredField("mResultCode");
                declaredField.setAccessible(true);
                iIntValue = ((Integer) declaredField.get(this)).intValue();
                Field declaredField2 = Activity.class.getDeclaredField("mResultData");
                declaredField2.setAccessible(true);
                intent = (Intent) declaredField2.get(this);
            } catch (Exception e16) {
                e16.toString();
                intent = null;
            }
        }
        if (this.mProxyActivity != null && !isFinishing()) {
            this.mProxyActivity.setResult(iIntValue, intent);
            this.mProxyActivity.finish();
        }
        this.mFinished = true;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        Activity activity;
        APLog.i("APPluginActivity", "APPluginActivity getApplicationContext mProxyActivity:" + this.mProxyActivity);
        return (!this.mIsRunInPlugin || (activity = this.mProxyActivity) == null) ? super.getApplicationContext() : activity.getApplicationContext();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ApplicationInfo getApplicationInfo() {
        return this.mIsRunInPlugin ? this.mPackageInfo.applicationInfo : super.getApplicationInfo();
    }

    @Override // android.app.Activity
    public int getChangingConfigurations() {
        return this.mIsRunInPlugin ? this.mProxyActivity.getChangingConfigurations() : super.getChangingConfigurations();
    }

    public Resources getHostResources() {
        return this.mProxyActivity.getResources();
    }

    @Override // android.app.Activity
    public LayoutInflater getLayoutInflater() {
        Context context = this.mContext;
        return context != null ? LayoutInflater.from(context) : LayoutInflater.from(this.mActivity);
    }

    public Activity getOutActivity() {
        return this.mProxyActivity;
    }

    public Resources getOutResources() {
        return this.mIsRunInPlugin ? this.mProxyActivity.getResources() : this.mActivity.getResources();
    }

    public PackageInfo getPackageInfo() {
        if (this.mIsRunInPlugin) {
            return this.mPackageInfo;
        }
        return null;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public String getPackageName() {
        return this.mIsRunInPlugin ? this.mPackageInfo.packageName : super.getPackageName();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if ("window".equals(str) || oa.a.SEARCH.equals(str)) {
            return this.mIsRunInPlugin ? this.mProxyActivity.getSystemService(str) : super.getSystemService(str);
        }
        Context context = this.mContext;
        return context != null ? context.getSystemService(str) : super.getSystemService(str);
    }

    @Override // android.app.Activity
    public Window getWindow() {
        if (!this.mIsRunInPlugin) {
            return super.getWindow();
        }
        Activity activity = this.mProxyActivity;
        if (activity == null) {
            return null;
        }
        return activity.getWindow();
    }

    @Override // android.app.Activity
    public WindowManager getWindowManager() {
        return this.mIsRunInPlugin ? this.mProxyActivity.getWindowManager() : super.getWindowManager();
    }

    @Override // android.app.Activity
    public boolean isFinishing() {
        return this.mIsRunInPlugin ? this.mFinished : super.isFinishing();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        APLog.i("APPluginActivity", "APPluginActivity onActivityResult");
        if (this.mIsRunInPlugin) {
            return;
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (this.mIsRunInPlugin) {
            this.mActivity = this.mProxyActivity;
            APPluginStatic.add(this);
        } else {
            super.onCreate(bundle);
            this.mActivity = this;
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        APLog.i("APPluginActivity", "onDestroy mIsRunInPlugin:" + this.mIsRunInPlugin);
        if (!this.mIsRunInPlugin) {
            super.onDestroy();
        } else {
            this.mDexClassLoader = null;
            APPluginStatic.remove(this);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (this.mIsRunInPlugin) {
            return false;
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyMultiple(int i16, int i17, KeyEvent keyEvent) {
        if (this.mIsRunInPlugin) {
            return false;
        }
        return super.onKeyMultiple(i16, i17, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (this.mIsRunInPlugin) {
            return false;
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        if (this.mIsRunInPlugin) {
            return;
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        APLog.i("APPluginActivity", "onRequestPermissionsResult() requestCode=" + i16);
        if (this.mIsRunInPlugin) {
            return;
        }
        super.onRequestPermissionsResult(i16, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onRestart() {
        if (this.mIsRunInPlugin) {
            return;
        }
        super.onRestart();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        if (this.mIsRunInPlugin) {
            return;
        }
        super.onResume();
    }

    @Override // android.app.Activity
    public void onStart() {
        if (this.mIsRunInPlugin) {
            return;
        }
        super.onStart();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        if (this.mIsRunInPlugin) {
            return;
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mIsRunInPlugin) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        if (this.mIsRunInPlugin) {
            return;
        }
        super.onWindowFocusChanged(z16);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        Activity activity;
        if (!this.mIsRunInPlugin || (activity = this.mProxyActivity) == null) {
            super.openOptionsMenu();
        } else {
            activity.openOptionsMenu();
        }
    }

    @Override // android.app.Activity
    public void overridePendingTransition(int i16, int i17) {
        if (this.mIsRunInPlugin) {
            this.mActivity.overridePendingTransition(i16, i17);
        } else {
            super.overridePendingTransition(i16, i17);
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i16) {
        if (!this.mIsRunInPlugin) {
            super.setContentView(i16);
            return;
        }
        View viewInflate = LayoutInflater.from(this).inflate(i16, (ViewGroup) null);
        this.mProxyContentView = viewInflate;
        this.mActivity.setContentView(viewInflate);
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i16) {
        super.setRequestedOrientation(i16);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i16) {
        Activity activity;
        if (!this.mIsRunInPlugin || (activity = this.mProxyActivity) == null) {
            super.setTheme(i16);
        } else {
            activity.setTheme(i16);
        }
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i16) {
        List<ResolveInfo> listQueryIntentActivities;
        if (!this.mIsRunInPlugin) {
            super.startActivityForResult(intent, i16);
            return;
        }
        boolean booleanExtra = false;
        if (intent.hasExtra(APPluginStatic.PARAM_PLUGIN_INTERNAL_ACTIVITIES_ONLY)) {
            booleanExtra = intent.getBooleanExtra(APPluginStatic.PARAM_PLUGIN_INTERNAL_ACTIVITIES_ONLY, false);
        } else {
            Activity activity = this.mProxyActivity;
            if (activity != null) {
                intent.setPackage(activity.getPackageName());
            }
            Activity activity2 = this.mActivity;
            if (activity2 != null && ((listQueryIntentActivities = activity2.getPackageManager().queryIntentActivities(intent, 65536)) == null || listQueryIntentActivities.size() == 0)) {
                booleanExtra = true;
            }
        }
        if (!booleanExtra) {
            Activity activity3 = this.mActivity;
            if (activity3 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                arrayList.add(intent);
                Collections.reverse(arrayList);
                a.k(activity3, arrayList.toArray(), "com/tencent/midas/plugin/APPluginActivity", "startActivityForResult", "(Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                return;
            }
            return;
        }
        intent.putExtra("pluginsdk_IsPluginActivity", true);
        Activity activity4 = this.mActivity;
        if (activity4 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            a.k(activity4, arrayList2.toArray(), "com/tencent/midas/plugin/APPluginActivity", "startActivityForResult", "(Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        if (this.mIsRunInPlugin) {
            this.mProxyContentView = view;
            this.mActivity.setContentView(view);
        } else {
            super.setContentView(view);
        }
    }
}
