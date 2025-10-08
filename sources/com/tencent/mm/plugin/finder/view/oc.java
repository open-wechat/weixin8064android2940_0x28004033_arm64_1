package com.tencent.mm.plugin.finder.view;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class oc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShoppingCouponView f124732d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc(FinderLiveShoppingCouponView finderLiveShoppingCouponView) {
        super(0);
        this.f124732d = finderLiveShoppingCouponView;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f124732d.findViewById(R.id.d0d);
        kotlin.jvm.internal.o.d(textView);
        j42.n.b(textView, false);
        return textView;
    }
}
