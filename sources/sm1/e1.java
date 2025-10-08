package sm1;

import android.view.MenuItem;
import com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;
import wq4.br;

/* loaded from: classes4.dex */
public final class e1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HistoryCardListUI f357338d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f357339e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f357340f;

    public e1(HistoryCardListUI historyCardListUI, a aVar, int i16) {
        this.f357338d = historyCardListUI;
        this.f357339e = aVar;
        this.f357340f = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            HistoryCardListUI historyCardListUI = this.f357338d;
            int i17 = historyCardListUI.f90046q;
            int i18 = 2;
            if (i17 != 2 && i17 == 3) {
                i18 = 1;
            }
            a aVar = this.f357339e;
            br brVar = aVar.f357319c;
            String str = brVar != null ? brVar.f395851d : null;
            if (str == null) {
                str = "";
            }
            StringBuilder sb6 = new StringBuilder("delete card, cardIndex: ");
            int i19 = this.f357340f;
            sb6.append(i19);
            sb6.append(", cardID: ");
            sb6.append(str);
            sb6.append(", pageScene: ");
            sb6.append(i18);
            m2.j("MicroMsg.HistoryCardListUI", sb6.toString(), null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21329, Integer.valueOf(i18), 1, str, Integer.valueOf(i19));
            k kVar = historyCardListUI.f90044o;
            if (kVar != null) {
                kVar.C3(aVar);
            } else {
                kotlin.jvm.internal.o.o("mViewModel");
                throw null;
            }
        }
    }
}
