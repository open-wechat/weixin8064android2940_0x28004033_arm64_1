package com.tencent.mm.plugin.finder.view;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class pc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShoppingCouponView f124796d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc(FinderLiveShoppingCouponView finderLiveShoppingCouponView) {
        super(0);
        this.f124796d = finderLiveShoppingCouponView;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveShoppingCouponView finderLiveShoppingCouponView = this.f124796d;
        TextView textView = (TextView) finderLiveShoppingCouponView.findViewById(R.id.ltv);
        textView.setTextSize(1, finderLiveShoppingCouponView.getDescSize());
        return textView;
    }
}
