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
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes14.dex */
public interface GeneratedHostActivityDelegator {
    void _superAddContentView(View view, ViewGroup.LayoutParams layoutParams);

    void _superApplyOverrideConfiguration(Configuration configuration);

    void _superAttachBaseContext(Context context);

    boolean _superBindIsolatedService(Intent intent, int i16, String str, Executor executor, ServiceConnection serviceConnection);

    boolean _superBindIsolatedService(Intent intent, Context.BindServiceFlags bindServiceFlags, String str, Executor executor, ServiceConnection serviceConnection);

    boolean _superBindService(Intent intent, int i16, Executor executor, ServiceConnection serviceConnection);

    boolean _superBindService(Intent intent, Context.BindServiceFlags bindServiceFlags, Executor executor, ServiceConnection serviceConnection);

    boolean _superBindService(Intent intent, ServiceConnection serviceConnection, int i16);

    boolean _superBindService(Intent intent, ServiceConnection serviceConnection, Context.BindServiceFlags bindServiceFlags);

    boolean _superBindServiceAsUser(Intent intent, ServiceConnection serviceConnection, int i16, UserHandle userHandle);

    boolean _superBindServiceAsUser(Intent intent, ServiceConnection serviceConnection, Context.BindServiceFlags bindServiceFlags, UserHandle userHandle);

    int _superCheckCallingOrSelfPermission(String str);

    int _superCheckCallingOrSelfUriPermission(Uri uri, int i16);

    int[] _superCheckCallingOrSelfUriPermissions(List<Uri> list, int i16);

    int _superCheckCallingPermission(String str);

    int _superCheckCallingUriPermission(Uri uri, int i16);

    int[] _superCheckCallingUriPermissions(List<Uri> list, int i16);

    int _superCheckPermission(String str, int i16, int i17);

    int _superCheckSelfPermission(String str);

    int _superCheckUriPermission(Uri uri, int i16, int i17, int i18);

    int _superCheckUriPermission(Uri uri, String str, String str2, int i16, int i17, int i18);

    int[] _superCheckUriPermissions(List<Uri> list, int i16, int i17, int i18);

    void _superClearOverrideActivityTransition(int i16);

    void _superClearWallpaper();

    void _superCloseContextMenu();

    void _superCloseOptionsMenu();

    Context _superCreateAttributionContext(String str);

    Context _superCreateConfigurationContext(Configuration configuration);

    Context _superCreateContext(ContextParams contextParams);

    Context _superCreateContextForSplit(String str);

    Context _superCreateDeviceContext(int i16);

    Context _superCreateDeviceProtectedStorageContext();

    Context _superCreateDisplayContext(Display display);

    Context _superCreatePackageContext(String str, int i16);

    PendingIntent _superCreatePendingResult(int i16, Intent intent, int i17);

    Context _superCreateWindowContext(int i16, Bundle bundle);

    Context _superCreateWindowContext(Display display, int i16, Bundle bundle);

    String[] _superDatabaseList();

    boolean _superDeleteDatabase(String str);

    boolean _superDeleteFile(String str);

    boolean _superDeleteSharedPreferences(String str);

    void _superDismissDialog(int i16);

    void _superDismissKeyboardShortcutsHelper();

    boolean _superDispatchGenericMotionEvent(MotionEvent motionEvent);

    boolean _superDispatchKeyEvent(KeyEvent keyEvent);

    boolean _superDispatchKeyShortcutEvent(KeyEvent keyEvent);

