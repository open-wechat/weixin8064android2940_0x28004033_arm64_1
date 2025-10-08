package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.profile.BizContactInfoDialogFragment;
import com.tencent.mm.plugin.finder.biz.FinderBizProfileLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.ui.BizProfileTimelineUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class u5 extends UIComponent implements pp2.z4 {

    /* renamed from: d, reason: collision with root package name */
    public DialogFragment f127978d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f127979e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void B3() {
        androidx.lifecycle.m1 m1Var = this.f127978d;
        kk1.n nVar = m1Var instanceof kk1.n ? (kk1.n) m1Var : null;
        if (nVar != null) {
            VASCommonFragment vASCommonFragment = ((BizContactInfoDialogFragment) nVar).f88634g;
            if (vASCommonFragment == null) {
                kotlin.jvm.internal.o.o("profileFragment");
                throw null;
            }
            VASActivity vASActivity = vASCommonFragment.f197740p;
            if (vASActivity != null) {
                vASActivity.finish();
            }
        }
        this.f127978d = null;
    }

    public final void C3(MMActivity activity, Intent intent, w65.d dVar, int i16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(intent, "intent");
        DialogFragment dialogFragmentAa = ((av.o) ((yt.a3) bv4.n0.c(yt.a3.class))).aa(activity, intent, dVar, i16);
        this.f127978d = dialogFragmentAa;
        dialogFragmentAa.setMenuVisibility(false);
        if (dVar != null) {
            dVar.c(true, true, 0);
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).d1(this.f127978d);
        DialogFragment dialogFragment = this.f127978d;
        if (dialogFragment != null) {
            dialogFragment.show(activity.getSupportFragmentManager(), "BizContactInfoDialogFragment");
        }
    }

    public final void D3(sf2.j5 feed) {
        ArrayList dataList;
        kotlin.jvm.internal.o.g(feed, "feed");
        Activity context = getContext();
        BizProfileTimelineUI bizProfileTimelineUI = context instanceof BizProfileTimelineUI ? (BizProfileTimelineUI) context : null;
        if (bizProfileTimelineUI == null) {
            return;
        }
        d32.e0 e0Var = bizProfileTimelineUI.f103328u;
        if (e0Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        BaseFeedLoader baseFeedLoader = e0Var.f101244s;
        FinderBizProfileLoader finderBizProfileLoader = baseFeedLoader instanceof FinderBizProfileLoader ? (FinderBizProfileLoader) baseFeedLoader : null;
        if (feed instanceof BaseFinderFeed) {
            int i16 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd().I;
        }
        if (finderBizProfileLoader == null || (dataList = finderBizProfileLoader.getDataList()) == null) {
            return;
        }
        Iterator it = dataList.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i17 = -1;
                break;
            } else {
                if (((sf2.j5) it.next()).getItemId() == feed.getItemId()) {
                    break;
                } else {
                    i17++;
                }
            }
        }
        if (i17 == -1) {
            if (this.f127979e == null) {
                this.f127979e = tw4.e1.P(getContext(), "", getString(R.string.ggc), false, false, null);
            }
            finderBizProfileLoader.f97286p.add(new t5(this, feed));
            BaseFeedLoader.requestLoadMore$default(finderBizProfileLoader, false, 1, null);
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f127979e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f127979e = null;
        d32.f0 f0Var = bizProfileTimelineUI.f103329v;
        if (f0Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = f0Var.getRecyclerView().getLayoutManager();
        if (layoutManager != null) {
            FinderLinearLayoutManager finderLinearLayoutManager = (FinderLinearLayoutManager) layoutManager;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(finderLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderBizProfileDrawerUIC", "tryScrollToFeed", "(Lcom/tencent/mm/plugin/finder/model/RVFeed;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBizProfileDrawerUIC", "tryScrollToFeed", "(Lcom/tencent/mm/plugin/finder/model/RVFeed;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        DialogFragment dialogFragment = this.f127978d;
        if (!(dialogFragment != null ? dialogFragment.isVisible() : false)) {
            return super.onBackPressed();
        }
        B3();
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f127978d = null;
    }
}
