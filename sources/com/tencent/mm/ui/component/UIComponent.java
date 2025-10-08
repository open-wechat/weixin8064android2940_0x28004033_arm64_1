package com.tencent.mm.ui.component;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import d05.g;
import d05.o;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0016\u00a2\u0006\u0004\bK\u0010LJ\u0006\u0010\u0004\u001a\u00020\u0003J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\f\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\u0007H\u0016J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0007H\u0017J\b\u0010\u0014\u001a\u00020\u0007H\u0017J\b\u0010\u0015\u001a\u00020\u0007H\u0016J\b\u0010\u0016\u001a\u00020\u0007H\u0016J\"\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016J/\u0010!\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\r2\u000e\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\b!\u0010\"J\u0010\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#H\u0016J\b\u0010&\u001a\u00020\u0003H\u0016J\u0012\u0010(\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010\u0019H\u0016J\u0018\u0010,\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\r2\u0006\u0010+\u001a\u00020*H\u0016J\u0018\u0010-\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\r2\u0006\u0010+\u001a\u00020*H\u0016J$\u0010/\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0017\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u00101\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u0003H\u0016J\u0012\u00103\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u00104\u001a\u00020\u0007H\u0016J\b\u00105\u001a\u00020\u0007H\u0016R\"\u00106\u001a\u00020\u00108\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010<\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b<\u0010>\"\u0004\b?\u0010@R$\u0010A\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0011\u0010J\u001a\u00020G8F\u00a2\u0006\u0006\u001a\u0004\bH\u0010I\u00a8\u0006M"}, d2 = {"Lcom/tencent/mm/ui/component/UIComponent;", "Ld05/o;", "Ld05/g;", "", "isBelongFragment", "Landroid/os/Bundle;", "savedInstanceState", "Loh5/f0;", "onCreateBefore", "onCreateAfter", "outState", "onSaveInstanceState", "onRestoreInstanceState", "", "getLayoutId", "onStart", "Landroid/view/View;", "contentView", "onViewCreated", "onUserVisibleFocused", "onUserVisibleUnFocused", "onPause", "onStop", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "onBackPressed", "intent", "onNewIntent", "keyCode", "Landroid/view/KeyEvent;", "event", "onKeyDown", "onKeyUp", "options", "onStartActivityForResult", "hasFocus", "onWindowFocusChanged", "resultIntent", "onBeforeFinish", "onFinished", "onBeforeFinishAfterTransition", "rootView", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "setRootView", "(Landroid/view/View;)V", "isUserVisibleFocused", "Z", "()Z", "setUserVisibleFocused", "(Z)V", "arguments", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", "setArguments", "(Landroid/os/Bundle;)V", "Landroid/app/Activity;", "getContext", "()Landroid/app/Activity;", "context", "<init>", "()V", "weui-native-android-uic_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class UIComponent extends o implements g {
    private Bundle arguments;
    private boolean isUserVisibleFocused;
    public View rootView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIComponent(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final Bundle getArguments() {
        return this.arguments;
    }

    public final Activity getContext() {
        return getActivity();
    }

    public int getLayoutId() {
        return 0;
    }

    public final View getRootView() {
        View view = this.rootView;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("rootView");
        throw null;
    }

    public final boolean isBelongFragment() {
        return getFragment() != null;
    }

    /* renamed from: isUserVisibleFocused, reason: from getter */
    public final boolean getIsUserVisibleFocused() {
        return this.isUserVisibleFocused;
    }

    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    public boolean onBackPressed() {
        return false;
    }

    public void onBeforeFinish(Intent intent) {
    }

    public void onBeforeFinishAfterTransition() {
    }

    public boolean onClickDialogSpaceOnHalfScreenMode() {
        return false;
    }

    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
    }

    public void onCreate(Bundle bundle) {
    }

    public void onCreateAfter(Bundle bundle) {
    }

    public void onCreateBefore(Bundle bundle) {
    }

    public void onDestroy() {
    }

    public void onEnterAnimationComplete() {
    }

    public void onFinished() {
    }

    public boolean onInterceptFinish() {
        return false;
    }

    public boolean onKeyDown(int keyCode, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return false;
    }

    public boolean onKeyUp(int keyCode, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return false;
    }

    public void onNewIntent(Intent intent) {
    }

    public void onPause() {
    }

    public void onPostDestroyed() {
    }

    public void onPreDestroyed() {
    }

    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
    }

    public void onRestoreInstanceState(Bundle bundle) {
    }

    public void onResume() {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onStart() {
    }

    public void onStartActivityForResult(Intent intent, int i16, Bundle bundle) {
    }

    public void onStop() {
    }

    public void onUserVisibleFocused() {
        this.isUserVisibleFocused = true;
    }

    public void onUserVisibleUnFocused() {
        this.isUserVisibleFocused = false;
    }

    public void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
    }

    public void onWindowFocusChanged(boolean z16) {
    }

    public final void setArguments(Bundle bundle) {
        this.arguments = bundle;
    }

    public final void setRootView(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.rootView = view;
    }

    public final void setUserVisibleFocused(boolean z16) {
        this.isUserVisibleFocused = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIComponent(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    public UIComponent() {
    }
}
