package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class d7 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ h7 f111537d;

    public d7(h7 h7Var) {
        this.f111537d = h7Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) throws JSONException {
        if (z16) {
            h7 h7Var = this.f111537d;
            c6 c6Var = h7Var.P;
            WxRecyclerView wxRecyclerView = c6Var != null ? c6Var.f111411e : null;
            if (wxRecyclerView != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(wxRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                wxRecyclerView.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            MMProcessBar mMProcessBar = h7Var.M;
            if (mMProcessBar != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(mMProcessBar, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                mMProcessBar.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(mMProcessBar, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TabLayout tabLayout = h7Var.Q;
            if (tabLayout == null) {
                kotlin.jvm.internal.o.o("tabLayout");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(tabLayout, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            tabLayout.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(tabLayout, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ViewPager viewPager = h7Var.R;
            if (viewPager == null) {
                kotlin.jvm.internal.o.o("viewPager");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewPager, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewPager.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewPager, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = h7Var.S;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("divider");
                throw null;
            }
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = h7Var.T;
            if (textView == null) {
                kotlin.jvm.internal.o.o("tvCancel");
                throw null;
            }
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(textView, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(textView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSearchMusicWidget", "switchToSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int i16 = 0;
            for (Object obj : h7Var.X) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                ((p62.u1) obj).getMusicRv().setNestedScrollingEnabled(false);
                i16 = i17;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 3);
            if (qb2.nc.f334681a.x()) {
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa.L6((pp2.qa) mVarC, yc2.i4.J1, jSONObject.toString(), null, 4, null);
            } else {
                bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                pp2.qa qaVar = (pp2.qa) mVarC2;
                yc2.a1 a1Var = yc2.a1.f433727e;
                pp2.qa.wf(qaVar, 48L, jSONObject.toString(), null, 4, null);
            }
        }
    }
}
