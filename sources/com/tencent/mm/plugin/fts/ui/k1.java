package com.tencent.mm.plugin.fts.ui;

import android.os.Looper;
import android.view.View;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ListView;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashSet;
import wq4.gk0;
import wq4.ot4;
import wq4.x46;

/* loaded from: classes9.dex */
public final class k1 extends c0 implements is2.j {

    /* renamed from: q */
    public final int f129793q;

    /* renamed from: r */
    public final int f129794r;

    /* renamed from: s */
    public final oh5.g f129795s;

    /* renamed from: t */
    public final q3 f129796t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(t0 ftsBaseUIComponent, int i16, int i17) {
        super(ftsBaseUIComponent);
        kotlin.jvm.internal.o.g(ftsBaseUIComponent, "ftsBaseUIComponent");
        this.f129793q = i16;
        this.f129794r = i17;
        this.f129795s = oh5.h.a(new j1(this));
        this.f129796t = new q3(Looper.getMainLooper());
    }

    @Override // is2.j
    public void a(is2.k kVar, String str, boolean z16) {
        p(((is2.k) ((oh5.n) this.f129795s).getValue()).j(0));
        notifyDataSetChanged();
        l(this.f129714g, true);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public js2.g d(int i16) {
        js2.g gVarB = ((is2.k) ((oh5.n) this.f129795s).getValue()).b(i16);
        kotlin.jvm.internal.o.f(gVarB, "createDataItem(...)");
        return gVarB;
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void f() {
        ((is2.k) ((oh5.n) this.f129795s).getValue()).g(this.f129715h, this.f129796t, new HashSet(), 0L);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public boolean k(View view, js2.g gVar, boolean z16) {
        return ((is2.k) ((oh5.n) this.f129795s).getValue()).f(view, gVar, z16);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0, android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        String str;
        super.onScroll(absListView, i16, i17, i18);
        t0 t0Var = this.f129711d;
        if (t0Var instanceof FTSBizDetailUI) {
            kotlin.jvm.internal.o.e(t0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.fts.ui.FTSBizDetailUI");
            FTSBizDetailUI fTSBizDetailUI = (FTSBizDetailUI) t0Var;
            kotlin.jvm.internal.o.e(absListView, "null cannot be cast to non-null type android.widget.ListView");
            ListView listView = (ListView) absListView;
            int headerViewsCount = listView.getHeaderViewsCount();
            k1 k1Var = fTSBizDetailUI.f129630r;
            ot4 ot4Var = fTSBizDetailUI.f129638z;
            if (k1Var == null || ot4Var == null) {
                return;
            }
            View view = fTSBizDetailUI.f129633u;
            if (view != null && listView.getLastVisiblePosition() >= k1Var.f129714g + headerViewsCount && view.getVisibility() == 0 && fTSBizDetailUI.E == 1) {
                int iK = is4.a.k(fTSBizDetailUI);
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                if (view.getMeasuredHeight() + iArr[1] <= iK) {
                    fTSBizDetailUI.E = 2;
                    fTSBizDetailUI.a7(ot4Var, 2);
                }
            }
            LinearLayout linearLayout = fTSBizDetailUI.f129635w;
            if (linearLayout == null || listView.getLastVisiblePosition() < k1Var.f129714g + headerViewsCount || linearLayout.getVisibility() != 0) {
                return;
            }
            int iK2 = is4.a.k(fTSBizDetailUI);
            int childCount = linearLayout.getChildCount();
            for (int i19 = 0; i19 < childCount; i19++) {
                View childAt = linearLayout.getChildAt(i19);
                int[] iArr2 = new int[2];
                childAt.getLocationOnScreen(iArr2);
                int measuredHeight = childAt.getMeasuredHeight() + iArr2[1];
                Object tag = childAt.getTag();
                kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FTSRelatedSugItem");
                gk0 gk0Var = (gk0) tag;
                if (measuredHeight <= iK2) {
                    HashSet hashSet = fTSBizDetailUI.D;
                    x46 x46Var = gk0Var.f399997d;
                    if (x46Var == null || (str = x46Var.f414010e) == null) {
                        str = "";
                    }
                    if (hashSet.add(str)) {
                        fTSBizDetailUI.Z6(gk0Var, ot4Var, 2);
                    }
                }
            }
        }
    }
}
