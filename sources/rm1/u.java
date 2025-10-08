package rm1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.er;

/* loaded from: classes4.dex */
public final class u implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageNewUI f347086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f347087e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f347088f;

    public u(CardHomePageNewUI cardHomePageNewUI, a aVar, int i16) {
        this.f347086d = cardHomePageNewUI;
        this.f347087e = aVar;
        this.f347088f = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        a aVar = this.f347087e;
        er erVar = aVar.f346961a;
        kotlin.jvm.internal.o.d(erVar);
        String card_pack_merchant_id = erVar.f398414d;
        kotlin.jvm.internal.o.f(card_pack_merchant_id, "card_pack_merchant_id");
        CardHomePageNewUI cardHomePageNewUI = this.f347086d;
        cardHomePageNewUI.getClass();
        m2.j("MicroMsg.CardHomePageNewUI", "do delete merchant: %s", card_pack_merchant_id);
        new jm1.k(card_pack_merchant_id).j().s(new n(cardHomePageNewUI, card_pack_merchant_id));
        dialogInterface.dismiss();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        er erVar2 = aVar.f346961a;
        kotlin.jvm.internal.o.d(erVar2);
        g0Var.c(16324, 2, erVar2.f398414d, 0, 0, 9, Integer.valueOf(this.f347088f), Integer.valueOf(cardHomePageNewUI.F));
    }
}
