package com.tencent.mm.plugin.finder.view;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class jc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShoppingCouponView f124431d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc(FinderLiveShoppingCouponView finderLiveShoppingCouponView) {
        super(0);
        this.f124431d = finderLiveShoppingCouponView;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveShoppingCouponView finderLiveShoppingCouponView = this.f124431d;
        TextView textView = (TextView) finderLiveShoppingCouponView.findViewById(R.id.rgj);
        if (textView == null) {
            return null;
        }
        textView.setTextSize(1, finderLiveShoppingCouponView.getDescSize());
        return textView;
    }
}
