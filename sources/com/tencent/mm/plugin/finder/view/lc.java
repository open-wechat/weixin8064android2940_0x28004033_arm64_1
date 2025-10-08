package com.tencent.mm.plugin.finder.view;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class lc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShoppingCouponView f124573d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc(FinderLiveShoppingCouponView finderLiveShoppingCouponView) {
        super(0);
        this.f124573d = finderLiveShoppingCouponView;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveShoppingCouponView finderLiveShoppingCouponView = this.f124573d;
        TextView textView = (TextView) finderLiveShoppingCouponView.findViewById(R.id.f40666cu2);
        textView.setTextSize(1, finderLiveShoppingCouponView.getDescSize());
        return textView;
    }
}
