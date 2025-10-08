package hg3;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.widget.BizProfileServiceInfoDrawer;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import oh5.f0;
import rd5.t0;
import rd5.u0;
import wq4.yk;

/* loaded from: classes9.dex */
public class u implements z, c65.b, di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final Context f261503d;

    /* renamed from: e, reason: collision with root package name */
    public String f261504e;

    /* renamed from: f, reason: collision with root package name */
    public final List f261505f;

    /* renamed from: g, reason: collision with root package name */
    public int f261506g;

    /* renamed from: h, reason: collision with root package name */
    public long f261507h;

    /* renamed from: i, reason: collision with root package name */
    public Intent f261508i;

    /* renamed from: m, reason: collision with root package name */
    public pg3.f f261509m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.plugin.profile.ui.tab.v f261510n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f261511o;

    /* renamed from: p, reason: collision with root package name */
    public final CopyOnWriteArraySet f261512p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f261513q;

    public u(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f261503d = context;
        this.f261504e = "";
        this.f261505f = new ArrayList();
        this.f261511o = true;
        this.f261512p = new CopyOnWriteArraySet();
    }

    public final int a(pg3.f fVar) throws Resources.NotFoundException {
        int measuredHeight;
        RecyclerView recyclerView = fVar.g().getRecyclerView();
        c2 adapter = recyclerView.getAdapter();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (adapter == null || layoutManager == null) {
            measuredHeight = 0;
        } else {
            int itemCount = adapter.getItemCount();
            measuredHeight = 0;
            for (int i16 = 0; i16 < itemCount; i16++) {
                View viewFindViewByPosition = layoutManager.findViewByPosition(i16);
                if (viewFindViewByPosition != null) {
                    measuredHeight += viewFindViewByPosition.getMeasuredHeight();
                }
            }
        }
        FrameLayout frameLayout = fVar.f327108h;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("headerLayout");
            throw null;
        }
        int measuredHeight2 = frameLayout.getMeasuredHeight();
        if (measuredHeight2 == 0) {
            FrameLayout frameLayout2 = fVar.f327108h;
            if (frameLayout2 == null) {
                kotlin.jvm.internal.o.o("headerLayout");
                throw null;
            }
            measuredHeight2 = is4.a.f(frameLayout2.getContext(), R.dimen.f36543dn);
        }
        int i17 = measuredHeight + measuredHeight2;
        Point pointB = nk.b(a3.f181960a);
        int i18 = pointB.x;
        int i19 = pointB.y;
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!z16) {
            if (i19 >= i18) {
                i18 = i19;
            }
            i19 = i18;
        }
        Context context = this.f261503d;
        int iH = nk.h(context);
        return Math.max((int) (i19 * 0.25f), (((i19 - iH) - nk.g(context)) - i17) + iH);
    }

    public void d() {
        if (!this.f261513q) {
            m2.j("MicroMsg.BizProfileServiceInfoDrawerPresenter", "onDetach: cannot detach when have not attached", null);
            return;
        }
        this.f261513q = false;
        CopyOnWriteArraySet copyOnWriteArraySet = this.f261512p;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c65.a) it.next()).dead();
        }
        copyOnWriteArraySet.clear();
        m2.j("MicroMsg.BizProfileServiceInfoDrawerPresenter", "set upContinue false", null);
        this.f261511o = true;
        m2.j("MicroMsg.BizProfileServiceInfoDrawerPresenter", "set downContinue true", null);
        pg3.f fVar = this.f261509m;
        RefreshLoadMoreLayout refreshLoadMoreLayoutG = fVar != null ? fVar.g() : null;
        if (refreshLoadMoreLayoutG != null) {
            refreshLoadMoreLayoutG.setHasBottomMore(true);
        }
        pg3.f fVar2 = this.f261509m;
        RecyclerView recyclerView = fVar2 != null ? fVar2.g().getRecyclerView() : null;
        if (recyclerView != null) {
            recyclerView.setLayoutFrozen(true);
        }
        pg3.f fVar3 = this.f261509m;
        RefreshLoadMoreLayout refreshLoadMoreLayoutG2 = fVar3 != null ? fVar3.g() : null;
        if (refreshLoadMoreLayoutG2 != null) {
            refreshLoadMoreLayoutG2.setActionCallback(null);
        }
        this.f261509m = null;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        yk serviceInfo = (yk) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(serviceInfo, "serviceInfo");
        String str = this.f261504e;
        int i16 = this.f261506g;
        long j16 = this.f261507h;
        Intent intent = this.f261508i;
        if (intent == null) {
            kotlin.jvm.internal.o.o("intent");
            throw null;
        }
        fg3.g.b(str, 1100, i16, j16, intent);
        m2.j("MicroMsg.BizProfileServiceInfoDrawerPresenter", "onClick serviceInfo.type:%d", Integer.valueOf(serviceInfo.f415285e));
        u0 u0Var = t0.f344539d;
        s sVar = new s(serviceInfo, this, iIntValue, iIntValue2);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(sVar, 250L, false);
        pg3.f fVar = this.f261509m;
        if (fVar != null) {
            BizProfileServiceInfoDrawer bizProfileServiceInfoDrawerH = fVar.h();
            if (bizProfileServiceInfoDrawerH.q()) {
                bizProfileServiceInfoDrawerH.n(true);
            }
        }
        return f0.f319900a;
    }

    @Override // c65.b
    public void keep(c65.a aVar) {
        this.f261512p.add(aVar);
    }
}
