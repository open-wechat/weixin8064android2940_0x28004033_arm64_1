package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.cr4;

/* loaded from: classes2.dex */
public final class xe implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ze f128308d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f128309e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f128310f;

    /* renamed from: g */
    public final /* synthetic */ View f128311g;

    /* renamed from: h */
    public final /* synthetic */ TextView f128312h;

    public xe(ze zeVar, BaseFinderFeed baseFinderFeed, c75.s0 s0Var, View view, TextView textView) {
        this.f128308d = zeVar;
        this.f128309e = baseFinderFeed;
        this.f128310f = s0Var;
        this.f128311g = view;
        this.f128312h = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRingtoneUIC$onBindView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ze zeVar = this.f128308d;
        cr4 cr4Var = zeVar.f128494n;
        zeVar.R3(this.f128309e, cr4Var != null ? cr4Var.getString(4) : null);
        FinderFullSeekBarLayout finderFullSeekBarLayout = (FinderFullSeekBarLayout) this.f128310f.n(R.id.ghd);
        kotlin.jvm.internal.o.d(finderFullSeekBarLayout);
        xm2.n9.j(finderFullSeekBarLayout, null, false, 3, null);
        c75.s0 s0Var = this.f128310f;
        Context context = s0Var.f20431e;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null) {
            BaseFinderFeed baseFinderFeed = this.f128309e;
            com.tencent.mm.plugin.finder.assist.a6 a6Var = com.tencent.mm.plugin.finder.assist.a6.f96519a;
            cr4 cr4Var2 = zeVar.f128494n;
            a6Var.d(mMActivity, baseFinderFeed, 4L, (24 & 8) != 0, (24 & 16) != 0 ? "" : cr4Var2 != null ? cr4Var2.getString(4) : null, (24 & 32) != 0 ? "" : null, (24 & 64) != 0 ? 0 : 0, (24 & 128) != 0 ? null : s0Var, new we(this.f128311g, zeVar, this.f128312h, finderFullSeekBarLayout));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRingtoneUIC$onBindView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
