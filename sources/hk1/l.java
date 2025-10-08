package hk1;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class l implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f262372d;

    public l(o oVar) {
        this.f262372d = oVar;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        kotlin.jvm.internal.o.e(contextMenu, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenu");
        a[] aVarArr = a.f262338d;
        contextMenu.add(0, 1, 0, this.f262372d.getContext().getString(R.string.ame));
    }
}
