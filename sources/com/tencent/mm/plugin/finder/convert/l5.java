package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.ui.promotion.FinderPromotionUserListUI;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class l5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98242d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderItem f98243e;

    public l5(c75.s0 s0Var, FinderItem finderItem) {
        this.f98242d = s0Var;
        this.f98243e = finderItem;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshPromotionInfo$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.ui.promotion.d dVar = FinderPromotionUserListUI.f121930q;
        Context context = this.f98242d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        dVar.a(context, this.f98243e.getFeedObject(), false, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshPromotionInfo$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
