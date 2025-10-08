package rm1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.g4;
import wq4.er;

/* loaded from: classes4.dex */
public final class w implements me1.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardHomePageNewUI f347100a;

    public w(CardHomePageNewUI cardHomePageNewUI) {
        this.f347100a = cardHomePageNewUI;
    }

    @Override // me1.o
    public final boolean a(RecyclerView recyclerView, View view, int i16, long j16) {
        CardHomePageNewUI cardHomePageNewUI = this.f347100a;
        c cVar = cardHomePageNewUI.f89807n;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("mHomePageAdapter");
            throw null;
        }
        a aVarV = cVar.v(i16);
        if (aVarV != null) {
            m2.j("MicroMsg.CardHomePageNewUI", "long click type: %s", Integer.valueOf(aVarV.f346962b));
            if (aVarV.f346962b == 2) {
                AppCompatActivity context = cardHomePageNewUI.getContext();
                LayoutInflater.from(context);
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) context, 1, false);
                g4 g4Var = new g4(context);
                new g4(context);
                t tVar = new t(cardHomePageNewUI);
                v vVar = new v(cardHomePageNewUI, aVarV, i16);
                g4Var.clear();
                g4 g4Var2 = new g4(context);
                tVar.onCreateMMMenu(g4Var2);
                if (g4Var2.z()) {
                    m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
                } else {
                    i1Var.f198461i = tVar;
                    i1Var.f198469q = vVar;
                    i1Var.f198453d = null;
                    i1Var.E = null;
                    i1Var.u();
                }
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                er erVar = aVarV.f346961a;
                kotlin.jvm.internal.o.d(erVar);
                g0Var.c(16324, 2, erVar.f398414d, 0, 0, 7, Integer.valueOf(i16), Integer.valueOf(cardHomePageNewUI.F));
            }
        }
        return false;
    }
}
