package cz4;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class j0 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f207155d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f207156e;

    public j0(n0 n0Var, View view) {
        this.f207155d = n0Var;
        this.f207156e = view;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, this.f207155d.f207060f, 0, this.f207156e.getContext().getString(R.string.fgq));
    }
}
