package rm1;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v2.CardTicketListUI;

/* loaded from: classes.dex */
public final class h1 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardTicketListUI f347006d;

    public h1(CardTicketListUI cardTicketListUI) {
        this.f347006d = cardTicketListUI;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, 1, 0, this.f347006d.getString(R.string.f46338t0));
    }
}
