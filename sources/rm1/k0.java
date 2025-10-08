package rm1;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v2.CardInvalidTicketListUI;

/* loaded from: classes.dex */
public final class k0 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardInvalidTicketListUI f347021d;

    public k0(CardInvalidTicketListUI cardInvalidTicketListUI) {
        this.f347021d = cardInvalidTicketListUI;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, 1, 0, this.f347021d.getString(R.string.f46338t0));
    }
}
