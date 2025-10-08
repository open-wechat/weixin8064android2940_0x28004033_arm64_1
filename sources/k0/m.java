package k0;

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
import java.util.List;

/* loaded from: classes12.dex */
public abstract class m implements Window.Callback {

    /* renamed from: d, reason: collision with root package name */
    public final Window.Callback f285323d;

    public m(Window.Callback callback) {
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f285323d = callback;
    }

    @Override // android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f285323d.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f285323d.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return this.f285323d.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f285323d.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f285323d.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f285323d.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public void onActionModeFinished(ActionMode actionMode) {
        this.f285323d.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public void onActionModeStarted(ActionMode actionMode) {
        this.f285323d.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public void onAttachedToWindow() {
        this.f285323d.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public void onContentChanged() {
        this.f285323d.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public boolean onCreatePanelMenu(int i16, Menu menu) {
        return this.f285323d.onCreatePanelMenu(i16, menu);
    }

    @Override // android.view.Window.Callback
    public View onCreatePanelView(int i16) {
        return this.f285323d.onCreatePanelView(i16);
    }

    @Override // android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.f285323d.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public boolean onMenuItemSelected(int i16, MenuItem menuItem) {
        return this.f285323d.onMenuItemSelected(i16, menuItem);
    }

    @Override // android.view.Window.Callback
    public boolean onMenuOpened(int i16, Menu menu) {
        return this.f285323d.onMenuOpened(i16, menu);
    }

    @Override // android.view.Window.Callback
    public void onPanelClosed(int i16, Menu menu) {
        this.f285323d.onPanelClosed(i16, menu);
    }

    @Override // android.view.Window.Callback
    public void onPointerCaptureChanged(boolean z16) {
        this.f285323d.onPointerCaptureChanged(z16);
    }

    @Override // android.view.Window.Callback
    public boolean onPreparePanel(int i16, View view, Menu menu) {
        return this.f285323d.onPreparePanel(i16, view, menu);
    }

    @Override // android.view.Window.Callback
    public void onProvideKeyboardShortcuts(List list, Menu menu, int i16) {
        this.f285323d.onProvideKeyboardShortcuts(list, menu, i16);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested(SearchEvent searchEvent) {
        return this.f285323d.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f285323d.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        this.f285323d.onWindowFocusChanged(z16);
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return this.f285323d.onWindowStartingActionMode(callback);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested() {
        return this.f285323d.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i16) {
        return this.f285323d.onWindowStartingActionMode(callback, i16);
    }
}
