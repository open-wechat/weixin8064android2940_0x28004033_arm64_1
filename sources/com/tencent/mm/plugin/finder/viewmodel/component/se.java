package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.cr4;

/* loaded from: classes2.dex */
public final class se implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ue f127765d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f127766e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f127767f;

    public se(ue ueVar, BaseFinderFeed baseFinderFeed, c75.s0 s0Var) {
        this.f127765d = ueVar;
        this.f127766e = baseFinderFeed;
        this.f127767f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRingtoneBubbleUIC$onBindView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ue ueVar = this.f127765d;
        cr4 cr4Var = ueVar.f128013n;
        ueVar.R3(this.f127766e, cr4Var != null ? cr4Var.getString(4) : null);
        FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) this.f127767f.n(R.id.ghd);
        kotlin.jvm.internal.o.d(finderFullSeekBarLayout);
        xm2.n9.j(finderFullSeekBarLayout, null, false, 3, null);
        c75.s0 s0Var = this.f127767f;
        Context context = s0Var.f20431e;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null) {
            BaseFinderFeed baseFinderFeed = this.f127766e;
            com.tencent.mm.plugin.finder.assist.a6 a6Var = com.tencent.mm.plugin.finder.assist.a6.f96519a;
            cr4 cr4Var2 = ueVar.f128013n;
            a6Var.d(mMActivity, baseFinderFeed, 4L, false, cr4Var2 != null ? cr4Var2.getString(4) : null, ueVar.f127386f, ueVar.f127387g, s0Var, new re(finderFullSeekBarLayout));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRingtoneBubbleUIC$onBindView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
