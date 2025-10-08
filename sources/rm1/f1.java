package rm1;

import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.card.ui.v2.CardTicketListUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.os4;

/* loaded from: classes4.dex */
public final class f1 implements me1.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardTicketListUI f347000a;

    public f1(CardTicketListUI cardTicketListUI) {
        this.f347000a = cardTicketListUI;
    }

    @Override // me1.o
    public final boolean a(RecyclerView recyclerView, View view, int i16, long j16) throws Resources.NotFoundException {
        m2.j("MicroMsg.CardTicketListUI", "long click item", null);
        CardTicketListUI cardTicketListUI = this.f347000a;
        v0 v0Var = cardTicketListUI.f89840n;
        if (v0Var == null) {
            kotlin.jvm.internal.o.o("mTicketAdapter");
            throw null;
        }
        w0 w0VarV = v0Var.v(i16);
        if (w0VarV != null) {
            os4 os4Var = w0VarV.f347104d;
            if (w0VarV.f347101a == 2) {
                kotlin.jvm.internal.o.d(view);
                if (os4Var != null) {
                    o55.r rVar = new o55.r(cardTicketListUI.getContext(), view);
                    rVar.f316747u = new h1(cardTicketListUI);
                    rVar.f316750x = new i1(cardTicketListUI, os4Var);
                    Point pointA = um1.b0.a(view);
                    rVar.n(pointA.x, pointA.y);
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    Object[] objArr = new Object[5];
                    objArr[0] = Integer.valueOf(os4Var.f406775h);
                    String user_card_id = os4Var.f406771d;
                    objArr[1] = user_card_id;
                    v0 v0Var2 = cardTicketListUI.f89840n;
                    if (v0Var2 == null) {
                        kotlin.jvm.internal.o.o("mTicketAdapter");
                        throw null;
                    }
                    kotlin.jvm.internal.o.f(user_card_id, "user_card_id");
                    objArr[2] = Integer.valueOf(v0Var2.w(user_card_id, os4Var.f406775h));
                    objArr[3] = 2;
                    objArr[4] = Integer.valueOf(cardTicketListUI.f89846t);
                    g0Var.c(16326, objArr);
                } else {
                    cardTicketListUI.getClass();
                }
            }
        }
        return false;
    }
}
