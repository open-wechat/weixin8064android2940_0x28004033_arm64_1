package sm1;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI;

/* loaded from: classes4.dex */
public final class g1 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HistoryCardListUI f357349d;

    public g1(HistoryCardListUI historyCardListUI) {
        this.f357349d = historyCardListUI;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, 1, 0, this.f357349d.getString(R.string.f46338t0));
    }
}
