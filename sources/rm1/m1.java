package rm1;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.card.ui.v2.CardInvalidTicketListUI;
import com.tencent.mm.plugin.card.ui.v2.CardTicketListUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import tw4.t4;

/* loaded from: classes.dex */
public final class m1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardTicketListUI f347052d;

    public m1(CardTicketListUI cardTicketListUI) {
        this.f347052d = cardTicketListUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            m2.j("MicroMsg.CardTicketListUI", "click history wording", null);
            Intent intent = new Intent(this.f347052d, (Class<?>) CardInvalidTicketListUI.class);
            CardTicketListUI cardTicketListUI = this.f347052d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(cardTicketListUI, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/v2/CardTicketListUI$updateTextMenu$1$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            cardTicketListUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(cardTicketListUI, "com/tencent/mm/plugin/card/ui/v2/CardTicketListUI$updateTextMenu$1$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16322, 8);
        }
    }
}
