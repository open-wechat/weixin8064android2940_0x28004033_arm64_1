package rm1;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import com.tencent.mm.plugin.card.ui.v2.CardTicketListUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import wq4.er;
import wq4.jr;
import wq4.qr;

/* loaded from: classes4.dex */
public final class s implements me1.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardHomePageNewUI f347082a;

    public s(CardHomePageNewUI cardHomePageNewUI) {
        this.f347082a = cardHomePageNewUI;
    }

    @Override // me1.n
    public final void a(RecyclerView recyclerView, View view, int i16, long j16) {
        c cVar = this.f347082a.f89807n;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("mHomePageAdapter");
            throw null;
        }
        a aVarV = cVar.v(i16);
        if (aVarV != null) {
            CardHomePageNewUI cardHomePageNewUI = this.f347082a;
            m2.j("MicroMsg.CardHomePageNewUI", "click type: %s", Integer.valueOf(aVarV.f346962b));
            int i17 = aVarV.f346962b;
            if (i17 == 2) {
                cardHomePageNewUI.C = true;
                cardHomePageNewUI.D = 1;
                er erVar = aVarV.f346961a;
                cardHomePageNewUI.K = erVar;
                kotlin.jvm.internal.o.d(erVar);
                int i18 = erVar.f398419i;
                if (i18 == 1) {
                    er erVar2 = aVarV.f346961a;
                    kotlin.jvm.internal.o.d(erVar2);
                    um1.d.j(cardHomePageNewUI, erVar2.f398420m, 0);
                } else if (i18 == 2) {
                    er erVar3 = aVarV.f346961a;
                    kotlin.jvm.internal.o.d(erVar3);
                    qr qrVar = erVar3.f398421n;
                    um1.d.f(qrVar.f408458d, qrVar.f408459e, qrVar.f408460f);
                }
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                er erVar4 = aVarV.f346961a;
                kotlin.jvm.internal.o.d(erVar4);
                g0Var.c(16324, 2, erVar4.f398414d, 0, 0, 1, Integer.valueOf(i16), Integer.valueOf(cardHomePageNewUI.F));
                return;
            }
            if (i17 == 4) {
                m2.j("MicroMsg.CardHomePageNewUI", "click ticket item", null);
                Intent intent = new Intent(cardHomePageNewUI, (Class<?>) CardTicketListUI.class);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(cardHomePageNewUI, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$initView$3", "onItemClick", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                cardHomePageNewUI.startActivity((Intent) arrayList.get(0));
                ie0.a.f(cardHomePageNewUI, "com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$initView$3", "onItemClick", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16322, 5);
                return;
            }
            if (i17 == 5) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16322, 13);
                return;
            }
            if (i17 != 6) {
                return;
            }
            jr jrVar = aVarV.f346966f;
            kotlin.jvm.internal.o.d(jrVar);
            int i19 = jrVar.f402640g;
            if (i19 == 1) {
                jr jrVar2 = aVarV.f346966f;
                kotlin.jvm.internal.o.d(jrVar2);
                um1.d.j(cardHomePageNewUI, jrVar2.f402641h, 0);
                cardHomePageNewUI.H = true;
            } else if (i19 == 2) {
                jr jrVar3 = aVarV.f346966f;
                kotlin.jvm.internal.o.d(jrVar3);
                qr qrVar2 = jrVar3.f402642i;
                um1.d.f(qrVar2.f408458d, qrVar2.f408459e, qrVar2.f408460f);
                cardHomePageNewUI.H = true;
            } else if (i19 == 3) {
                StringBuilder sb6 = new StringBuilder("click native url: ");
                jr jrVar4 = aVarV.f346966f;
                kotlin.jvm.internal.o.d(jrVar4);
                sb6.append(jrVar4.f402643m);
                m2.j("MicroMsg.CardHomePageNewUI", sb6.toString(), null);
                jr jrVar5 = aVarV.f346966f;
                kotlin.jvm.internal.o.d(jrVar5);
                if (kotlin.jvm.internal.o.b("weixin://mktcard/cert", jrVar5.f402643m)) {
                    Intent intent2 = new Intent(cardHomePageNewUI, (Class<?>) CardTicketListUI.class);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent2);
                    Collections.reverse(arrayList2);
                    ie0.a.d(cardHomePageNewUI, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$initView$3", "onItemClick", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    cardHomePageNewUI.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(cardHomePageNewUI, "com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$initView$3", "onItemClick", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    cardHomePageNewUI.H = true;
                }
            }
            jr jrVar6 = aVarV.f346966f;
            kotlin.jvm.internal.o.d(jrVar6);
            jrVar6.f402645o = 0;
            jr jrVar7 = aVarV.f346966f;
            kotlin.jvm.internal.o.d(jrVar7);
            jrVar7.f402644n = 0;
            c cVar2 = cardHomePageNewUI.f89807n;
            if (cVar2 != null) {
                cVar2.notifyItemChanged(i16);
            } else {
                kotlin.jvm.internal.o.o("mHomePageAdapter");
                throw null;
            }
        }
    }
}
