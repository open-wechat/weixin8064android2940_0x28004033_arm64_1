package rm1;

import android.view.MenuItem;
import com.tencent.mm.plugin.card.ui.v2.CardTicketListUI;

/* loaded from: classes.dex */
public final class g1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardTicketListUI f347003d;

    public g1(CardTicketListUI cardTicketListUI) {
        this.f347003d = cardTicketListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f347003d.finish();
        return false;
    }
}
