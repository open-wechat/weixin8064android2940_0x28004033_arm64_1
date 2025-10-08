package rm1;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.card.ui.CardDetailUI;
import com.tencent.mm.plugin.card.ui.v2.CardInvalidTicketListUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.os4;

/* loaded from: classes4.dex */
public final class h0 implements me1.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardInvalidTicketListUI f347005a;

    public h0(CardInvalidTicketListUI cardInvalidTicketListUI) {
        this.f347005a = cardInvalidTicketListUI;
    }

    @Override // me1.n
    public final void a(RecyclerView recyclerView, View view, int i16, long j16) {
        os4 os4Var;
        m2.j("MicroMsg.CardInvalidTicketListUI", "click item", null);
        CardInvalidTicketListUI cardInvalidTicketListUI = this.f347005a;
        w0 w0VarV = cardInvalidTicketListUI.P6().v(i16);
        if (w0VarV == null || w0VarV.f347101a != 2 || (os4Var = w0VarV.f347104d) == null) {
            return;
        }
        String user_card_id = os4Var.f406771d;
        kotlin.jvm.internal.o.f(user_card_id, "user_card_id");
        cardInvalidTicketListUI.getClass();
        m2.j("MicroMsg.CardTicketListUI", "go to card detail: %s", user_card_id);
        Intent intent = new Intent(cardInvalidTicketListUI.getContext(), (Class<?>) CardDetailUI.class);
        intent.putExtra("key_card_id", user_card_id);
        intent.addFlags(131072);
        intent.putExtra("key_from_scene", 3);
        cardInvalidTicketListUI.getContext().startActivityForResult(intent, 256);
    }
}
