package cz4;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.storage.d3;

/* loaded from: classes7.dex */
public final class o0 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f207202d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yy4.f f207203e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f207204f;

    public o0(s0 s0Var, yy4.f fVar, View view) {
        this.f207202d = s0Var;
        this.f207203e = fVar;
        this.f207204f = view;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        s0 s0Var = this.f207202d;
        s0Var.getClass();
        contextMenu.add(0, 0, 0, view.getContext().getString(R.string.i29));
        yy4.f fVar = this.f207203e;
        if (!d3.d4(fVar.f440593e) && !d3.h4(fVar.f440593e)) {
            contextMenu.add(0, s0Var.f207059e, 0, view.getContext().getString(R.string.b1o));
        }
        int i16 = s0Var.f207060f;
        View view2 = this.f207204f;
        contextMenu.add(0, i16, 0, view2.getContext().getString(R.string.fgq));
        contextMenu.add(0, s0Var.f207061g, 0, view2.getContext().getString(R.string.b3p));
    }
}
