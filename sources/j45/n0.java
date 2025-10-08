package j45;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.InputQueue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;

/* loaded from: classes12.dex */
public final class n0 extends Window {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f276838a;

    /* renamed from: b, reason: collision with root package name */
    public final Fragment f276839b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f276840c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(Activity activity, Fragment fragment) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f276838a = activity;
        this.f276839b = fragment;
        this.f276840c = oh5.h.a(new m0(this));
    }

    @Override // android.view.Window
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
    }

    @Override // android.view.Window
    public void closeAllPanels() {
    }

    @Override // android.view.Window
    public void closePanel(int i16) {
    }

    @Override // android.view.Window
    public View getCurrentFocus() {
        return this.f276838a.getWindow().getCurrentFocus();
    }

    @Override // android.view.Window
    public View getDecorView() {
        View view = this.f276839b.getView();
        return view == null ? (View) ((oh5.n) this.f276840c).getValue() : view;
    }

    @Override // android.view.Window
    public LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.f276838a.getWindow().getLayoutInflater();
        kotlin.jvm.internal.o.f(layoutInflater, "getLayoutInflater(...)");
        return layoutInflater;
    }

    @Override // android.view.Window
    public int getNavigationBarColor() {
        return 0;
    }

    @Override // android.view.Window
    public int getStatusBarColor() {
        return 0;
    }

    @Override // android.view.Window
    public int getVolumeControlStream() {
        return 0;
    }

    @Override // android.view.Window
    public WindowManager getWindowManager() {
        WindowManager windowManager = this.f276838a.getWindowManager();
        kotlin.jvm.internal.o.f(windowManager, "getWindowManager(...)");
        return windowManager;
    }

    @Override // android.view.Window
    public void invalidatePanelMenu(int i16) {
    }

    @Override // android.view.Window
    public boolean isFloating() {
        return false;
    }

    @Override // android.view.Window
    public boolean isShortcutKey(int i16, KeyEvent keyEvent) {
        return false;
    }

    @Override // android.view.Window
    public void onActive() {
    }

    @Override // android.view.Window
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.view.Window
    public void openPanel(int i16, KeyEvent keyEvent) {
    }

    @Override // android.view.Window
    public View peekDecorView() {
        return (View) ((oh5.n) this.f276840c).getValue();
    }

    @Override // android.view.Window
    public boolean performContextMenuIdentifierAction(int i16, int i17) {
        return false;
    }

    @Override // android.view.Window
    public boolean performPanelIdentifierAction(int i16, int i17, int i18) {
        return false;
    }

    @Override // android.view.Window
    public boolean performPanelShortcut(int i16, int i17, KeyEvent keyEvent, int i18) {
        return false;
    }

    @Override // android.view.Window
    public void restoreHierarchyState(Bundle bundle) {
    }

    @Override // android.view.Window
    public Bundle saveHierarchyState() {
        return new Bundle();
    }

    @Override // android.view.Window
    public void setBackgroundDrawable(Drawable drawable) {
    }

    @Override // android.view.Window
    public void setChildDrawable(int i16, Drawable drawable) {
    }

    @Override // android.view.Window
    public void setChildInt(int i16, int i17) {
    }

    @Override // android.view.Window
    public void setContentView(int i16) {
    }

    @Override // android.view.Window
    public void setDecorCaptionShade(int i16) {
    }

    @Override // android.view.Window
    public void setFeatureDrawable(int i16, Drawable drawable) {
    }

    @Override // android.view.Window
    public void setFeatureDrawableAlpha(int i16, int i17) {
    }

    @Override // android.view.Window
    public void setFeatureDrawableResource(int i16, int i17) {
    }

    @Override // android.view.Window
    public void setFeatureDrawableUri(int i16, Uri uri) {
    }

    @Override // android.view.Window
    public void setFeatureInt(int i16, int i17) {
    }

    @Override // android.view.Window
    public void setNavigationBarColor(int i16) {
    }

    @Override // android.view.Window
    public void setResizingCaptionDrawable(Drawable drawable) {
    }

    @Override // android.view.Window
    public void setStatusBarColor(int i16) {
    }

    @Override // android.view.Window
    public void setTitle(CharSequence charSequence) {
    }

    @Override // android.view.Window
    public void setTitleColor(int i16) {
    }

    @Override // android.view.Window
    public void setVolumeControlStream(int i16) {
    }

    @Override // android.view.Window
    public boolean superDispatchGenericMotionEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.Window
    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return false;
    }

    @Override // android.view.Window
    public boolean superDispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return false;
    }

    @Override // android.view.Window
    public boolean superDispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.Window
    public boolean superDispatchTrackballEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.Window
    public void takeInputQueue(InputQueue.Callback callback) {
    }

    @Override // android.view.Window
    public void takeKeyEvents(boolean z16) {
    }

    @Override // android.view.Window
    public void takeSurface(SurfaceHolder.Callback2 callback2) {
    }

    @Override // android.view.Window
    public void togglePanel(int i16, KeyEvent keyEvent) {
    }

    @Override // android.view.Window
    public void setContentView(View view) {
    }

    @Override // android.view.Window
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
    }
}
