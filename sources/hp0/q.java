package hp0;

import android.content.Context;
import android.content.res.Resources;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.k2;
import androidx.recyclerview.widget.l3;
import com.tencent.maas.base.MJID;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import cp0.v6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.c0;
import ph5.n0;

/* loaded from: classes6.dex */
public final class q extends bp0.f {
    public di5.a I;

    /* renamed from: J, reason: collision with root package name */
    public di5.l f263853J;
    public di5.p K;
    public di5.l L;
    public di5.l M;
    public final oh5.g N;
    public final oh5.g P;
    public final f1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.N = oh5.h.a(new p(this));
        this.P = oh5.h.a(new o(this));
        this.Q = new f1(new v6(12, 0, new l(this), m.f263849d));
    }

    public static final void L(q qVar, int i16, int i17) {
        dp0.j sortAdapter = qVar.getSortAdapter();
        ArrayList arrayList = sortAdapter.f347609d;
        gp0.n nVar = (gp0.n) n0.Y(arrayList, i16);
        if (nVar != null) {
            arrayList.remove(nVar);
            try {
                arrayList.add(i17, nVar);
            } catch (IndexOutOfBoundsException e16) {
                m2.e("SortSegmentsPanel", String.valueOf(e16.getStackTrace()), null);
            }
        }
        sortAdapter.notifyItemMoved(i16, i17);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dp0.j getSortAdapter() {
        return (dp0.j) ((oh5.n) this.P).getValue();
    }

    private final RecyclerView getSortRv() {
        Object value = ((oh5.n) this.N).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (RecyclerView) value;
    }

    @Override // bp0.f
    public boolean D() {
        return false;
    }

    public final void M(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        Iterator it = getSortAdapter().f347609d.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else if (kotlin.jvm.internal.o.b(((gp0.n) it.next()).f255126a, segmentID)) {
                break;
            } else {
                i16++;
            }
        }
        Integer numValueOf = Integer.valueOf(i16);
        if (!(numValueOf.intValue() != -1)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            getSortAdapter().x(numValueOf.intValue(), null);
        }
    }

    public final void N(List list) {
        kotlin.jvm.internal.o.g(list, "list");
        getSortAdapter().w(list);
    }

    public final void O(oq0.g coverThumbnailProvider) {
        kotlin.jvm.internal.o.g(coverThumbnailProvider, "coverThumbnailProvider");
        int i16 = 0;
        for (Object obj : getSortAdapter().f347609d) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            gp0.n nVar = (gp0.n) obj;
            if (nVar.f255127b == null) {
                getSortAdapter().v(i16, gp0.n.a(nVar, null, coverThumbnailProvider.d(nVar.f255126a), 0, false, false, 29, null));
            }
            i16 = i17;
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.f45296dg2, bodyContainerLayout);
    }

    public final di5.a getOnAttached() {
        return this.I;
    }

    public final di5.l getOnItemGrabbed() {
        return this.L;
    }

    public final di5.l getOnItemReleased() {
        return this.M;
    }

    public final di5.l getOnSegmentClicked() {
        return this.f263853J;
    }

    public final di5.p getOnSegmentSwitch() {
        return this.K;
    }

    @Override // bp0.f
    public String getToolbarTitle() throws Resources.NotFoundException {
        String string = js4.m.a(getContext()).getString(R.string.lla);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void p() {
        di5.a aVar = this.I;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void setOnAttached(di5.a aVar) {
        this.I = aVar;
    }

    public final void setOnItemGrabbed(di5.l lVar) {
        this.L = lVar;
    }

    public final void setOnItemReleased(di5.l lVar) {
        this.M = lVar;
    }

    public final void setOnSegmentClicked(di5.l lVar) {
        this.f263853J = lVar;
    }

    public final void setOnSegmentSwitch(di5.p pVar) {
        this.K = pVar;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void u(com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q panel) {
        kotlin.jvm.internal.o.g(panel, "panel");
        Resources resourcesA = js4.m.a(getContext());
        RecyclerView sortRv = getSortRv();
        sortRv.setLayoutManager(new LinearLayoutManager(sortRv.getContext(), 0, false));
        k2 itemAnimator = sortRv.getItemAnimator();
        l3 l3Var = itemAnimator instanceof l3 ? (l3) itemAnimator : null;
        if (l3Var != null) {
            l3Var.f7827g = false;
        }
        sortRv.N(new wo0.c(resourcesA.getDimensionPixelSize(R.dimen.f36550dv), resourcesA.getDimensionPixelSize(R.dimen.f36518cz), resourcesA.getDimensionPixelSize(R.dimen.f36518cz), 0, 0, wo0.f.f394095f, 24, null));
        sortRv.setAdapter(getSortAdapter());
        this.Q.h(getSortRv());
    }
}
