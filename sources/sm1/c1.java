package sm1;

import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI;

/* loaded from: classes4.dex */
public final class c1 implements me1.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HistoryCardListUI f357332a;

    public c1(HistoryCardListUI historyCardListUI) {
        this.f357332a = historyCardListUI;
    }

    @Override // me1.o
    public final boolean a(RecyclerView recyclerView, View view, int i16, long j16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.d(view);
        HistoryCardListUI historyCardListUI = this.f357332a;
        j jVar = historyCardListUI.f90045p;
        if (jVar == null) {
            kotlin.jvm.internal.o.o("mHistoryCardListAdapter");
            throw null;
        }
        a aVarV = jVar.v(i16);
        if (aVarV == null) {
            return false;
        }
        int i17 = aVarV.f357317a;
        if (i17 != 3 && i17 != 4 && i17 != 5) {
            return false;
        }
        o55.r rVar = new o55.r(historyCardListUI.getContext(), view);
        rVar.f316747u = new g1(historyCardListUI);
        rVar.f316750x = new h1(historyCardListUI, aVarV, i16);
        Point pointA = um1.b0.a(view);
        rVar.n(pointA.x, pointA.y);
        return false;
    }
}
