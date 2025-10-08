package a15;

import android.app.Activity;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class s0 implements Window.Callback {

    /* renamed from: d */
    public final /* synthetic */ Window.Callback f654d;

    /* renamed from: e */
    public final /* synthetic */ Window.Callback f655e;

    /* renamed from: f */
    public final /* synthetic */ a1 f656f;

    /* renamed from: g */
    public final /* synthetic */ Activity f657g;

    /* renamed from: h */
    public final /* synthetic */ WindowManager f658h;

    public s0(Window.Callback callback, a1 a1Var, Activity activity, WindowManager windowManager) {
        this.f655e = callback;
        this.f656f = a1Var;
        this.f657g = activity;
        this.f658h = windowManager;
        this.f654d = callback;
    }

    @Override // android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f654d.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f654d.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return this.f654d.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f654d.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z16 = false;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            z16 = true;
        }
        Window.Callback callback = this.f655e;
        if (z16) {
            m2.j(a1.f577r, "user cancelled, hideShareTongue", null);
            a1 a1Var = this.f656f;
            Activity activity = this.f657g;
            a1Var.da(activity, this.f658h);
            activity.getWindow().setCallback(callback);
        }
        return callback.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f654d.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public void onActionModeFinished(ActionMode actionMode) {
        this.f654d.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public void onActionModeStarted(ActionMode actionMode) {
        this.f654d.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public void onAttachedToWindow() {
        this.f654d.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public void onContentChanged() {
        this.f654d.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public boolean onCreatePanelMenu(int i16, Menu p16) {
        kotlin.jvm.internal.o.g(p16, "p1");
        return this.f654d.onCreatePanelMenu(i16, p16);
    }

    @Override // android.view.Window.Callback
    public View onCreatePanelView(int i16) {
        return this.f654d.onCreatePanelView(i16);
    }

    @Override // android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.f654d.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public boolean onMenuItemSelected(int i16, MenuItem p16) {
        kotlin.jvm.internal.o.g(p16, "p1");
        return this.f654d.onMenuItemSelected(i16, p16);
    }

    @Override // android.view.Window.Callback
    public boolean onMenuOpened(int i16, Menu p16) {
        kotlin.jvm.internal.o.g(p16, "p1");
        return this.f654d.onMenuOpened(i16, p16);
    }

    @Override // android.view.Window.Callback
    public void onPanelClosed(int i16, Menu p16) {
        kotlin.jvm.internal.o.g(p16, "p1");
        this.f654d.onPanelClosed(i16, p16);
    }

    @Override // android.view.Window.Callback
    public boolean onPreparePanel(int i16, View view, Menu p26) {
        kotlin.jvm.internal.o.g(p26, "p2");
        return this.f654d.onPreparePanel(i16, view, p26);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested() {
        return this.f654d.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f654d.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        this.f654d.onWindowFocusChanged(z16);
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return this.f654d.onWindowStartingActionMode(callback);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested(SearchEvent searchEvent) {
        return this.f654d.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i16) {
        return this.f654d.onWindowStartingActionMode(callback, i16);
    }
}
