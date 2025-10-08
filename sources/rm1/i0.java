package rm1;

import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.card.ui.v2.CardInvalidTicketListUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.os4;

/* loaded from: classes4.dex */
public final class i0 implements me1.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardInvalidTicketListUI f347008a;

    public i0(CardInvalidTicketListUI cardInvalidTicketListUI) {
        this.f347008a = cardInvalidTicketListUI;
    }

    @Override // me1.o
    public final boolean a(RecyclerView recyclerView, View view, int i16, long j16) throws Resources.NotFoundException {
        m2.j("MicroMsg.CardInvalidTicketListUI", "long click item", null);
        CardInvalidTicketListUI cardInvalidTicketListUI = this.f347008a;
        w0 w0VarV = cardInvalidTicketListUI.P6().v(i16);
        if (w0VarV == null || w0VarV.f347101a != 2) {
            return false;
        }
        os4 os4Var = w0VarV.f347104d;
        kotlin.jvm.internal.o.d(view);
        if (os4Var == null) {
            cardInvalidTicketListUI.getClass();
            return false;
        }
        o55.r rVar = new o55.r(cardInvalidTicketListUI.getContext(), view);
        rVar.f316747u = new k0(cardInvalidTicketListUI);
        rVar.f316750x = new l0(cardInvalidTicketListUI, os4Var);
        Point pointA = um1.b0.a(view);
        rVar.n(pointA.x, pointA.y);
        return false;
    }
}
