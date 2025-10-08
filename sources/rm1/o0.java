package rm1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.card.ui.v2.CardInvalidTicketListUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class o0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardInvalidTicketListUI f347059d;

    public o0(CardInvalidTicketListUI cardInvalidTicketListUI) {
        this.f347059d = cardInvalidTicketListUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = CardInvalidTicketListUI.f89820w;
        this.f347059d.getClass();
        m2.j("MicroMsg.CardInvalidTicketListUI", "do clear invalid ticket list", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16322, 11);
    }
}
