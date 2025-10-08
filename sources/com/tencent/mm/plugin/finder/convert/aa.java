package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.ui.MMActivity;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class aa implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97360d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97361e;

    public aa(c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        this.f97360d = s0Var;
        this.f97361e = baseFinderFeed;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws JSONException, IOException {
        xm2.m7 playInfo;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$onBindViewHolder$9", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        c75.s0 s0Var = this.f97360d;
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
        oe2.p4 p4Var = (finderVideoLayout == null || (playInfo = finderVideoLayout.getPlayInfo()) == null) ? null : playInfo.f425063c;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        com.tencent.mm.plugin.finder.viewmodel.component.n9 n9Var = (com.tencent.mm.plugin.finder.viewmodel.component.n9) d05.z.f207384a.a((MMActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.n9.class);
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        n9Var.C3(context2, this.f97361e, p4Var, s0Var);
        s0Var.l().requestLayout();
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$onBindViewHolder$9", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
