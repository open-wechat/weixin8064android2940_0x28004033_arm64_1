package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\b\u0010\tJ\b\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderLiveShoppingCouponViewAutoNightMode;", "Lcom/tencent/mm/plugin/finder/view/FinderLiveShoppingCouponView;", "", "getBgColorRes", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveShoppingCouponViewAutoNightMode extends FinderLiveShoppingCouponView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveShoppingCouponViewAutoNightMode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.finder.view.FinderLiveShoppingCouponView
    public View d(int i16) {
        md2.p4 p4Var = md2.p4.f304158a;
        md2.n4 n4Var = md2.n4.f304134d;
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        kotlin.jvm.internal.o.f(layoutInflaterFrom, "from(...)");
        return p4Var.b(i16, this, false, n4Var, context, layoutInflaterFrom);
    }

    @Override // com.tencent.mm.plugin.finder.view.FinderLiveShoppingCouponView
    public int getBgColorRes() {
        return R.color.acl;
    }
}
