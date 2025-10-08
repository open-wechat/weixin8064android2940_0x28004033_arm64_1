package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import wq4.cr4;

/* loaded from: classes2.dex */
public final class qe implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ ue f127504d;

    /* renamed from: e */
    public final /* synthetic */ TextView f127505e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.h0 f127506f;

    /* renamed from: g */
    public final /* synthetic */ View f127507g;

    /* renamed from: h */
    public final /* synthetic */ View f127508h;

    /* renamed from: i */
    public final /* synthetic */ BaseFinderFeed f127509i;

    /* renamed from: m */
    public final /* synthetic */ String f127510m;

    public qe(ue ueVar, TextView textView, kotlin.jvm.internal.h0 h0Var, View view, View view2, BaseFinderFeed baseFinderFeed, String str) {
        this.f127504d = ueVar;
        this.f127505e = textView;
        this.f127506f = h0Var;
        this.f127507g = view;
        this.f127508h = view2;
        this.f127509i = baseFinderFeed;
        this.f127510m = str;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws Resources.NotFoundException {
        String string;
        cr4 cr4Var = (cr4) obj;
        String str = this.f127510m;
        kotlin.jvm.internal.h0 h0Var = this.f127506f;
        oh5.f0 f0Var = null;
        ue ueVar = this.f127504d;
        if (cr4Var != null) {
            ueVar.f128013n = cr4Var;
            q80.t0 t0Var = (q80.t0) bv4.n0.c(q80.t0.class);
            BaseFinderFeed baseFinderFeed = this.f127509i;
            long itemId = baseFinderFeed.getItemId();
            ((p80.k0) t0Var).getClass();
            cm3.i iVarA = xl3.d.a(itemId);
            boolean z16 = iVarA != null ? iVarA.f25300y : false;
            q80.t0 t0Var2 = (q80.t0) bv4.n0.c(q80.t0.class);
            long itemId2 = baseFinderFeed.getItemId();
            ((p80.k0) t0Var2).getClass();
            cm3.i iVarA2 = xl3.d.a(itemId2);
            String str2 = iVarA2 != null ? iVarA2.f25284i : null;
            q80.t0 t0Var3 = (q80.t0) bv4.n0.c(q80.t0.class);
            long itemId3 = baseFinderFeed.getItemId();
            ((p80.k0) t0Var3).getClass();
            cm3.i iVarA3 = xl3.d.a(itemId3);
            String str3 = iVarA3 != null ? iVarA3.f25285j : null;
            if (!TextUtils.isEmpty(cr4Var.getString(0))) {
                cr4 cr4Var2 = ueVar.f128013n;
                if (cr4Var2 == null || (string = cr4Var2.getString(0)) == null) {
                    string = "";
                }
            } else if (!TextUtils.isEmpty(cr4Var.getString(1)) && !TextUtils.isEmpty(cr4Var.getString(2))) {
                string = cr4Var.getString(1) + " - " + cr4Var.getString(2);
                kotlin.jvm.internal.o.d(string);
            } else if (!z16 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                string = str;
            } else {
                string = str2 + " - " + str3;
                kotlin.jvm.internal.o.d(string);
            }
            h0Var.f292782d = string;
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            h0Var.f292782d = str;
        }
        TextView textView = this.f127505e;
        com.tencent.mm.ui.oj.p0(textView.getPaint());
        textView.setText((CharSequence) h0Var.f292782d);
        textView.setTextSize(0, ueVar.getContext().getResources().getDimension(R.dimen.gz));
        textView.requestLayout();
        double d16 = ueVar.f128014o * 0.6d;
        View view = this.f127507g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRingtoneBubbleUIC$onBindView$1", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/OriginalSoundInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRingtoneBubbleUIC$onBindView$1", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/OriginalSoundInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f127508h;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRingtoneBubbleUIC$onBindView$1", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/OriginalSoundInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRingtoneBubbleUIC$onBindView$1", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/OriginalSoundInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View ringtoneBubbleLeftLayout = this.f127508h;
        kotlin.jvm.internal.o.f(ringtoneBubbleLeftLayout, "$ringtoneBubbleLeftLayout");
        if (ueVar.O3(ringtoneBubbleLeftLayout) > d16) {
            ViewGroup.LayoutParams layoutParams = ringtoneBubbleLeftLayout.getLayoutParams();
            layoutParams.width = (int) d16;
            ringtoneBubbleLeftLayout.setLayoutParams(layoutParams);
            ringtoneBubbleLeftLayout.requestLayout();
        }
        float dimension = ueVar.getContext().getResources().getDimension(R.dimen.dv);
        View view3 = this.f127507g;
        kotlin.jvm.internal.o.e(view3, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
        ((RoundedCornerFrameLayout) view3).b(dimension, dimension, dimension, dimension);
        view3.requestLayout();
        ueVar.f128015p.add(ringtoneBubbleLeftLayout);
    }
}
