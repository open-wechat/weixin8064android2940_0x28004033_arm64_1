package c44;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class e implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f19541d;

    public e(boolean z16) {
        this.f19541d = z16;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        if (this.f19541d && contextMenu != null) {
            contextMenu.add(0, 0, 0, R.string.r_);
        }
        if (contextMenu != null) {
            contextMenu.add(0, 1, 0, R.string.f46286rh);
        }
    }
}
