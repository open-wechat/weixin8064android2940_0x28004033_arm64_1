package ew4;

import android.app.Activity;
import android.view.ActionMode;
import android.view.Window;
import k0.m;

/* loaded from: classes9.dex */
public class f extends m {

    /* renamed from: e, reason: collision with root package name */
    public final Activity f224416e;

    public f(Window.Callback callback, Activity activity) {
        super(callback);
        this.f224416e = activity;
    }

    @Override // k0.m, android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return this.f224416e.onWindowStartingActionMode(callback);
    }
}
