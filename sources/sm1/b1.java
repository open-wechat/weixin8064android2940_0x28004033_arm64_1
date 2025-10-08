package sm1;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.card.ui.CardDetailUI;
import com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import wq4.br;
import wq4.qr;

/* loaded from: classes4.dex */
public final class b1 implements me1.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HistoryCardListUI f357327a;

    public b1(HistoryCardListUI historyCardListUI) {
        this.f357327a = historyCardListUI;
    }

    @Override // me1.n
    public final void a(RecyclerView recyclerView, View view, int i16, long j16) {
        br brVar;
        HistoryCardListUI historyCardListUI = this.f357327a;
        j jVar = historyCardListUI.f90045p;
        if (jVar == null) {
            kotlin.jvm.internal.o.o("mHistoryCardListAdapter");
            throw null;
        }
        a aVarV = jVar.v(i16);
        if (aVarV == null || (brVar = aVarV.f357319c) == null) {
            return;
        }
        int i17 = brVar.f395866v;
        int i18 = 2;
        if (i17 == 1) {
            um1.d.j((MMActivity) historyCardListUI.getContext(), brVar.f395867w, 0);
        } else if (i17 != 2) {
            Intent intent = new Intent(historyCardListUI.getContext(), (Class<?>) CardDetailUI.class);
            intent.putExtra("key_card_id", brVar.f395851d);
            intent.addFlags(131072);
            intent.putExtra("key_from_scene", 3);
            AppCompatActivity context = historyCardListUI.getContext();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/v4/HistoryCardListUI", "gotoCardDetailUI", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/card/ui/v4/HistoryCardListUI", "gotoCardDetailUI", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            qr qrVar = brVar.f395868x;
            if (qrVar != null) {
                um1.d.f(qrVar.f408458d, qrVar.f408459e, qrVar.f408460f);
            }
        }
        int i19 = historyCardListUI.f90046q;
        if (i19 != 2 && i19 == 3) {
            i18 = 1;
        }
        m2.j("MicroMsg.HistoryCardListUI", "go to card detail ui, cardIndex: " + i16 + ", cardID: " + brVar.f395851d + ", pageScene: " + i18 + ", cardType: " + brVar.f395866v, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21329, Integer.valueOf(i18), 1, brVar.f395851d, Integer.valueOf(i16));
    }
}
