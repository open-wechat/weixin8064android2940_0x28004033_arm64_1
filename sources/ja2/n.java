package ja2;

import android.content.res.AssetManager;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.widget.b8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import qb2.h4;
import s65.i2;
import s65.k2;
import s65.x5;
import wq4.cg1;
import wq4.nj0;
import x52.nl;
import zd2.d4;

/* loaded from: classes3.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f278877d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f278878e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Long f278879f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f278880g;

    public n(o oVar, Long l16, Long l17, boolean z16) {
        this.f278877d = oVar;
        this.f278878e = l16;
        this.f278879f = l17;
        this.f278880g = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oh5.f0 f0Var;
        nj0 nj0Var;
        LinkedList list;
        Object obj;
        Long l16;
        o oVar = this.f278877d;
        int right = oVar.f278904x.getRight() + oVar.f278886f;
        int left = (oVar.f278903w.getLeft() - lk.a(oVar.f278881a.getContext(), 8)) - lk.a(oVar.f278881a.getContext(), 6);
        if (oVar.f278894n.getMeasuredWidth() <= 0) {
            int i16 = oVar.f278886f;
        } else {
            oVar.f278894n.getMeasuredWidth();
        }
        Long l17 = this.f278878e;
        if (l17 == null || (l16 = this.f278879f) == null) {
            f0Var = null;
        } else {
            long jLongValue = l16.longValue();
            long jLongValue2 = l17.longValue();
            long j16 = jLongValue + jLongValue2;
            m2.j(oVar.f278883c, "updateBattleBar: rewardTotal:" + j16 + ", self.wecoinHot:" + jLongValue2, null);
            View view = oVar.f278893m;
            MMPAGView mMPAGView = oVar.f278894n;
            View view2 = oVar.f278881a;
            if (j16 == 0) {
                ViewGroup.LayoutParams layoutParams = mMPAGView.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(((nk.b(view2.getContext()).x / 2) - oVar.f278888h) - lk.a(view2.getContext(), 8));
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams2).setMarginStart((nk.b(view2.getContext()).x / 2) - oVar.f278888h);
            } else {
                float f16 = (jLongValue2 / j16) * nk.b(view2.getContext()).x;
                float f17 = right;
                if (f16 < f17) {
                    f16 = f17;
                }
                float f18 = left;
                if (f16 > f18) {
                    f16 = f18;
                }
                ViewGroup.LayoutParams layoutParams3 = mMPAGView.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                int i17 = (int) (f16 - oVar.f278888h);
                ((ViewGroup.MarginLayoutParams) layoutParams3).setMarginEnd(((nk.b(view2.getContext()).x - (oVar.f278888h * 2)) - i17) - lk.a(view2.getContext(), 8));
                ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams4).setMarginStart(i17);
            }
            oVar.f278889i.requestLayout();
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null && this.f278880g) {
            ViewGroup.LayoutParams layoutParams5 = oVar.f278894n.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            View view3 = oVar.f278881a;
            ((ViewGroup.MarginLayoutParams) layoutParams5).setMarginEnd(((nk.b(view3.getContext()).x / 2) - oVar.f278888h) - lk.a(view3.getContext(), 8));
            ViewGroup.LayoutParams layoutParams6 = oVar.f278893m.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams6, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams6).setMarginStart((nk.b(view3.getContext()).x / 2) - oVar.f278888h);
            oVar.f278889i.requestLayout();
        }
        h4 h4Var = ((d4) ((b8) oVar.f278882b).a().a(d4.class)).Y;
        if (h4Var != null) {
            cg1 cg1Var = h4Var.f334445l;
            if (cg1Var == null || (list = cg1Var.getList(1)) == null) {
                nj0Var = null;
            } else {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    Object next = it.next();
                    if (((nj0) next).getInteger(2) == 1) {
                        obj = next;
                        break;
                    }
                }
                nj0Var = (nj0) obj;
            }
            long j17 = nj0Var != null ? nj0Var.getLong(0) : 0L;
            View view4 = oVar.f278905y;
            View view5 = oVar.f278881a;
            MMPAGView mMPAGView2 = oVar.f278894n;
            if (j17 > 0) {
                ViewGroup.LayoutParams layoutParams7 = mMPAGView2.getLayoutParams();
                layoutParams7.width = oVar.f278887g;
                mMPAGView2.setLayoutParams(layoutParams7);
                k2 k2Var = k2.f352543a;
                i2[] i2VarArr = i2.f352507d;
                mMPAGView2.o(nl.f420402a.a(x5.R));
                AssetManager assets = view5.getContext().getAssets();
                kotlin.jvm.internal.o.f(assets, "getAssets(...)");
                mMPAGView2.k(assets, oVar.f278885e);
                mMPAGView2.setRepeatCount(0);
                mMPAGView2.g();
                oVar.h(true);
                if (view4 == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "setSuperFansBarStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "setSuperFansBarStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ViewGroup.LayoutParams layoutParams8 = mMPAGView2.getLayoutParams();
            layoutParams8.width = oVar.f278886f;
            mMPAGView2.setLayoutParams(layoutParams8);
            k2 k2Var2 = k2.f352543a;
            i2[] i2VarArr2 = i2.f352507d;
            mMPAGView2.o(nl.f420402a.a(x5.Q));
            AssetManager assets2 = view5.getContext().getAssets();
            kotlin.jvm.internal.o.f(assets2, "getAssets(...)");
            mMPAGView2.k(assets2, oVar.f278884d);
            mMPAGView2.setRepeatCount(0);
            mMPAGView2.g();
            oVar.h(false);
            if (view4 == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "setNormalBarStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/mic/pk/widget/FinderLiveBattleCustomBarWidget", "setNormalBarStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
