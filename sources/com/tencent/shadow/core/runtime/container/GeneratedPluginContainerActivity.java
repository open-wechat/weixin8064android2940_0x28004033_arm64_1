package com.tencent.shadow.core.runtime.container;

import android.app.ActionBar;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.Dialog;
import android.app.DirectAction;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.LoaderManager;
import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.app.PictureInPictureUiState;
import android.app.SharedElementCallback;
import android.app.TaskStackBuilder;
import android.app.VoiceInteractor;
import android.app.assist.AssistContent;
import android.content.AttributionSource;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextParams;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.LocusId;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.media.session.MediaController;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.OutcomeReceiver;
import android.os.PersistableBundle;
import android.os.UserHandle;
import android.transition.Scene;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.ContextMenu;
import android.view.Display;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Toolbar;
import android.window.OnBackInvokedDispatcher;
import android.window.SplashScreen;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes14.dex */
abstract class GeneratedPluginContainerActivity extends PluginContainerActivityParent implements GeneratedHostActivityDelegator {
    GeneratedHostActivityDelegate hostActivityDelegate;

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superAddContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.addContentView(view, layoutParams);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superApplyOverrideConfiguration(Configuration configuration) {
        super.applyOverrideConfiguration(configuration);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superAttachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superBindIsolatedService(Intent intent, int i16, String str, Executor executor, ServiceConnection serviceConnection) {
        return super.bindIsolatedService(intent, i16, str, executor, serviceConnection);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superBindService(Intent intent, ServiceConnection serviceConnection, int i16) {
        return super.bindService(intent, serviceConnection, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superBindServiceAsUser(Intent intent, ServiceConnection serviceConnection, Context.BindServiceFlags bindServiceFlags, UserHandle userHandle) {
        return super.bindServiceAsUser(intent, serviceConnection, bindServiceFlags, userHandle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int _superCheckCallingOrSelfPermission(String str) {
        return super.checkCallingOrSelfPermission(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int _superCheckCallingOrSelfUriPermission(Uri uri, int i16) {
        return super.checkCallingOrSelfUriPermission(uri, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int[] _superCheckCallingOrSelfUriPermissions(List<Uri> list, int i16) {
        return super.checkCallingOrSelfUriPermissions(list, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int _superCheckCallingPermission(String str) {
        return super.checkCallingPermission(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int _superCheckCallingUriPermission(Uri uri, int i16) {
        return super.checkCallingUriPermission(uri, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int[] _superCheckCallingUriPermissions(List<Uri> list, int i16) {
        return super.checkCallingUriPermissions(list, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int _superCheckPermission(String str, int i16, int i17) {
        return super.checkPermission(str, i16, i17);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int _superCheckSelfPermission(String str) {
        return super.checkSelfPermission(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int _superCheckUriPermission(Uri uri, int i16, int i17, int i18) {
        return super.checkUriPermission(uri, i16, i17, i18);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int[] _superCheckUriPermissions(List<Uri> list, int i16, int i17, int i18) {
        return super.checkUriPermissions(list, i16, i17, i18);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superClearOverrideActivityTransition(int i16) {
        super.clearOverrideActivityTransition(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superClearWallpaper() throws IOException {
        super.clearWallpaper();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superCloseContextMenu() {
        super.closeContextMenu();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superCloseOptionsMenu() {
        super.closeOptionsMenu();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Context _superCreateAttributionContext(String str) {
        return super.createAttributionContext(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Context _superCreateConfigurationContext(Configuration configuration) {
        return super.createConfigurationContext(configuration);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Context _superCreateContext(ContextParams contextParams) {
        return super.createContext(contextParams);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Context _superCreateContextForSplit(String str) {
        return super.createContextForSplit(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Context _superCreateDeviceContext(int i16) {
        return super.createDeviceContext(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Context _superCreateDeviceProtectedStorageContext() {
        return super.createDeviceProtectedStorageContext();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Context _superCreateDisplayContext(Display display) {
        return super.createDisplayContext(display);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Context _superCreatePackageContext(String str, int i16) {
        return super.createPackageContext(str, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public PendingIntent _superCreatePendingResult(int i16, Intent intent, int i17) {
        return super.createPendingResult(i16, intent, i17);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Context _superCreateWindowContext(int i16, Bundle bundle) {
        return super.createWindowContext(i16, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public String[] _superDatabaseList() {
        return super.databaseList();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superDeleteDatabase(String str) {
        return super.deleteDatabase(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superDeleteFile(String str) {
        return super.deleteFile(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superDeleteSharedPreferences(String str) {
        return super.deleteSharedPreferences(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superDismissDialog(int i16) {
        super.dismissDialog(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superDismissKeyboardShortcutsHelper() {
        super.dismissKeyboardShortcutsHelper();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superDispatchGenericMotionEvent(MotionEvent motionEvent) {
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superDispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superDispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superDispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superDispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superDispatchTrackballEvent(MotionEvent motionEvent) {
        return super.dispatchTrackballEvent(motionEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superDump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superEnforceCallingOrSelfPermission(String str, String str2) {
        super.enforceCallingOrSelfPermission(str, str2);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superEnforceCallingOrSelfUriPermission(Uri uri, int i16, String str) {
        super.enforceCallingOrSelfUriPermission(uri, i16, str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superEnforceCallingPermission(String str, String str2) {
        super.enforceCallingPermission(str, str2);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superEnforceCallingUriPermission(Uri uri, int i16, String str) {
        super.enforceCallingUriPermission(uri, i16, str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superEnforcePermission(String str, int i16, int i17, String str2) {
        super.enforcePermission(str, i16, i17, str2);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superEnforceUriPermission(Uri uri, String str, String str2, int i16, int i17, int i18, String str3) {
        super.enforceUriPermission(uri, str, str2, i16, i17, i18, str3);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superEnterPictureInPictureMode() {
        super.enterPictureInPictureMode();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public String[] _superFileList() {
        return super.fileList();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public <T extends View> T _superFindViewById(int i16) {
        return (T) super.findViewById(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superFinish() {
        super.finish();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superFinishActivity(int i16) {
        super.finishActivity(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superFinishActivityFromChild(Activity activity, int i16) {
        super.finishActivityFromChild(activity, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superFinishAffinity() {
        super.finishAffinity();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superFinishAfterTransition() {
        super.finishAfterTransition();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superFinishAndRemoveTask() {
        super.finishAndRemoveTask();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superFinishFromChild(Activity activity) {
        super.finishFromChild(activity);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public ActionBar _superGetActionBar() {
        return super.getActionBar();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Application _superGetApplication() {
        return super.getApplication();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Context _superGetApplicationContext() {
        return super.getApplicationContext();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public ApplicationInfo _superGetApplicationInfo() {
        return super.getApplicationInfo();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public AssetManager _superGetAssets() {
        return super.getAssets();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public AttributionSource _superGetAttributionSource() {
        return super.getAttributionSource();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public String _superGetAttributionTag() {
        return super.getAttributionTag();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Context _superGetBaseContext() {
        return super.getBaseContext();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public File _superGetCacheDir() {
        return super.getCacheDir();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public ComponentName _superGetCallingActivity() {
        return super.getCallingActivity();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public String _superGetCallingPackage() {
        return super.getCallingPackage();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int _superGetChangingConfigurations() {
        return super.getChangingConfigurations();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public ClassLoader _superGetClassLoader() {
        return super.getClassLoader();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public File _superGetCodeCacheDir() {
        return super.getCodeCacheDir();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public ComponentName _superGetComponentName() {
        return super.getComponentName();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public ContentResolver _superGetContentResolver() {
        return super.getContentResolver();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Scene _superGetContentScene() {
        return super.getContentScene();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public TransitionManager _superGetContentTransitionManager() {
        return super.getContentTransitionManager();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public View _superGetCurrentFocus() {
        return super.getCurrentFocus();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public File _superGetDataDir() {
        return super.getDataDir();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public File _superGetDatabasePath(String str) {
        return super.getDatabasePath(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int _superGetDeviceId() {
        return super.getDeviceId();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public File _superGetDir(String str, int i16) {
        return super.getDir(str, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Display _superGetDisplay() {
        return super.getDisplay();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public File _superGetExternalCacheDir() {
        return super.getExternalCacheDir();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public File[] _superGetExternalCacheDirs() {
        return super.getExternalCacheDirs();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public File _superGetExternalFilesDir(String str) {
        return super.getExternalFilesDir(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public File[] _superGetExternalFilesDirs(String str) {
        return super.getExternalFilesDirs(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public File[] _superGetExternalMediaDirs() {
        return super.getExternalMediaDirs();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public File _superGetFileStreamPath(String str) {
        return super.getFileStreamPath(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public File _superGetFilesDir() {
        return super.getFilesDir();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public FragmentManager _superGetFragmentManager() {
        return super.getFragmentManager();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Intent _superGetIntent() {
        return super.getIntent();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Object _superGetLastNonConfigurationInstance() {
        return super.getLastNonConfigurationInstance();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public String _superGetLaunchedFromPackage() {
        return super.getLaunchedFromPackage();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int _superGetLaunchedFromUid() {
        return super.getLaunchedFromUid();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public LayoutInflater _superGetLayoutInflater() {
        return super.getLayoutInflater();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public LoaderManager _superGetLoaderManager() {
        return super.getLoaderManager();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public String _superGetLocalClassName() {
        return super.getLocalClassName();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Executor _superGetMainExecutor() {
        return super.getMainExecutor();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Looper _superGetMainLooper() {
        return super.getMainLooper();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int _superGetMaxNumPictureInPictureActions() {
        return super.getMaxNumPictureInPictureActions();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public MediaController _superGetMediaController() {
        return super.getMediaController();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public MenuInflater _superGetMenuInflater() {
        return super.getMenuInflater();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public File _superGetNoBackupFilesDir() {
        return super.getNoBackupFilesDir();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public File _superGetObbDir() {
        return super.getObbDir();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public File[] _superGetObbDirs() {
        return super.getObbDirs();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public OnBackInvokedDispatcher _superGetOnBackInvokedDispatcher() {
        return super.getOnBackInvokedDispatcher();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public String _superGetOpPackageName() {
        return super.getOpPackageName();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public String _superGetPackageCodePath() {
        return super.getPackageCodePath();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public PackageManager _superGetPackageManager() {
        return super.getPackageManager();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public String _superGetPackageName() {
        return super.getPackageName();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public String _superGetPackageResourcePath() {
        return super.getPackageResourcePath();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public ContextParams _superGetParams() {
        return super.getParams();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Activity _superGetParent() {
        return super.getParent();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Intent _superGetParentActivityIntent() {
        return super.getParentActivityIntent();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public SharedPreferences _superGetPreferences(int i16) {
        return super.getPreferences(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Uri _superGetReferrer() {
        return super.getReferrer();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int _superGetRequestedOrientation() {
        return super.getRequestedOrientation();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Resources _superGetResources() {
        return super.getResources();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public SearchEvent _superGetSearchEvent() {
        return super.getSearchEvent();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public SharedPreferences _superGetSharedPreferences(String str, int i16) {
        return super.getSharedPreferences(str, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public SplashScreen _superGetSplashScreen() {
        return super.getSplashScreen();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Object _superGetSystemService(String str) {
        return super.getSystemService(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public String _superGetSystemServiceName(Class<?> cls) {
        return super.getSystemServiceName(cls);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int _superGetTaskId() {
        return super.getTaskId();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Resources.Theme _superGetTheme() {
        return super.getTheme();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public CharSequence _superGetTitle() {
        return super.getTitle();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int _superGetTitleColor() {
        return super.getTitleColor();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public VoiceInteractor _superGetVoiceInteractor() {
        return super.getVoiceInteractor();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int _superGetVolumeControlStream() {
        return super.getVolumeControlStream();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Drawable _superGetWallpaper() {
        return super.getWallpaper();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int _superGetWallpaperDesiredMinimumHeight() {
        return super.getWallpaperDesiredMinimumHeight();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int _superGetWallpaperDesiredMinimumWidth() {
        return super.getWallpaperDesiredMinimumWidth();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Window _superGetWindow() {
        return super.getWindow();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public WindowManager _superGetWindowManager() {
        return super.getWindowManager();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superGrantUriPermission(String str, Uri uri, int i16) {
        super.grantUriPermission(str, uri, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superHasWindowFocus() {
        return super.hasWindowFocus();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superInvalidateOptionsMenu() {
        super.invalidateOptionsMenu();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superIsActivityTransitionRunning() {
        return super.isActivityTransitionRunning();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superIsChangingConfigurations() {
        return super.isChangingConfigurations();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superIsChild() {
        return super.isChild();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superIsDestroyed() {
        return super.isDestroyed();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superIsDeviceProtectedStorage() {
        return super.isDeviceProtectedStorage();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superIsFinishing() {
        return super.isFinishing();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superIsImmersive() {
        return super.isImmersive();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superIsInMultiWindowMode() {
        return super.isInMultiWindowMode();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superIsInPictureInPictureMode() {
        return super.isInPictureInPictureMode();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superIsLaunchedFromBubble() {
        return super.isLaunchedFromBubble();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superIsLocalVoiceInteractionSupported() {
        return super.isLocalVoiceInteractionSupported();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superIsRestricted() {
        return super.isRestricted();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superIsTaskRoot() {
        return super.isTaskRoot();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superIsUiContext() {
        return super.isUiContext();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superIsVoiceInteraction() {
        return super.isVoiceInteraction();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superIsVoiceInteractionRoot() {
        return super.isVoiceInteractionRoot();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Cursor _superManagedQuery(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return super.managedQuery(uri, strArr, str, strArr2, str2);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superMoveDatabaseFrom(Context context, String str) {
        return super.moveDatabaseFrom(context, str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superMoveSharedPreferencesFrom(Context context, String str) {
        return super.moveSharedPreferencesFrom(context, str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superMoveTaskToBack(boolean z16) {
        return super.moveTaskToBack(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superNavigateUpTo(Intent intent) {
        return super.navigateUpTo(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superNavigateUpToFromChild(Activity activity, Intent intent) {
        return super.navigateUpToFromChild(activity, intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnActionModeFinished(ActionMode actionMode) {
        super.onActionModeFinished(actionMode);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnActionModeStarted(ActionMode actionMode) {
        super.onActionModeStarted(actionMode);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnActivityReenter(int i16, Intent intent) {
        super.onActivityReenter(i16, intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnApplyThemeResource(Resources.Theme theme, int i16, boolean z16) {
        super.onApplyThemeResource(theme, i16, z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnAttachFragment(Fragment fragment) {
        super.onAttachFragment(fragment);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnBackPressed() {
        super.onBackPressed();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnChildTitleChanged(Activity activity, CharSequence charSequence) {
        super.onChildTitleChanged(activity, charSequence);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnContentChanged() {
        super.onContentChanged();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnContextItemSelected(MenuItem menuItem) {
        return super.onContextItemSelected(menuItem);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnContextMenuClosed(Menu menu) {
        super.onContextMenuClosed(menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnCreate(Bundle bundle, PersistableBundle persistableBundle) {
        super.onCreate(bundle, persistableBundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public CharSequence _superOnCreateDescription() {
        return super.onCreateDescription();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Dialog _superOnCreateDialog(int i16) {
        return super.onCreateDialog(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnCreateNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        super.onCreateNavigateUpTaskStack(taskStackBuilder);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnCreateOptionsMenu(Menu menu) {
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnCreatePanelMenu(int i16, Menu menu) {
        return super.onCreatePanelMenu(i16, menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public View _superOnCreatePanelView(int i16) {
        return super.onCreatePanelView(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnCreateThumbnail(Bitmap bitmap, Canvas canvas) {
        return super.onCreateThumbnail(bitmap, canvas);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public View _superOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return super.onCreateView(view, str, context, attributeSet);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnEnterAnimationComplete() {
        super.onEnterAnimationComplete();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnGenericMotionEvent(MotionEvent motionEvent) {
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnGetDirectActions(CancellationSignal cancellationSignal, Consumer<List<DirectAction>> consumer) {
        super.onGetDirectActions(cancellationSignal, consumer);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnKeyDown(int i16, KeyEvent keyEvent) {
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnKeyLongPress(int i16, KeyEvent keyEvent) {
        return super.onKeyLongPress(i16, keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnKeyMultiple(int i16, int i17, KeyEvent keyEvent) {
        return super.onKeyMultiple(i16, i17, keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnKeyShortcut(int i16, KeyEvent keyEvent) {
        return super.onKeyShortcut(i16, keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnKeyUp(int i16, KeyEvent keyEvent) {
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnLocalVoiceInteractionStarted() {
        super.onLocalVoiceInteractionStarted();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnLocalVoiceInteractionStopped() {
        super.onLocalVoiceInteractionStopped();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnLowMemory() {
        super.onLowMemory();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnMenuOpened(int i16, Menu menu) {
        return super.onMenuOpened(i16, menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnMultiWindowModeChanged(boolean z16, Configuration configuration) {
        super.onMultiWindowModeChanged(z16, configuration);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnNavigateUp() {
        return super.onNavigateUp();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnNavigateUpFromChild(Activity activity) {
        return super.onNavigateUpFromChild(activity);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnOptionsItemSelected(MenuItem menuItem) {
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnOptionsMenuClosed(Menu menu) {
        super.onOptionsMenuClosed(menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnPanelClosed(int i16, Menu menu) {
        super.onPanelClosed(i16, menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnPause() {
        super.onPause();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnPerformDirectAction(String str, Bundle bundle, CancellationSignal cancellationSignal, Consumer<Bundle> consumer) {
        super.onPerformDirectAction(str, bundle, cancellationSignal, consumer);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnPictureInPictureModeChanged(boolean z16, Configuration configuration) {
        super.onPictureInPictureModeChanged(z16, configuration);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnPictureInPictureRequested() {
        return super.onPictureInPictureRequested();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnPointerCaptureChanged(boolean z16) {
        super.onPointerCaptureChanged(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnPostCreate(Bundle bundle, PersistableBundle persistableBundle) {
        super.onPostCreate(bundle, persistableBundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnPostResume() {
        super.onPostResume();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnPrepareDialog(int i16, Dialog dialog) {
        super.onPrepareDialog(i16, dialog);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnPrepareNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        super.onPrepareNavigateUpTaskStack(taskStackBuilder);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnPrepareOptionsMenu(Menu menu) {
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnPreparePanel(int i16, View view, Menu menu) {
        return super.onPreparePanel(i16, view, menu);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnProvideAssistContent(AssistContent assistContent) {
        super.onProvideAssistContent(assistContent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnProvideAssistData(Bundle bundle) {
        super.onProvideAssistData(bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i16) {
        super.onProvideKeyboardShortcuts(list, menu, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Uri _superOnProvideReferrer() {
        return super.onProvideReferrer();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i16, strArr, iArr);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnRestart() {
        super.onRestart();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnRestoreInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super.onRestoreInstanceState(bundle, persistableBundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnResume() {
        super.onResume();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super.onSaveInstanceState(bundle, persistableBundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnSearchRequested() {
        return super.onSearchRequested();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnStart() {
        super.onStart();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnStateNotSaved() {
        super.onStateNotSaved();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnStop() {
        super.onStop();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnTitleChanged(CharSequence charSequence, int i16) {
        super.onTitleChanged(charSequence, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnTopResumedActivityChanged(boolean z16) {
        super.onTopResumedActivityChanged(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnTrackballEvent(MotionEvent motionEvent) {
        return super.onTrackballEvent(motionEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnTrimMemory(int i16) {
        super.onTrimMemory(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnUserInteraction() {
        super.onUserInteraction();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnUserLeaveHint() {
        super.onUserLeaveHint();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnVisibleBehindCanceled() {
        super.onVisibleBehindCanceled();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        super.onWindowAttributesChanged(layoutParams);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public ActionMode _superOnWindowStartingActionMode(ActionMode.Callback callback, int i16) {
        return super.onWindowStartingActionMode(callback, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOpenContextMenu(View view) {
        super.openContextMenu(view);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public FileInputStream _superOpenFileInput(String str) {
        return super.openFileInput(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public FileOutputStream _superOpenFileOutput(String str, int i16) {
        return super.openFileOutput(str, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOpenOptionsMenu() {
        super.openOptionsMenu();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public SQLiteDatabase _superOpenOrCreateDatabase(String str, int i16, SQLiteDatabase.CursorFactory cursorFactory) {
        return super.openOrCreateDatabase(str, i16, cursorFactory);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOverrideActivityTransition(int i16, int i17, int i18, int i19) {
        super.overrideActivityTransition(i16, i17, i18, i19);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOverridePendingTransition(int i16, int i17, int i18) {
        super.overridePendingTransition(i16, i17, i18);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Drawable _superPeekWallpaper() {
        return super.peekWallpaper();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superPostponeEnterTransition() {
        super.postponeEnterTransition();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superRecreate() {
        super.recreate();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superRegisterActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        super.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superRegisterComponentCallbacks(ComponentCallbacks componentCallbacks) {
        super.registerComponentCallbacks(componentCallbacks);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superRegisterDeviceIdChangeListener(Executor executor, IntConsumer intConsumer) {
        super.registerDeviceIdChangeListener(executor, intConsumer);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superRegisterForContextMenu(View view) {
        super.registerForContextMenu(view);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Intent _superRegisterReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i16) {
        return super.registerReceiver(broadcastReceiver, intentFilter, str, handler, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superRegisterScreenCaptureCallback(Executor executor, Activity.ScreenCaptureCallback screenCaptureCallback) {
        super.registerScreenCaptureCallback(executor, screenCaptureCallback);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superReleaseInstance() {
        return super.releaseInstance();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superRemoveDialog(int i16) {
        super.removeDialog(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superRemoveStickyBroadcast(Intent intent) {
        super.removeStickyBroadcast(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superRemoveStickyBroadcastAsUser(Intent intent, UserHandle userHandle) {
        super.removeStickyBroadcastAsUser(intent, userHandle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superReportFullyDrawn() {
        super.reportFullyDrawn();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public DragAndDropPermissions _superRequestDragAndDropPermissions(DragEvent dragEvent) {
        return super.requestDragAndDropPermissions(dragEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superRequestFullscreenMode(int i16, OutcomeReceiver<Void, Throwable> outcomeReceiver) {
        super.requestFullscreenMode(i16, outcomeReceiver);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superRequestPermissions(String[] strArr, int i16) {
        super.requestPermissions(strArr, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superRequestShowKeyboardShortcuts() {
        super.requestShowKeyboardShortcuts();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superRequestVisibleBehind(boolean z16) {
        return super.requestVisibleBehind(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superRequestWindowFeature(int i16) {
        return super.requestWindowFeature(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public <T extends View> T _superRequireViewById(int i16) {
        return (T) super.requireViewById(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superRevokeSelfPermissionOnKill(String str) {
        super.revokeSelfPermissionOnKill(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superRevokeSelfPermissionsOnKill(Collection<String> collection) {
        super.revokeSelfPermissionsOnKill(collection);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superRevokeUriPermission(Uri uri, int i16) {
        super.revokeUriPermission(uri, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superRunOnUiThread(Runnable runnable) {
        super.runOnUiThread(runnable);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSendBroadcast(Intent intent) {
        super.sendBroadcast(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSendBroadcastAsUser(Intent intent, UserHandle userHandle) {
        super.sendBroadcastAsUser(intent, userHandle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSendBroadcastWithMultiplePermissions(Intent intent, String[] strArr) {
        super.sendBroadcastWithMultiplePermissions(intent, strArr);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSendOrderedBroadcast(Intent intent, String str, Bundle bundle, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str2, Bundle bundle2) {
        super.sendOrderedBroadcast(intent, str, bundle, broadcastReceiver, handler, i16, str2, bundle2);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSendOrderedBroadcastAsUser(Intent intent, UserHandle userHandle, String str, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str2, Bundle bundle) {
        super.sendOrderedBroadcastAsUser(intent, userHandle, str, broadcastReceiver, handler, i16, str2, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSendStickyBroadcast(Intent intent) {
        super.sendStickyBroadcast(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSendStickyBroadcastAsUser(Intent intent, UserHandle userHandle) {
        super.sendStickyBroadcastAsUser(intent, userHandle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSendStickyOrderedBroadcast(Intent intent, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str, Bundle bundle) {
        super.sendStickyOrderedBroadcast(intent, broadcastReceiver, handler, i16, str, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSendStickyOrderedBroadcastAsUser(Intent intent, UserHandle userHandle, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str, Bundle bundle) {
        super.sendStickyOrderedBroadcastAsUser(intent, userHandle, broadcastReceiver, handler, i16, str, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetActionBar(Toolbar toolbar) {
        super.setActionBar(toolbar);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetContentTransitionManager(TransitionManager transitionManager) {
        super.setContentTransitionManager(transitionManager);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetContentView(int i16) {
        super.setContentView(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetDefaultKeyMode(int i16) {
        super.setDefaultKeyMode(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetEnterSharedElementCallback(SharedElementCallback sharedElementCallback) {
        super.setEnterSharedElementCallback(sharedElementCallback);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetExitSharedElementCallback(SharedElementCallback sharedElementCallback) {
        super.setExitSharedElementCallback(sharedElementCallback);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetFeatureDrawable(int i16, Drawable drawable) {
        super.setFeatureDrawable(i16, drawable);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetFeatureDrawableAlpha(int i16, int i17) {
        super.setFeatureDrawableAlpha(i16, i17);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetFeatureDrawableResource(int i16, int i17) {
        super.setFeatureDrawableResource(i16, i17);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetFeatureDrawableUri(int i16, Uri uri) {
        super.setFeatureDrawableUri(i16, uri);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetFinishOnTouchOutside(boolean z16) {
        super.setFinishOnTouchOutside(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetImmersive(boolean z16) {
        super.setImmersive(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetInheritShowWhenLocked(boolean z16) {
        super.setInheritShowWhenLocked(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetIntent(Intent intent) {
        super.setIntent(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetLocusContext(LocusId locusId, Bundle bundle) {
        super.setLocusContext(locusId, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetMediaController(MediaController mediaController) {
        super.setMediaController(mediaController);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetPictureInPictureParams(PictureInPictureParams pictureInPictureParams) {
        super.setPictureInPictureParams(pictureInPictureParams);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetProgress(int i16) {
        super.setProgress(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetProgressBarIndeterminate(boolean z16) {
        super.setProgressBarIndeterminate(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetProgressBarIndeterminateVisibility(boolean z16) {
        super.setProgressBarIndeterminateVisibility(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetProgressBarVisibility(boolean z16) {
        super.setProgressBarVisibility(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetRecentsScreenshotEnabled(boolean z16) {
        super.setRecentsScreenshotEnabled(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetRequestedOrientation(int i16) {
        super.setRequestedOrientation(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetResult(int i16) {
        super.setResult(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetSecondaryProgress(int i16) {
        super.setSecondaryProgress(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetShouldDockBigOverlays(boolean z16) {
        super.setShouldDockBigOverlays(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetShowWhenLocked(boolean z16) {
        super.setShowWhenLocked(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetTaskDescription(ActivityManager.TaskDescription taskDescription) {
        super.setTaskDescription(taskDescription);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetTheme(int i16) {
        super.setTheme(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetTitle(int i16) {
        super.setTitle(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetTitleColor(int i16) {
        super.setTitleColor(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superSetTranslucent(boolean z16) {
        return super.setTranslucent(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetTurnScreenOn(boolean z16) {
        super.setTurnScreenOn(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetVisible(boolean z16) {
        super.setVisible(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetVolumeControlStream(int i16) {
        super.setVolumeControlStream(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetVrModeEnabled(boolean z16, ComponentName componentName) throws PackageManager.NameNotFoundException {
        super.setVrModeEnabled(z16, componentName);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetWallpaper(Bitmap bitmap) throws IOException {
        super.setWallpaper(bitmap);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superShouldDockBigOverlays() {
        return super.shouldDockBigOverlays();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superShouldShowRequestPermissionRationale(String str) {
        return super.shouldShowRequestPermissionRationale(str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superShouldUpRecreateTask(Intent intent) {
        return super.shouldUpRecreateTask(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superShowAssist(Bundle bundle) {
        return super.showAssist(bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superShowDialog(int i16, Bundle bundle) {
        return super.showDialog(i16, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superShowLockTaskEscapeMessage() {
        super.showLockTaskEscapeMessage();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public ActionMode _superStartActionMode(ActionMode.Callback callback) {
        return super.startActionMode(callback);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartActivities(Intent[] intentArr) throws ClassNotFoundException {
        super.startActivities(intentArr);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartActivity(Intent intent) {
        super.startActivity(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartActivityForResult(Intent intent, int i16, Bundle bundle) throws ClassNotFoundException {
        super.startActivityForResult(intent, i16, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartActivityFromChild(Activity activity, Intent intent, int i16) {
        super.startActivityFromChild(activity, intent, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartActivityFromFragment(Fragment fragment, Intent intent, int i16, Bundle bundle) {
        super.startActivityFromFragment(fragment, intent, i16, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superStartActivityIfNeeded(Intent intent, int i16, Bundle bundle) {
        return super.startActivityIfNeeded(intent, i16, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public ComponentName _superStartForegroundService(Intent intent) {
        return super.startForegroundService(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superStartInstrumentation(ComponentName componentName, String str, Bundle bundle) {
        return super.startInstrumentation(componentName, str, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartIntentSender(IntentSender intentSender, Intent intent, int i16, int i17, int i18, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSender(intentSender, intent, i16, i17, i18, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartIntentSenderForResult(IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i16, intent, i17, i18, i19, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartIntentSenderFromChild(Activity activity, IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderFromChild(activity, intentSender, i16, intent, i17, i18, i19, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartLocalVoiceInteraction(Bundle bundle) {
        super.startLocalVoiceInteraction(bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartLockTask() {
        super.startLockTask();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartManagingCursor(Cursor cursor) {
        super.startManagingCursor(cursor);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superStartNextMatchingActivity(Intent intent) {
        return super.startNextMatchingActivity(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartPostponedEnterTransition() {
        super.startPostponedEnterTransition();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartSearch(String str, boolean z16, Bundle bundle, boolean z17) {
        super.startSearch(str, z16, bundle, z17);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public ComponentName _superStartService(Intent intent) {
        return super.startService(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStopLocalVoiceInteraction() {
        super.stopLocalVoiceInteraction();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStopLockTask() {
        super.stopLockTask();
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStopManagingCursor(Cursor cursor) {
        super.stopManagingCursor(cursor);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superStopService(Intent intent) {
        return super.stopService(intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superTakeKeyEvents(boolean z16) {
        super.takeKeyEvents(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superTriggerSearch(String str, Bundle bundle) {
        super.triggerSearch(str, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superUnbindService(ServiceConnection serviceConnection) {
        super.unbindService(serviceConnection);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superUnregisterActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        super.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superUnregisterComponentCallbacks(ComponentCallbacks componentCallbacks) {
        super.unregisterComponentCallbacks(componentCallbacks);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superUnregisterDeviceIdChangeListener(IntConsumer intConsumer) {
        super.unregisterDeviceIdChangeListener(intConsumer);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superUnregisterForContextMenu(View view) {
        super.unregisterForContextMenu(view);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superUnregisterReceiver(BroadcastReceiver broadcastReceiver) {
        super.unregisterReceiver(broadcastReceiver);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superUnregisterScreenCaptureCallback(Activity.ScreenCaptureCallback screenCaptureCallback) {
        super.unregisterScreenCaptureCallback(screenCaptureCallback);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superUpdateServiceGroup(ServiceConnection serviceConnection, int i16, int i17) {
        super.updateServiceGroup(serviceConnection, i16, i17);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        _superAttachBaseContext(context);
    }

    @Override // android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.dispatchGenericMotionEvent(motionEvent) : super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.dispatchKeyEvent(keyEvent) : super.dispatchKeyEvent(keyEvent);
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.dispatchKeyShortcutEvent(keyEvent) : super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.dispatchPopulateAccessibilityEvent(accessibilityEvent) : super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.dispatchTouchEvent(motionEvent) : super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.dispatchTrackballEvent(motionEvent) : super.dispatchTrackballEvent(motionEvent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.finish();
        } else {
            super.finish();
        }
    }

    @Override // android.app.Activity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public ComponentName getCallingActivity() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.getCallingActivity() : super.getCallingActivity();
    }

    @Override // android.content.ContextWrapper, android.content.Context, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public ClassLoader getClassLoader() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.getClassLoader() : super.getClassLoader();
    }

    @Override // android.app.Activity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public LayoutInflater getLayoutInflater() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.getLayoutInflater() : super.getLayoutInflater();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.getResources() : super.getResources();
    }

    @Override // android.app.Activity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean isChangingConfigurations() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.isChangingConfigurations() : super.isChangingConfigurations();
    }

    @Override // android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void onActionModeFinished(ActionMode actionMode) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onActionModeFinished(actionMode);
        } else {
            super.onActionModeFinished(actionMode);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void onActionModeStarted(ActionMode actionMode) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onActionModeStarted(actionMode);
        } else {
            super.onActionModeStarted(actionMode);
        }
    }

    @Override // android.app.Activity
    public void onActivityReenter(int i16, Intent intent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onActivityReenter(i16, intent);
        } else {
            super.onActivityReenter(i16, intent);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onActivityResult(i16, i17, intent);
        } else {
            super.onActivityResult(i16, i17, intent);
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper
    public void onApplyThemeResource(Resources.Theme theme, int i16, boolean z16) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onApplyThemeResource(theme, i16, z16);
        } else {
            super.onApplyThemeResource(theme, i16, z16);
        }
    }

    @Override // android.app.Activity
    public void onAttachFragment(Fragment fragment) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onAttachFragment(fragment);
        } else {
            super.onAttachFragment(fragment);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void onAttachedToWindow() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onAttachedToWindow();
        } else {
            super.onAttachedToWindow();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onBackPressed();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    public void onChildTitleChanged(Activity activity, CharSequence charSequence) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onChildTitleChanged(activity, charSequence);
        } else {
            super.onChildTitleChanged(activity, charSequence);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onConfigurationChanged(configuration);
        } else {
            super.onConfigurationChanged(configuration);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onContentChanged();
        } else {
            super.onContentChanged();
        }
    }

    @Override // android.app.Activity
    public boolean onContextItemSelected(MenuItem menuItem) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onContextItemSelected(menuItem) : super.onContextItemSelected(menuItem);
    }

    @Override // android.app.Activity
    public void onContextMenuClosed(Menu menu) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onContextMenuClosed(menu);
        } else {
            super.onContextMenuClosed(menu);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle, PersistableBundle persistableBundle) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onCreate(bundle, persistableBundle);
        } else {
            super.onCreate(bundle, persistableBundle);
        }
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        }
    }

    @Override // android.app.Activity
    public CharSequence onCreateDescription() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onCreateDescription() : super.onCreateDescription();
    }

    @Override // android.app.Activity
    public Dialog onCreateDialog(int i16) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onCreateDialog(i16) : super.onCreateDialog(i16);
    }

    @Override // android.app.Activity
    public void onCreateNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onCreateNavigateUpTaskStack(taskStackBuilder);
        } else {
            super.onCreateNavigateUpTaskStack(taskStackBuilder);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onCreateOptionsMenu(menu) : super.onCreateOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i16, Menu menu) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onCreatePanelMenu(i16, menu) : super.onCreatePanelMenu(i16, menu);
    }

    @Override // android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public View onCreatePanelView(int i16) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onCreatePanelView(i16) : super.onCreatePanelView(i16);
    }

    @Override // android.app.Activity
    public boolean onCreateThumbnail(Bitmap bitmap, Canvas canvas) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onCreateThumbnail(bitmap, canvas) : super.onCreateThumbnail(bitmap, canvas);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onCreateView(view, str, context, attributeSet) : super.onCreateView(view, str, context, attributeSet);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onDestroy();
        } else {
            super.onDestroy();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void onDetachedFromWindow() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onDetachedFromWindow();
        } else {
            super.onDetachedFromWindow();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onEnterAnimationComplete() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onEnterAnimationComplete();
        } else {
            super.onEnterAnimationComplete();
        }
    }

    @Override // android.app.Activity
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onGenericMotionEvent(motionEvent) : super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void onGetDirectActions(CancellationSignal cancellationSignal, Consumer<List<DirectAction>> consumer) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onGetDirectActions(cancellationSignal, consumer);
        } else {
            super.onGetDirectActions(cancellationSignal, consumer);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onKeyDown(i16, keyEvent) : super.onKeyDown(i16, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i16, KeyEvent keyEvent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onKeyLongPress(i16, keyEvent) : super.onKeyLongPress(i16, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyMultiple(int i16, int i17, KeyEvent keyEvent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onKeyMultiple(i16, i17, keyEvent) : super.onKeyMultiple(i16, i17, keyEvent);
    }

    @Override // android.app.Activity
    public boolean onKeyShortcut(int i16, KeyEvent keyEvent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onKeyShortcut(i16, keyEvent) : super.onKeyShortcut(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onKeyUp(i16, keyEvent) : super.onKeyUp(i16, keyEvent);
    }

    @Override // android.app.Activity
    public void onLocalVoiceInteractionStarted() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onLocalVoiceInteractionStarted();
        } else {
            super.onLocalVoiceInteractionStarted();
        }
    }

    @Override // android.app.Activity
    public void onLocalVoiceInteractionStopped() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onLocalVoiceInteractionStopped();
        } else {
            super.onLocalVoiceInteractionStopped();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onLowMemory();
        } else {
            super.onLowMemory();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i16, Menu menu) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onMenuOpened(i16, menu) : super.onMenuOpened(i16, menu);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z16, Configuration configuration) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onMultiWindowModeChanged(z16, configuration);
        } else {
            super.onMultiWindowModeChanged(z16, configuration);
        }
    }

    @Override // android.app.Activity
    public boolean onNavigateUp() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onNavigateUp() : super.onNavigateUp();
    }

    @Override // android.app.Activity
    public boolean onNavigateUpFromChild(Activity activity) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onNavigateUpFromChild(activity) : super.onNavigateUpFromChild(activity);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onNewIntent(intent);
        } else {
            super.onNewIntent(intent);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onOptionsItemSelected(menuItem) : super.onOptionsItemSelected(menuItem);
    }

    @Override // android.app.Activity
    public void onOptionsMenuClosed(Menu menu) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onOptionsMenuClosed(menu);
        } else {
            super.onOptionsMenuClosed(menu);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i16, Menu menu) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onPanelClosed(i16, menu);
        } else {
            super.onPanelClosed(i16, menu);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onPause();
        } else {
            super.onPause();
        }
    }

    @Override // android.app.Activity
    public void onPerformDirectAction(String str, Bundle bundle, CancellationSignal cancellationSignal, Consumer<Bundle> consumer) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onPerformDirectAction(str, bundle, cancellationSignal, consumer);
        } else {
            super.onPerformDirectAction(str, bundle, cancellationSignal, consumer);
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z16, Configuration configuration) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onPictureInPictureModeChanged(z16, configuration);
        } else {
            super.onPictureInPictureModeChanged(z16, configuration);
        }
    }

    @Override // android.app.Activity
    public boolean onPictureInPictureRequested() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onPictureInPictureRequested() : super.onPictureInPictureRequested();
    }

    @Override // android.app.Activity
    public void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        } else {
            super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        }
    }

    @Override // android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void onPointerCaptureChanged(boolean z16) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onPointerCaptureChanged(z16);
        } else {
            super.onPointerCaptureChanged(z16);
        }
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle, PersistableBundle persistableBundle) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onPostCreate(bundle, persistableBundle);
        } else {
            super.onPostCreate(bundle, persistableBundle);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPostResume() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onPostResume();
        } else {
            super.onPostResume();
        }
    }

    @Override // android.app.Activity
    public void onPrepareDialog(int i16, Dialog dialog) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onPrepareDialog(i16, dialog);
        } else {
            super.onPrepareDialog(i16, dialog);
        }
    }

    @Override // android.app.Activity
    public void onPrepareNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onPrepareNavigateUpTaskStack(taskStackBuilder);
        } else {
            super.onPrepareNavigateUpTaskStack(taskStackBuilder);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onPrepareOptionsMenu(menu) : super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i16, View view, Menu menu) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onPreparePanel(i16, view, menu) : super.onPreparePanel(i16, view, menu);
    }

    @Override // android.app.Activity
    public void onProvideAssistContent(AssistContent assistContent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onProvideAssistContent(assistContent);
        } else {
            super.onProvideAssistContent(assistContent);
        }
    }

    @Override // android.app.Activity
    public void onProvideAssistData(Bundle bundle) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onProvideAssistData(bundle);
        } else {
            super.onProvideAssistData(bundle);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i16) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onProvideKeyboardShortcuts(list, menu, i16);
        } else {
            super.onProvideKeyboardShortcuts(list, menu, i16);
        }
    }

    @Override // android.app.Activity
    public Uri onProvideReferrer() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onProvideReferrer() : super.onProvideReferrer();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onRequestPermissionsResult(i16, strArr, iArr);
        } else {
            super.onRequestPermissionsResult(i16, strArr, iArr);
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onRestart();
        } else {
            super.onRestart();
        }
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onRestoreInstanceState(bundle, persistableBundle);
        } else {
            super.onRestoreInstanceState(bundle, persistableBundle);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onResume();
        } else {
            super.onResume();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onSaveInstanceState(bundle, persistableBundle);
        } else {
            super.onSaveInstanceState(bundle, persistableBundle);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean onSearchRequested() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onSearchRequested() : super.onSearchRequested();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onStart();
        } else {
            super.onStart();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStateNotSaved() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onStateNotSaved();
        } else {
            super.onStateNotSaved();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onStop();
        } else {
            super.onStop();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i16) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onTitleChanged(charSequence, i16);
        } else {
            super.onTitleChanged(charSequence, i16);
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, android.app.Activity
    public void onTopResumedActivityChanged(boolean z16) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onTopResumedActivityChanged(z16);
        } else {
            super.onTopResumedActivityChanged(z16);
        }
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onTouchEvent(motionEvent) : super.onTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onTrackballEvent(motionEvent) : super.onTrackballEvent(motionEvent);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i16) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onTrimMemory(i16);
        } else {
            super.onTrimMemory(i16);
        }
    }

    @Override // android.app.Activity
    public void onUserInteraction() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onUserInteraction();
        } else {
            super.onUserInteraction();
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onUserLeaveHint() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onUserLeaveHint();
        } else {
            super.onUserLeaveHint();
        }
    }

    @Override // android.app.Activity
    public void onVisibleBehindCanceled() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onVisibleBehindCanceled();
        } else {
            super.onVisibleBehindCanceled();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onWindowAttributesChanged(layoutParams);
        } else {
            super.onWindowAttributesChanged(layoutParams);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onWindowFocusChanged(z16);
        } else {
            super.onWindowFocusChanged(z16);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i16) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        return generatedHostActivityDelegate != null ? generatedHostActivityDelegate.onWindowStartingActionMode(callback, i16) : super.onWindowStartingActionMode(callback, i16);
    }

    @Override // android.app.Activity, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void recreate() {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.recreate();
        } else {
            super.recreate();
        }
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superBindIsolatedService(Intent intent, Context.BindServiceFlags bindServiceFlags, String str, Executor executor, ServiceConnection serviceConnection) {
        return super.bindIsolatedService(intent, bindServiceFlags, str, executor, serviceConnection);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superBindService(Intent intent, Context.BindServiceFlags bindServiceFlags, Executor executor, ServiceConnection serviceConnection) {
        return super.bindService(intent, bindServiceFlags, executor, serviceConnection);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superBindServiceAsUser(Intent intent, ServiceConnection serviceConnection, int i16, UserHandle userHandle) {
        return super.bindServiceAsUser(intent, serviceConnection, i16, userHandle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public int _superCheckUriPermission(Uri uri, String str, String str2, int i16, int i17, int i18) {
        return super.checkUriPermission(uri, str, str2, i16, i17, i18);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Context _superCreateWindowContext(Display display, int i16, Bundle bundle) {
        return super.createWindowContext(display, i16, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superEnforceUriPermission(Uri uri, int i16, int i17, int i18, String str) {
        super.enforceUriPermission(uri, i16, i17, i18, str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superEnterPictureInPictureMode(PictureInPictureParams pictureInPictureParams) {
        return super.enterPictureInPictureMode(pictureInPictureParams);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Dialog _superOnCreateDialog(int i16, Bundle bundle) {
        return super.onCreateDialog(i16, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public View _superOnCreateView(String str, Context context, AttributeSet attributeSet) {
        return super.onCreateView(str, context, attributeSet);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnMultiWindowModeChanged(boolean z16) {
        super.onMultiWindowModeChanged(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnPictureInPictureModeChanged(boolean z16) {
        super.onPictureInPictureModeChanged(z16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnPrepareDialog(int i16, Dialog dialog, Bundle bundle) {
        super.onPrepareDialog(i16, dialog, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOnSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superOnSearchRequested(SearchEvent searchEvent) {
        return super.onSearchRequested(searchEvent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public ActionMode _superOnWindowStartingActionMode(ActionMode.Callback callback) {
        return super.onWindowStartingActionMode(callback);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public SQLiteDatabase _superOpenOrCreateDatabase(String str, int i16, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        return super.openOrCreateDatabase(str, i16, cursorFactory, databaseErrorHandler);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOverrideActivityTransition(int i16, int i17, int i18) {
        super.overrideActivityTransition(i16, i17, i18);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superOverridePendingTransition(int i16, int i17) {
        super.overridePendingTransition(i16, i17);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Intent _superRegisterReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return super.registerReceiver(broadcastReceiver, intentFilter);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superRevokeUriPermission(String str, Uri uri, int i16) {
        super.revokeUriPermission(str, uri, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSendBroadcast(Intent intent, String str) {
        super.sendBroadcast(intent, str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSendBroadcastAsUser(Intent intent, UserHandle userHandle, String str) {
        super.sendBroadcastAsUser(intent, userHandle, str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSendOrderedBroadcast(Intent intent, String str, String str2, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str3, Bundle bundle) {
        super.sendOrderedBroadcast(intent, str, str2, broadcastReceiver, handler, i16, str3, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSendStickyBroadcast(Intent intent, Bundle bundle) {
        super.sendStickyBroadcast(intent, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetContentView(View view) {
        super.setContentView(view);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetResult(int i16, Intent intent) {
        super.setResult(i16, intent);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetTheme(Resources.Theme theme) {
        super.setTheme(theme);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetWallpaper(InputStream inputStream) throws IOException {
        super.setWallpaper(inputStream);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superShowDialog(int i16) {
        super.showDialog(i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public ActionMode _superStartActionMode(ActionMode.Callback callback, int i16) {
        return super.startActionMode(callback, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartActivities(Intent[] intentArr, Bundle bundle) throws ClassNotFoundException {
        super.startActivities(intentArr, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartActivity(Intent intent, Bundle bundle) throws ClassNotFoundException {
        super.startActivity(intent, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartActivityForResult(Intent intent, int i16) throws ClassNotFoundException {
        super.startActivityForResult(intent, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartActivityFromChild(Activity activity, Intent intent, int i16, Bundle bundle) {
        super.startActivityFromChild(activity, intent, i16, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartActivityFromFragment(Fragment fragment, Intent intent, int i16) {
        super.startActivityFromFragment(fragment, intent, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superStartActivityIfNeeded(Intent intent, int i16) {
        return super.startActivityIfNeeded(intent, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartIntentSender(IntentSender intentSender, Intent intent, int i16, int i17, int i18) throws IntentSender.SendIntentException {
        super.startIntentSender(intentSender, intent, i16, i17, i18);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartIntentSenderForResult(IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i16, intent, i17, i18, i19);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superStartIntentSenderFromChild(Activity activity, IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19) throws IntentSender.SendIntentException {
        super.startIntentSenderFromChild(activity, intentSender, i16, intent, i17, i18, i19);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superStartNextMatchingActivity(Intent intent, Bundle bundle) {
        return super.startNextMatchingActivity(intent, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superBindService(Intent intent, int i16, Executor executor, ServiceConnection serviceConnection) {
        return super.bindService(intent, i16, executor, serviceConnection);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Intent _superRegisterReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        return super.registerReceiver(broadcastReceiver, intentFilter, str, handler);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSendBroadcast(Intent intent, String str, Bundle bundle) {
        super.sendBroadcast(intent, str, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSendOrderedBroadcast(Intent intent, String str) {
        super.sendOrderedBroadcast(intent, str);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSetContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean _superBindService(Intent intent, ServiceConnection serviceConnection, Context.BindServiceFlags bindServiceFlags) {
        return super.bindService(intent, serviceConnection, bindServiceFlags);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public Intent _superRegisterReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i16) {
        return super.registerReceiver(broadcastReceiver, intentFilter, i16);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSendOrderedBroadcast(Intent intent, int i16, String str, String str2, BroadcastReceiver broadcastReceiver, Handler handler, String str3, Bundle bundle, Bundle bundle2) {
        super.sendOrderedBroadcast(intent, i16, str, str2, broadcastReceiver, handler, str3, bundle, bundle2);
    }

    @Override // com.tencent.shadow.core.runtime.container.PluginContainerActivityParent, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onCreate(bundle);
        } else {
            super.onCreate(bundle);
        }
    }

    @Override // android.app.Activity
    public Dialog onCreateDialog(int i16, Bundle bundle) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            return generatedHostActivityDelegate.onCreateDialog(i16, bundle);
        }
        return super.onCreateDialog(i16, bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            return generatedHostActivityDelegate.onCreateView(str, context, attributeSet);
        }
        return super.onCreateView(str, context, attributeSet);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onMultiWindowModeChanged(boolean z16) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onMultiWindowModeChanged(z16);
        } else {
            super.onMultiWindowModeChanged(z16);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPictureInPictureModeChanged(boolean z16) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onPictureInPictureModeChanged(z16);
        } else {
            super.onPictureInPictureModeChanged(z16);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onPostCreate(bundle);
        } else {
            super.onPostCreate(bundle);
        }
    }

    @Override // android.app.Activity
    public void onPrepareDialog(int i16, Dialog dialog, Bundle bundle) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onPrepareDialog(i16, dialog, bundle);
        } else {
            super.onPrepareDialog(i16, dialog, bundle);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onRestoreInstanceState(bundle);
        } else {
            super.onRestoreInstanceState(bundle);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            generatedHostActivityDelegate.onSaveInstanceState(bundle);
        } else {
            super.onSaveInstanceState(bundle);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public boolean onSearchRequested(SearchEvent searchEvent) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            return generatedHostActivityDelegate.onSearchRequested(searchEvent);
        }
        return super.onSearchRequested(searchEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback, com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        GeneratedHostActivityDelegate generatedHostActivityDelegate = this.hostActivityDelegate;
        if (generatedHostActivityDelegate != null) {
            return generatedHostActivityDelegate.onWindowStartingActionMode(callback);
        }
        return super.onWindowStartingActionMode(callback);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSendOrderedBroadcast(Intent intent, String str, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str2, Bundle bundle) {
        super.sendOrderedBroadcast(intent, str, broadcastReceiver, handler, i16, str2, bundle);
    }

    @Override // com.tencent.shadow.core.runtime.container.GeneratedHostActivityDelegator
    public void _superSendOrderedBroadcast(Intent intent, String str, Bundle bundle) {
        super.sendOrderedBroadcast(intent, str, bundle);
    }
}
