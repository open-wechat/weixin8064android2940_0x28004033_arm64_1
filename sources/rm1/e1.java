package rm1;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.card.ui.CardDetailUI;
import com.tencent.mm.plugin.card.ui.v2.CardTicketListUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.os4;
import wq4.ps4;
import wq4.qr;
import wq4.u84;

/* loaded from: classes4.dex */
public final class e1 implements me1.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardTicketListUI f346993a;

    public e1(CardTicketListUI cardTicketListUI) {
        this.f346993a = cardTicketListUI;
    }

    @Override // me1.n
    public final void a(RecyclerView recyclerView, View view, int i16, long j16) throws ClassNotFoundException {
        qr qrVar;
        u84 u84Var;
        qr qrVar2;
        m2.j("MicroMsg.CardTicketListUI", "click item", null);
        CardTicketListUI cardTicketListUI = this.f346993a;
        v0 v0Var = cardTicketListUI.f89840n;
        if (v0Var == null) {
            kotlin.jvm.internal.o.o("mTicketAdapter");
            throw null;
        }
        w0 w0VarV = v0Var.v(i16);
        if (w0VarV != null) {
            int i17 = w0VarV.f347101a;
            if (i17 == 1) {
                ps4 ps4Var = w0VarV.f347103c;
                if (ps4Var != null) {
                    int i18 = ps4Var.f407607g;
                    if (i18 == 1) {
                        um1.d.j(cardTicketListUI, ps4Var.f407608h, 0);
                    } else if (i18 == 2 && (qrVar = ps4Var.f407609i) != null) {
                        um1.d.f(qrVar.f408458d, qrVar.f408459e, qrVar.f408460f);
                    }
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16322, 7);
                return;
            }
            if (i17 != 2) {
                if (i17 == 3 && (u84Var = w0VarV.f347105e) != null) {
                    int i19 = u84Var.f411407g;
                    if (i19 == 1) {
                        um1.d.j(cardTicketListUI, u84Var.f411408h, 0);
                        cardTicketListUI.f89851y = true;
                        return;
                    }
                    if (i19 == 2 && (qrVar2 = u84Var.f411409i) != null) {
                        b5 b5Var = (b5) bv4.n0.c(b5.class);
                        j11.w0 w0Var = new j11.w0();
                        w0Var.f275950a = qrVar2.f408458d;
                        w0Var.f275960f = qrVar2.f408459e;
                        w0Var.f275956d = qrVar2.f408460f;
                        w0Var.f275967k = 1028;
                        w0Var.K = cardTicketListUI.A;
                        ((oc) b5Var).Ia(cardTicketListUI, w0Var);
                        return;
                    }
                    return;
                }
                return;
            }
            os4 os4Var = w0VarV.f347104d;
            if (os4Var != null) {
                String user_card_id = os4Var.f406771d;
                kotlin.jvm.internal.o.f(user_card_id, "user_card_id");
                cardTicketListUI.getClass();
                m2.j("MicroMsg.CardTicketListUI", "go to card detail: %s", user_card_id);
                Intent intent = new Intent(cardTicketListUI.getContext(), (Class<?>) CardDetailUI.class);
                intent.putExtra("key_card_id", user_card_id);
                intent.addFlags(131072);
                intent.putExtra("key_from_scene", 3);
                cardTicketListUI.startActivityForResult(intent, 256);
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.c(16322, 10);
                Object[] objArr = new Object[5];
                objArr[0] = Integer.valueOf(os4Var.f406775h);
                String user_card_id2 = os4Var.f406771d;
                objArr[1] = user_card_id2;
                v0 v0Var2 = cardTicketListUI.f89840n;
                if (v0Var2 == null) {
                    kotlin.jvm.internal.o.o("mTicketAdapter");
                    throw null;
                }
                kotlin.jvm.internal.o.f(user_card_id2, "user_card_id");
                objArr[2] = Integer.valueOf(v0Var2.w(user_card_id2, os4Var.f406775h));
                objArr[3] = 1;
                objArr[4] = Integer.valueOf(cardTicketListUI.f89846t);
                g0Var.c(16326, objArr);
            }
        }
    }
}