    boolean _superDispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent);

    boolean _superDispatchTouchEvent(MotionEvent motionEvent);

    boolean _superDispatchTrackballEvent(MotionEvent motionEvent);

    void _superDump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    void _superEnforceCallingOrSelfPermission(String str, String str2);

    void _superEnforceCallingOrSelfUriPermission(Uri uri, int i16, String str);

    void _superEnforceCallingPermission(String str, String str2);

    void _superEnforceCallingUriPermission(Uri uri, int i16, String str);

    void _superEnforcePermission(String str, int i16, int i17, String str2);

    void _superEnforceUriPermission(Uri uri, int i16, int i17, int i18, String str);

    void _superEnforceUriPermission(Uri uri, String str, String str2, int i16, int i17, int i18, String str3);

    void _superEnterPictureInPictureMode();

    boolean _superEnterPictureInPictureMode(PictureInPictureParams pictureInPictureParams);

    String[] _superFileList();

    <T extends View> T _superFindViewById(int i16);

    void _superFinish();

    void _superFinishActivity(int i16);

    void _superFinishActivityFromChild(Activity activity, int i16);

    void _superFinishAffinity();

    void _superFinishAfterTransition();

    void _superFinishAndRemoveTask();

    void _superFinishFromChild(Activity activity);

    ActionBar _superGetActionBar();

    Application _superGetApplication();

    Context _superGetApplicationContext();

    ApplicationInfo _superGetApplicationInfo();

    AssetManager _superGetAssets();

    AttributionSource _superGetAttributionSource();

    String _superGetAttributionTag();

    Context _superGetBaseContext();

    File _superGetCacheDir();

    ComponentName _superGetCallingActivity();

    String _superGetCallingPackage();

    int _superGetChangingConfigurations();

    ClassLoader _superGetClassLoader();

    File _superGetCodeCacheDir();

    ComponentName _superGetComponentName();

    ContentResolver _superGetContentResolver();

    Scene _superGetContentScene();

    TransitionManager _superGetContentTransitionManager();

    View _superGetCurrentFocus();

    File _superGetDataDir();

    File _superGetDatabasePath(String str);

    int _superGetDeviceId();

    File _superGetDir(String str, int i16);

    Display _superGetDisplay();

    File _superGetExternalCacheDir();

    File[] _superGetExternalCacheDirs();

    File _superGetExternalFilesDir(String str);

    File[] _superGetExternalFilesDirs(String str);

    File[] _superGetExternalMediaDirs();

    File _superGetFileStreamPath(String str);

    File _superGetFilesDir();

    FragmentManager _superGetFragmentManager();

    Intent _superGetIntent();

    Object _superGetLastNonConfigurationInstance();

    String _superGetLaunchedFromPackage();

    int _superGetLaunchedFromUid();

    LayoutInflater _superGetLayoutInflater();

    LoaderManager _superGetLoaderManager();

    String _superGetLocalClassName();

    Executor _superGetMainExecutor();

    Looper _superGetMainLooper();

    int _superGetMaxNumPictureInPictureActions();

    MediaController _superGetMediaController();

    MenuInflater _superGetMenuInflater();

    File _superGetNoBackupFilesDir();

    File _superGetObbDir();

    File[] _superGetObbDirs();

    OnBackInvokedDispatcher _superGetOnBackInvokedDispatcher();

    String _superGetOpPackageName();

    String _superGetPackageCodePath();

    PackageManager _superGetPackageManager();

    String _superGetPackageName();

    String _superGetPackageResourcePath();

    ContextParams _superGetParams();

    Activity _superGetParent();

    Intent _superGetParentActivityIntent();

    SharedPreferences _superGetPreferences(int i16);

    Uri _superGetReferrer();

    int _superGetRequestedOrientation();

    Resources _superGetResources();

    SearchEvent _superGetSearchEvent();

    SharedPreferences _superGetSharedPreferences(String str, int i16);

    SplashScreen _superGetSplashScreen();

    Object _superGetSystemService(String str);

    String _superGetSystemServiceName(Class<?> cls);

    int _superGetTaskId();

    Resources.Theme _superGetTheme();

    CharSequence _superGetTitle();

    int _superGetTitleColor();

    VoiceInteractor _superGetVoiceInteractor();

    int _superGetVolumeControlStream();

    Drawable _superGetWallpaper();

    int _superGetWallpaperDesiredMinimumHeight();

    int _superGetWallpaperDesiredMinimumWidth();

    Window _superGetWindow();

    WindowManager _superGetWindowManager();

    void _superGrantUriPermission(String str, Uri uri, int i16);

    boolean _superHasWindowFocus();

    void _superInvalidateOptionsMenu();

    boolean _superIsActivityTransitionRunning();

    boolean _superIsChangingConfigurations();

    boolean _superIsChild();

    boolean _superIsDestroyed();

    boolean _superIsDeviceProtectedStorage();

    boolean _superIsFinishing();

    boolean _superIsImmersive();

    boolean _superIsInMultiWindowMode();

    boolean _superIsInPictureInPictureMode();

    boolean _superIsLaunchedFromBubble();

    boolean _superIsLocalVoiceInteractionSupported();

    boolean _superIsRestricted();

    boolean _superIsTaskRoot();

    boolean _superIsUiContext();

    boolean _superIsVoiceInteraction();

    boolean _superIsVoiceInteractionRoot();

    Cursor _superManagedQuery(Uri uri, String[] strArr, String str, String[] strArr2, String str2);

    boolean _superMoveDatabaseFrom(Context context, String str);

    boolean _superMoveSharedPreferencesFrom(Context context, String str);

    boolean _superMoveTaskToBack(boolean z16);

    boolean _superNavigateUpTo(Intent intent);

    boolean _superNavigateUpToFromChild(Activity activity, Intent intent);

    void _superOnActionModeFinished(ActionMode actionMode);

    void _superOnActionModeStarted(ActionMode actionMode);

    void _superOnActivityReenter(int i16, Intent intent);

    void _superOnActivityResult(int i16, int i17, Intent intent);

    void _superOnApplyThemeResource(Resources.Theme theme, int i16, boolean z16);

    void _superOnAttachFragment(Fragment fragment);

    void _superOnAttachedToWindow();

    void _superOnBackPressed();

    void _superOnChildTitleChanged(Activity activity, CharSequence charSequence);

    void _superOnConfigurationChanged(Configuration configuration);

    void _superOnContentChanged();

    boolean _superOnContextItemSelected(MenuItem menuItem);

    void _superOnContextMenuClosed(Menu menu);

    void _superOnCreate(Bundle bundle);

    void _superOnCreate(Bundle bundle, PersistableBundle persistableBundle);

    void _superOnCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo);

    CharSequence _superOnCreateDescription();

    Dialog _superOnCreateDialog(int i16);

    Dialog _superOnCreateDialog(int i16, Bundle bundle);

    void _superOnCreateNavigateUpTaskStack(TaskStackBuilder taskStackBuilder);

    boolean _superOnCreateOptionsMenu(Menu menu);

    boolean _superOnCreatePanelMenu(int i16, Menu menu);

    View _superOnCreatePanelView(int i16);

    boolean _superOnCreateThumbnail(Bitmap bitmap, Canvas canvas);

    View _superOnCreateView(View view, String str, Context context, AttributeSet attributeSet);

    View _superOnCreateView(String str, Context context, AttributeSet attributeSet);

    void _superOnDestroy();

    void _superOnDetachedFromWindow();

    void _superOnEnterAnimationComplete();

    boolean _superOnGenericMotionEvent(MotionEvent motionEvent);

    void _superOnGetDirectActions(CancellationSignal cancellationSignal, Consumer<List<DirectAction>> consumer);

    boolean _superOnKeyDown(int i16, KeyEvent keyEvent);

    boolean _superOnKeyLongPress(int i16, KeyEvent keyEvent);

    boolean _superOnKeyMultiple(int i16, int i17, KeyEvent keyEvent);

    boolean _superOnKeyShortcut(int i16, KeyEvent keyEvent);

    boolean _superOnKeyUp(int i16, KeyEvent keyEvent);

    void _superOnLocalVoiceInteractionStarted();

    void _superOnLocalVoiceInteractionStopped();

    void _superOnLowMemory();

    boolean _superOnMenuOpened(int i16, Menu menu);

    void _superOnMultiWindowModeChanged(boolean z16);

    void _superOnMultiWindowModeChanged(boolean z16, Configuration configuration);

    boolean _superOnNavigateUp();

    boolean _superOnNavigateUpFromChild(Activity activity);

    void _superOnNewIntent(Intent intent);

    boolean _superOnOptionsItemSelected(MenuItem menuItem);

    void _superOnOptionsMenuClosed(Menu menu);

    void _superOnPanelClosed(int i16, Menu menu);

    void _superOnPause();

    void _superOnPerformDirectAction(String str, Bundle bundle, CancellationSignal cancellationSignal, Consumer<Bundle> consumer);

    void _superOnPictureInPictureModeChanged(boolean z16);

    void _superOnPictureInPictureModeChanged(boolean z16, Configuration configuration);

    boolean _superOnPictureInPictureRequested();

    void _superOnPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState);

    void _superOnPointerCaptureChanged(boolean z16);

    void _superOnPostCreate(Bundle bundle);

    void _superOnPostCreate(Bundle bundle, PersistableBundle persistableBundle);

    void _superOnPostResume();

    void _superOnPrepareDialog(int i16, Dialog dialog);

    void _superOnPrepareDialog(int i16, Dialog dialog, Bundle bundle);

    void _superOnPrepareNavigateUpTaskStack(TaskStackBuilder taskStackBuilder);

    boolean _superOnPrepareOptionsMenu(Menu menu);

    boolean _superOnPreparePanel(int i16, View view, Menu menu);

    void _superOnProvideAssistContent(AssistContent assistContent);

    void _superOnProvideAssistData(Bundle bundle);

    void _superOnProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i16);

    Uri _superOnProvideReferrer();

    void _superOnRequestPermissionsResult(int i16, String[] strArr, int[] iArr);

    void _superOnRestart();

    void _superOnRestoreInstanceState(Bundle bundle);

    void _superOnRestoreInstanceState(Bundle bundle, PersistableBundle persistableBundle);

    void _superOnResume();

    void _superOnSaveInstanceState(Bundle bundle);

    void _superOnSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle);

    boolean _superOnSearchRequested();

    boolean _superOnSearchRequested(SearchEvent searchEvent);

    void _superOnStart();

    void _superOnStateNotSaved();

    void _superOnStop();

    void _superOnTitleChanged(CharSequence charSequence, int i16);

    void _superOnTopResumedActivityChanged(boolean z16);

    boolean _superOnTouchEvent(MotionEvent motionEvent);

    boolean _superOnTrackballEvent(MotionEvent motionEvent);

    void _superOnTrimMemory(int i16);

    void _superOnUserInteraction();

    void _superOnUserLeaveHint();

    void _superOnVisibleBehindCanceled();

    void _superOnWindowAttributesChanged(WindowManager.LayoutParams layoutParams);

    void _superOnWindowFocusChanged(boolean z16);

    ActionMode _superOnWindowStartingActionMode(ActionMode.Callback callback);

    ActionMode _superOnWindowStartingActionMode(ActionMode.Callback callback, int i16);

    void _superOpenContextMenu(View view);

    FileInputStream _superOpenFileInput(String str);

    FileOutputStream _superOpenFileOutput(String str, int i16);

    void _superOpenOptionsMenu();

    SQLiteDatabase _superOpenOrCreateDatabase(String str, int i16, SQLiteDatabase.CursorFactory cursorFactory);

    SQLiteDatabase _superOpenOrCreateDatabase(String str, int i16, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler);

    void _superOverrideActivityTransition(int i16, int i17, int i18);

    void _superOverrideActivityTransition(int i16, int i17, int i18, int i19);

    void _superOverridePendingTransition(int i16, int i17);

    void _superOverridePendingTransition(int i16, int i17, int i18);

    Drawable _superPeekWallpaper();

    void _superPostponeEnterTransition();

    void _superRecreate();

    void _superRegisterActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks);

    void _superRegisterComponentCallbacks(ComponentCallbacks componentCallbacks);

    void _superRegisterDeviceIdChangeListener(Executor executor, IntConsumer intConsumer);

    void _superRegisterForContextMenu(View view);

    Intent _superRegisterReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter);

    Intent _superRegisterReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i16);

    Intent _superRegisterReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler);

    Intent _superRegisterReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i16);

    void _superRegisterScreenCaptureCallback(Executor executor, Activity.ScreenCaptureCallback screenCaptureCallback);

    boolean _superReleaseInstance();

    void _superRemoveDialog(int i16);

    void _superRemoveStickyBroadcast(Intent intent);

    void _superRemoveStickyBroadcastAsUser(Intent intent, UserHandle userHandle);

    void _superReportFullyDrawn();

    DragAndDropPermissions _superRequestDragAndDropPermissions(DragEvent dragEvent);

    void _superRequestFullscreenMode(int i16, OutcomeReceiver<Void, Throwable> outcomeReceiver);

    void _superRequestPermissions(String[] strArr, int i16);

    void _superRequestShowKeyboardShortcuts();

    boolean _superRequestVisibleBehind(boolean z16);

    boolean _superRequestWindowFeature(int i16);

    <T extends View> T _superRequireViewById(int i16);

    void _superRevokeSelfPermissionOnKill(String str);

    void _superRevokeSelfPermissionsOnKill(Collection<String> collection);

    void _superRevokeUriPermission(Uri uri, int i16);

    void _superRevokeUriPermission(String str, Uri uri, int i16);

    void _superRunOnUiThread(Runnable runnable);

    void _superSendBroadcast(Intent intent);

    void _superSendBroadcast(Intent intent, String str);

    void _superSendBroadcast(Intent intent, String str, Bundle bundle);

    void _superSendBroadcastAsUser(Intent intent, UserHandle userHandle);

    void _superSendBroadcastAsUser(Intent intent, UserHandle userHandle, String str);

    void _superSendBroadcastWithMultiplePermissions(Intent intent, String[] strArr);

    void _superSendOrderedBroadcast(Intent intent, int i16, String str, String str2, BroadcastReceiver broadcastReceiver, Handler handler, String str3, Bundle bundle, Bundle bundle2);

    void _superSendOrderedBroadcast(Intent intent, String str);

    void _superSendOrderedBroadcast(Intent intent, String str, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str2, Bundle bundle);

    void _superSendOrderedBroadcast(Intent intent, String str, Bundle bundle);

    void _superSendOrderedBroadcast(Intent intent, String str, Bundle bundle, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str2, Bundle bundle2);

    void _superSendOrderedBroadcast(Intent intent, String str, String str2, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str3, Bundle bundle);

    void _superSendOrderedBroadcastAsUser(Intent intent, UserHandle userHandle, String str, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str2, Bundle bundle);

    void _superSendStickyBroadcast(Intent intent);

    void _superSendStickyBroadcast(Intent intent, Bundle bundle);

    void _superSendStickyBroadcastAsUser(Intent intent, UserHandle userHandle);

    void _superSendStickyOrderedBroadcast(Intent intent, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str, Bundle bundle);

    void _superSendStickyOrderedBroadcastAsUser(Intent intent, UserHandle userHandle, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str, Bundle bundle);

    void _superSetActionBar(Toolbar toolbar);

    void _superSetContentTransitionManager(TransitionManager transitionManager);

    void _superSetContentView(int i16);

    void _superSetContentView(View view);

    void _superSetContentView(View view, ViewGroup.LayoutParams layoutParams);

    void _superSetDefaultKeyMode(int i16);

    void _superSetEnterSharedElementCallback(SharedElementCallback sharedElementCallback);

    void _superSetExitSharedElementCallback(SharedElementCallback sharedElementCallback);

    void _superSetFeatureDrawable(int i16, Drawable drawable);

    void _superSetFeatureDrawableAlpha(int i16, int i17);

    void _superSetFeatureDrawableResource(int i16, int i17);

    void _superSetFeatureDrawableUri(int i16, Uri uri);

    void _superSetFinishOnTouchOutside(boolean z16);

    void _superSetImmersive(boolean z16);

    void _superSetInheritShowWhenLocked(boolean z16);

    void _superSetIntent(Intent intent);

    void _superSetLocusContext(LocusId locusId, Bundle bundle);

    void _superSetMediaController(MediaController mediaController);

    void _superSetPictureInPictureParams(PictureInPictureParams pictureInPictureParams);

    void _superSetProgress(int i16);

    void _superSetProgressBarIndeterminate(boolean z16);

    void _superSetProgressBarIndeterminateVisibility(boolean z16);

    void _superSetProgressBarVisibility(boolean z16);

    void _superSetRecentsScreenshotEnabled(boolean z16);

    void _superSetRequestedOrientation(int i16);

    void _superSetResult(int i16);

    void _superSetResult(int i16, Intent intent);

    void _superSetSecondaryProgress(int i16);

    void _superSetShouldDockBigOverlays(boolean z16);

    void _superSetShowWhenLocked(boolean z16);

    void _superSetTaskDescription(ActivityManager.TaskDescription taskDescription);

    void _superSetTheme(int i16);

    void _superSetTheme(Resources.Theme theme);

    void _superSetTitle(int i16);

    void _superSetTitle(CharSequence charSequence);

    void _superSetTitleColor(int i16);

    boolean _superSetTranslucent(boolean z16);

    void _superSetTurnScreenOn(boolean z16);

    void _superSetVisible(boolean z16);

    void _superSetVolumeControlStream(int i16);

    void _superSetVrModeEnabled(boolean z16, ComponentName componentName);

    void _superSetWallpaper(Bitmap bitmap);

    void _superSetWallpaper(InputStream inputStream);

    boolean _superShouldDockBigOverlays();

    boolean _superShouldShowRequestPermissionRationale(String str);

    boolean _superShouldUpRecreateTask(Intent intent);

    boolean _superShowAssist(Bundle bundle);

    void _superShowDialog(int i16);

    boolean _superShowDialog(int i16, Bundle bundle);

    void _superShowLockTaskEscapeMessage();

    ActionMode _superStartActionMode(ActionMode.Callback callback);

    ActionMode _superStartActionMode(ActionMode.Callback callback, int i16);

    void _superStartActivities(Intent[] intentArr);

    void _superStartActivities(Intent[] intentArr, Bundle bundle);

    void _superStartActivity(Intent intent);

    void _superStartActivity(Intent intent, Bundle bundle);

    void _superStartActivityForResult(Intent intent, int i16);

    void _superStartActivityForResult(Intent intent, int i16, Bundle bundle);

    void _superStartActivityFromChild(Activity activity, Intent intent, int i16);

    void _superStartActivityFromChild(Activity activity, Intent intent, int i16, Bundle bundle);

    void _superStartActivityFromFragment(Fragment fragment, Intent intent, int i16);

    void _superStartActivityFromFragment(Fragment fragment, Intent intent, int i16, Bundle bundle);

    boolean _superStartActivityIfNeeded(Intent intent, int i16);

    boolean _superStartActivityIfNeeded(Intent intent, int i16, Bundle bundle);

    ComponentName _superStartForegroundService(Intent intent);

    boolean _superStartInstrumentation(ComponentName componentName, String str, Bundle bundle);

    void _superStartIntentSender(IntentSender intentSender, Intent intent, int i16, int i17, int i18);

    void _superStartIntentSender(IntentSender intentSender, Intent intent, int i16, int i17, int i18, Bundle bundle);

    void _superStartIntentSenderForResult(IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19);

    void _superStartIntentSenderForResult(IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19, Bundle bundle);

    void _superStartIntentSenderFromChild(Activity activity, IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19);

    void _superStartIntentSenderFromChild(Activity activity, IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19, Bundle bundle);

    void _superStartLocalVoiceInteraction(Bundle bundle);

    void _superStartLockTask();

    void _superStartManagingCursor(Cursor cursor);

    boolean _superStartNextMatchingActivity(Intent intent);

    boolean _superStartNextMatchingActivity(Intent intent, Bundle bundle);

    void _superStartPostponedEnterTransition();

    void _superStartSearch(String str, boolean z16, Bundle bundle, boolean z17);

    ComponentName _superStartService(Intent intent);

    void _superStopLocalVoiceInteraction();

    void _superStopLockTask();

    void _superStopManagingCursor(Cursor cursor);

    boolean _superStopService(Intent intent);

    void _superTakeKeyEvents(boolean z16);

    void _superTriggerSearch(String str, Bundle bundle);

    void _superUnbindService(ServiceConnection serviceConnection);

    void _superUnregisterActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks);

    void _superUnregisterComponentCallbacks(ComponentCallbacks componentCallbacks);

    void _superUnregisterDeviceIdChangeListener(IntConsumer intConsumer);

    void _superUnregisterForContextMenu(View view);

    void _superUnregisterReceiver(BroadcastReceiver broadcastReceiver);

    void _superUnregisterScreenCaptureCallback(Activity.ScreenCaptureCallback screenCaptureCallback);

    void _superUpdateServiceGroup(ServiceConnection serviceConnection, int i16, int i17);

    void addContentView(View view, ViewGroup.LayoutParams layoutParams);

    void applyOverrideConfiguration(Configuration configuration);

    void attachBaseContext(Context context);

    boolean bindIsolatedService(Intent intent, int i16, String str, Executor executor, ServiceConnection serviceConnection);

    boolean bindIsolatedService(Intent intent, Context.BindServiceFlags bindServiceFlags, String str, Executor executor, ServiceConnection serviceConnection);

    boolean bindService(Intent intent, int i16, Executor executor, ServiceConnection serviceConnection);

    boolean bindService(Intent intent, Context.BindServiceFlags bindServiceFlags, Executor executor, ServiceConnection serviceConnection);

    boolean bindService(Intent intent, ServiceConnection serviceConnection, int i16);

    boolean bindService(Intent intent, ServiceConnection serviceConnection, Context.BindServiceFlags bindServiceFlags);

    boolean bindServiceAsUser(Intent intent, ServiceConnection serviceConnection, int i16, UserHandle userHandle);

    boolean bindServiceAsUser(Intent intent, ServiceConnection serviceConnection, Context.BindServiceFlags bindServiceFlags, UserHandle userHandle);

    int checkCallingOrSelfPermission(String str);

    int checkCallingOrSelfUriPermission(Uri uri, int i16);

    int[] checkCallingOrSelfUriPermissions(List<Uri> list, int i16);

    int checkCallingPermission(String str);

    int checkCallingUriPermission(Uri uri, int i16);

    int[] checkCallingUriPermissions(List<Uri> list, int i16);

    int checkPermission(String str, int i16, int i17);

    int checkSelfPermission(String str);

    int checkUriPermission(Uri uri, int i16, int i17, int i18);

    int checkUriPermission(Uri uri, String str, String str2, int i16, int i17, int i18);

    int[] checkUriPermissions(List<Uri> list, int i16, int i17, int i18);

    void clearOverrideActivityTransition(int i16);

    void clearWallpaper();

    void closeContextMenu();

    void closeOptionsMenu();

    Context createAttributionContext(String str);

    Context createConfigurationContext(Configuration configuration);

    Context createContext(ContextParams contextParams);

    Context createContextForSplit(String str);

    Context createDeviceContext(int i16);

    Context createDeviceProtectedStorageContext();

    Context createDisplayContext(Display display);

    Context createPackageContext(String str, int i16);

    PendingIntent createPendingResult(int i16, Intent intent, int i17);

    Context createWindowContext(int i16, Bundle bundle);

    Context createWindowContext(Display display, int i16, Bundle bundle);

    String[] databaseList();

    boolean deleteDatabase(String str);

    boolean deleteFile(String str);

    boolean deleteSharedPreferences(String str);

    void dismissDialog(int i16);

    void dismissKeyboardShortcutsHelper();

    boolean dispatchGenericMotionEvent(MotionEvent motionEvent);

    boolean dispatchKeyEvent(KeyEvent keyEvent);

    boolean dispatchKeyShortcutEvent(KeyEvent keyEvent);

    boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent);

    boolean dispatchTouchEvent(MotionEvent motionEvent);

    boolean dispatchTrackballEvent(MotionEvent motionEvent);

    void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    void enforceCallingOrSelfPermission(String str, String str2);

    void enforceCallingOrSelfUriPermission(Uri uri, int i16, String str);

    void enforceCallingPermission(String str, String str2);

    void enforceCallingUriPermission(Uri uri, int i16, String str);

    void enforcePermission(String str, int i16, int i17, String str2);

    void enforceUriPermission(Uri uri, int i16, int i17, int i18, String str);

    void enforceUriPermission(Uri uri, String str, String str2, int i16, int i17, int i18, String str3);

    void enterPictureInPictureMode();

    boolean enterPictureInPictureMode(PictureInPictureParams pictureInPictureParams);

    String[] fileList();

    <T extends View> T findViewById(int i16);

    void finish();

    void finishActivity(int i16);

    void finishActivityFromChild(Activity activity, int i16);

    void finishAffinity();

    void finishAfterTransition();

    void finishAndRemoveTask();

    void finishFromChild(Activity activity);

    ActionBar getActionBar();

    Application getApplication();

    Context getApplicationContext();

    ApplicationInfo getApplicationInfo();

    AssetManager getAssets();

    AttributionSource getAttributionSource();

    String getAttributionTag();

    Context getBaseContext();

    File getCacheDir();

    ComponentName getCallingActivity();

    String getCallingPackage();

    int getChangingConfigurations();

    ClassLoader getClassLoader();

    File getCodeCacheDir();

    ComponentName getComponentName();

    ContentResolver getContentResolver();

    Scene getContentScene();

    TransitionManager getContentTransitionManager();

    View getCurrentFocus();

    File getDataDir();

    File getDatabasePath(String str);

    int getDeviceId();

    File getDir(String str, int i16);

    Display getDisplay();

    File getExternalCacheDir();

    File[] getExternalCacheDirs();

    File getExternalFilesDir(String str);

    File[] getExternalFilesDirs(String str);

    File[] getExternalMediaDirs();

    File getFileStreamPath(String str);

    File getFilesDir();

    FragmentManager getFragmentManager();

    Intent getIntent();

    Object getLastNonConfigurationInstance();

    String getLaunchedFromPackage();

    int getLaunchedFromUid();

    LayoutInflater getLayoutInflater();

    LoaderManager getLoaderManager();

    String getLocalClassName();

    Executor getMainExecutor();

    Looper getMainLooper();

    int getMaxNumPictureInPictureActions();

    MediaController getMediaController();

    MenuInflater getMenuInflater();

    File getNoBackupFilesDir();

    File getObbDir();

    File[] getObbDirs();

    OnBackInvokedDispatcher getOnBackInvokedDispatcher();

    String getOpPackageName();

    String getPackageCodePath();

    PackageManager getPackageManager();

    String getPackageName();

    String getPackageResourcePath();

    ContextParams getParams();

    Activity getParent();

    Intent getParentActivityIntent();

    SharedPreferences getPreferences(int i16);

    Uri getReferrer();

    int getRequestedOrientation();

    Resources getResources();

    SearchEvent getSearchEvent();

    SharedPreferences getSharedPreferences(String str, int i16);

    SplashScreen getSplashScreen();

    Object getSystemService(String str);

    String getSystemServiceName(Class<?> cls);

    int getTaskId();

    Resources.Theme getTheme();

    CharSequence getTitle();

    int getTitleColor();

    VoiceInteractor getVoiceInteractor();

    int getVolumeControlStream();

    Drawable getWallpaper();

    int getWallpaperDesiredMinimumHeight();

    int getWallpaperDesiredMinimumWidth();

    Window getWindow();

    WindowManager getWindowManager();

    void grantUriPermission(String str, Uri uri, int i16);

    boolean hasWindowFocus();

    void invalidateOptionsMenu();

    boolean isActivityTransitionRunning();

    boolean isChangingConfigurations();

    boolean isChild();

    boolean isDestroyed();

    boolean isDeviceProtectedStorage();

    boolean isFinishing();

    boolean isImmersive();

    boolean isInMultiWindowMode();

    boolean isInPictureInPictureMode();

    boolean isLaunchedFromBubble();

    boolean isLocalVoiceInteractionSupported();

    boolean isRestricted();

    boolean isTaskRoot();

    boolean isUiContext();

    boolean isVoiceInteraction();

    boolean isVoiceInteractionRoot();

    Cursor managedQuery(Uri uri, String[] strArr, String str, String[] strArr2, String str2);

    boolean moveDatabaseFrom(Context context, String str);

    boolean moveSharedPreferencesFrom(Context context, String str);

    boolean moveTaskToBack(boolean z16);

    boolean navigateUpTo(Intent intent);

    boolean navigateUpToFromChild(Activity activity, Intent intent);

    void onActionModeFinished(ActionMode actionMode);

    void onActionModeStarted(ActionMode actionMode);

    void onAttachedToWindow();

    void onContentChanged();

    boolean onCreatePanelMenu(int i16, Menu menu);

    View onCreatePanelView(int i16);

    void onDetachedFromWindow();

    boolean onMenuOpened(int i16, Menu menu);

    void onPanelClosed(int i16, Menu menu);

    void onPointerCaptureChanged(boolean z16);

    boolean onPreparePanel(int i16, View view, Menu menu);

    void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i16);

    boolean onSearchRequested();

    boolean onSearchRequested(SearchEvent searchEvent);

    void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams);

    void onWindowFocusChanged(boolean z16);

    ActionMode onWindowStartingActionMode(ActionMode.Callback callback);

    ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i16);

    void openContextMenu(View view);

    FileInputStream openFileInput(String str);

    FileOutputStream openFileOutput(String str, int i16);

    void openOptionsMenu();

    SQLiteDatabase openOrCreateDatabase(String str, int i16, SQLiteDatabase.CursorFactory cursorFactory);

    SQLiteDatabase openOrCreateDatabase(String str, int i16, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler);

    void overrideActivityTransition(int i16, int i17, int i18);

    void overrideActivityTransition(int i16, int i17, int i18, int i19);

    void overridePendingTransition(int i16, int i17);

    void overridePendingTransition(int i16, int i17, int i18);

    Drawable peekWallpaper();

    void postponeEnterTransition();

    void recreate();

    void registerActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks);

    void registerComponentCallbacks(ComponentCallbacks componentCallbacks);

    void registerDeviceIdChangeListener(Executor executor, IntConsumer intConsumer);

    void registerForContextMenu(View view);

    Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter);

    Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i16);

    Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler);

    Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i16);

    void registerScreenCaptureCallback(Executor executor, Activity.ScreenCaptureCallback screenCaptureCallback);

    boolean releaseInstance();

    void removeDialog(int i16);

    void removeStickyBroadcast(Intent intent);

    void removeStickyBroadcastAsUser(Intent intent, UserHandle userHandle);

    void reportFullyDrawn();

    DragAndDropPermissions requestDragAndDropPermissions(DragEvent dragEvent);

    void requestFullscreenMode(int i16, OutcomeReceiver<Void, Throwable> outcomeReceiver);

    void requestPermissions(String[] strArr, int i16);

    void requestShowKeyboardShortcuts();

    boolean requestVisibleBehind(boolean z16);

    boolean requestWindowFeature(int i16);

    <T extends View> T requireViewById(int i16);

    void revokeSelfPermissionOnKill(String str);

    void revokeSelfPermissionsOnKill(Collection<String> collection);

    void revokeUriPermission(Uri uri, int i16);

    void revokeUriPermission(String str, Uri uri, int i16);

    void runOnUiThread(Runnable runnable);

    void sendBroadcast(Intent intent);

    void sendBroadcast(Intent intent, String str);

    void sendBroadcast(Intent intent, String str, Bundle bundle);

    void sendBroadcastAsUser(Intent intent, UserHandle userHandle);

    void sendBroadcastAsUser(Intent intent, UserHandle userHandle, String str);

    void sendBroadcastWithMultiplePermissions(Intent intent, String[] strArr);

    void sendOrderedBroadcast(Intent intent, int i16, String str, String str2, BroadcastReceiver broadcastReceiver, Handler handler, String str3, Bundle bundle, Bundle bundle2);

    void sendOrderedBroadcast(Intent intent, String str);

    void sendOrderedBroadcast(Intent intent, String str, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str2, Bundle bundle);

    void sendOrderedBroadcast(Intent intent, String str, Bundle bundle);

    void sendOrderedBroadcast(Intent intent, String str, Bundle bundle, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str2, Bundle bundle2);

    void sendOrderedBroadcast(Intent intent, String str, String str2, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str3, Bundle bundle);

    void sendOrderedBroadcastAsUser(Intent intent, UserHandle userHandle, String str, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str2, Bundle bundle);

    void sendStickyBroadcast(Intent intent);

    void sendStickyBroadcast(Intent intent, Bundle bundle);

    void sendStickyBroadcastAsUser(Intent intent, UserHandle userHandle);

    void sendStickyOrderedBroadcast(Intent intent, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str, Bundle bundle);

    void sendStickyOrderedBroadcastAsUser(Intent intent, UserHandle userHandle, BroadcastReceiver broadcastReceiver, Handler handler, int i16, String str, Bundle bundle);

    void setActionBar(Toolbar toolbar);

    void setContentTransitionManager(TransitionManager transitionManager);

    void setContentView(int i16);

    void setContentView(View view);

    void setContentView(View view, ViewGroup.LayoutParams layoutParams);

    void setDefaultKeyMode(int i16);

    void setEnterSharedElementCallback(SharedElementCallback sharedElementCallback);

    void setExitSharedElementCallback(SharedElementCallback sharedElementCallback);

    void setFeatureDrawable(int i16, Drawable drawable);

    void setFeatureDrawableAlpha(int i16, int i17);

    void setFeatureDrawableResource(int i16, int i17);

    void setFeatureDrawableUri(int i16, Uri uri);

    void setFinishOnTouchOutside(boolean z16);

    void setImmersive(boolean z16);

    void setInheritShowWhenLocked(boolean z16);

    void setIntent(Intent intent);

    void setLocusContext(LocusId locusId, Bundle bundle);

    void setMediaController(MediaController mediaController);

    void setPictureInPictureParams(PictureInPictureParams pictureInPictureParams);

    void setProgress(int i16);

    void setProgressBarIndeterminate(boolean z16);

    void setProgressBarIndeterminateVisibility(boolean z16);

    void setProgressBarVisibility(boolean z16);

    void setRecentsScreenshotEnabled(boolean z16);

    void setRequestedOrientation(int i16);

    void setResult(int i16);

    void setResult(int i16, Intent intent);

    void setSecondaryProgress(int i16);

    void setShouldDockBigOverlays(boolean z16);

    void setShowWhenLocked(boolean z16);

    void setTaskDescription(ActivityManager.TaskDescription taskDescription);

    void setTheme(int i16);

    void setTheme(Resources.Theme theme);

    void setTitle(int i16);

    void setTitle(CharSequence charSequence);

    void setTitleColor(int i16);

    boolean setTranslucent(boolean z16);

    void setTurnScreenOn(boolean z16);

    void setVisible(boolean z16);

    void setVolumeControlStream(int i16);

    void setVrModeEnabled(boolean z16, ComponentName componentName);

    void setWallpaper(Bitmap bitmap);

    void setWallpaper(InputStream inputStream);

    boolean shouldDockBigOverlays();

    boolean shouldShowRequestPermissionRationale(String str);

    boolean shouldUpRecreateTask(Intent intent);

    boolean showAssist(Bundle bundle);

    void showDialog(int i16);

    boolean showDialog(int i16, Bundle bundle);

    void showLockTaskEscapeMessage();

    ActionMode startActionMode(ActionMode.Callback callback);

    ActionMode startActionMode(ActionMode.Callback callback, int i16);

    void startActivities(Intent[] intentArr);

    void startActivities(Intent[] intentArr, Bundle bundle);

    void startActivity(Intent intent);

    void startActivity(Intent intent, Bundle bundle);

    void startActivityForResult(Intent intent, int i16);

    void startActivityForResult(Intent intent, int i16, Bundle bundle);

    void startActivityFromChild(Activity activity, Intent intent, int i16);

    void startActivityFromChild(Activity activity, Intent intent, int i16, Bundle bundle);

    void startActivityFromFragment(Fragment fragment, Intent intent, int i16);

    void startActivityFromFragment(Fragment fragment, Intent intent, int i16, Bundle bundle);

    boolean startActivityIfNeeded(Intent intent, int i16);

    boolean startActivityIfNeeded(Intent intent, int i16, Bundle bundle);

    ComponentName startForegroundService(Intent intent);

    boolean startInstrumentation(ComponentName componentName, String str, Bundle bundle);

    void startIntentSender(IntentSender intentSender, Intent intent, int i16, int i17, int i18);

    void startIntentSender(IntentSender intentSender, Intent intent, int i16, int i17, int i18, Bundle bundle);

    void startIntentSenderForResult(IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19);

    void startIntentSenderForResult(IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19, Bundle bundle);

    void startIntentSenderFromChild(Activity activity, IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19);

    void startIntentSenderFromChild(Activity activity, IntentSender intentSender, int i16, Intent intent, int i17, int i18, int i19, Bundle bundle);

    void startLocalVoiceInteraction(Bundle bundle);

    void startLockTask();

    void startManagingCursor(Cursor cursor);

    boolean startNextMatchingActivity(Intent intent);

    boolean startNextMatchingActivity(Intent intent, Bundle bundle);

    void startPostponedEnterTransition();

    void startSearch(String str, boolean z16, Bundle bundle, boolean z17);

    ComponentName startService(Intent intent);

    void stopLocalVoiceInteraction();

    void stopLockTask();

    void stopManagingCursor(Cursor cursor);

    boolean stopService(Intent intent);

    void takeKeyEvents(boolean z16);

    void triggerSearch(String str, Bundle bundle);

    void unbindService(ServiceConnection serviceConnection);

    void unregisterActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks);

    void unregisterComponentCallbacks(ComponentCallbacks componentCallbacks);

    void unregisterDeviceIdChangeListener(IntConsumer intConsumer);

    void unregisterForContextMenu(View view);

    void unregisterReceiver(BroadcastReceiver broadcastReceiver);

    void unregisterScreenCaptureCallback(Activity.ScreenCaptureCallback screenCaptureCallback);

    void updateServiceGroup(ServiceConnection serviceConnection, int i16, int i17);
}
