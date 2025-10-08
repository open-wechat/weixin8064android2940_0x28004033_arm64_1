package rm1;

import android.view.MenuItem;
import com.tencent.mm.plugin.card.ui.v2.CardInvalidTicketListUI;

/* loaded from: classes.dex */
public final class j0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardInvalidTicketListUI f347015d;

    public j0(CardInvalidTicketListUI cardInvalidTicketListUI) {
        this.f347015d = cardInvalidTicketListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f347015d.finish();
        return false;
    }
}
