package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class pk implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98576d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98577e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f98578f;

    public pk(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, com.tencent.mm.protobuf.g gVar) {
        this.f98576d = s0Var;
        this.f98577e = baseFinderFeed;
        this.f98578f = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderLikeConvert$onBindViewHolder$2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f98576d.f20431e;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        FinderLikeDrawer finderLikeDrawer = activity != null ? (FinderLikeDrawer) activity.findViewById(R.id.edz) : null;
        if (finderLikeDrawer != null) {
            FinderLikeDrawer.w(finderLikeDrawer, this.f98576d, this.f98577e.getFeedObject(), this.f98578f, 0, null, null, 56, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderLikeConvert$onBindViewHolder$2$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
