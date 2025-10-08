package rm1;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;
import wq4.yr;

/* loaded from: classes4.dex */
public final class d0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageNewUI f346983d;

    public d0(CardHomePageNewUI cardHomePageNewUI) {
        this.f346983d = cardHomePageNewUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        Integer numValueOf = Integer.valueOf(itemId);
        CardHomePageNewUI cardHomePageNewUI = this.f346983d;
        m2.j("MicroMsg.CardHomePageNewUI", "click item: %s, sortType: %s", numValueOf, Integer.valueOf(cardHomePageNewUI.F));
        Object obj = cardHomePageNewUI.G.get(itemId);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        yr yrVar = (yr) obj;
        cardHomePageNewUI.f89811r = yrVar.f415438e;
        int i17 = yrVar.f415437d;
        if (i17 == 1 && cardHomePageNewUI.F != 1) {
            if (!cardHomePageNewUI.f89836g) {
                tw4.e1.B(cardHomePageNewUI.getContext(), cardHomePageNewUI.getString(R.string.at7), cardHomePageNewUI.getString(R.string.hht), cardHomePageNewUI.getString(R.string.g6z), cardHomePageNewUI.getString(R.string.baz), false, new c0(cardHomePageNewUI), null);
                return;
            }
            cardHomePageNewUI.L = true;
            cardHomePageNewUI.f89810q = 0;
            cardHomePageNewUI.F = 1;
            cardHomePageNewUI.P6();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16322, 15);
            return;
        }
        if (i17 == 2 && cardHomePageNewUI.F != 2) {
            cardHomePageNewUI.L = true;
            cardHomePageNewUI.f89810q = 0;
            cardHomePageNewUI.F = 2;
            cardHomePageNewUI.P6();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16322, 16);
            return;
        }
        if (i17 != 3 || cardHomePageNewUI.F == 3) {
            return;
        }
        cardHomePageNewUI.L = true;
        cardHomePageNewUI.f89810q = 0;
        cardHomePageNewUI.F = 3;
        cardHomePageNewUI.P6();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16322, 17);
    }
}
