package androidx.compose.ui.platform;

import android.view.ActionMode;
import android.view.View;

/* loaded from: classes12.dex */
public final class d4 {

    /* renamed from: a, reason: collision with root package name */
    public static final d4 f6221a = new d4();

    public final void a(ActionMode actionMode) {
        kotlin.jvm.internal.o.g(actionMode, "actionMode");
        actionMode.invalidateContentRect();
    }

    public final ActionMode b(View view, ActionMode.Callback actionModeCallback, int i16) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(actionModeCallback, "actionModeCallback");
        return view.startActionMode(actionModeCallback, i16);
    }
}
