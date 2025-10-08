package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class sc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShoppingCouponView f124999d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc(FinderLiveShoppingCouponView finderLiveShoppingCouponView) {
        super(0);
        this.f124999d = finderLiveShoppingCouponView;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveShoppingCouponView finderLiveShoppingCouponView = this.f124999d;
        WeImageView weImageView = (WeImageView) finderLiveShoppingCouponView.findViewById(R.id.tsh);
        if (weImageView == null) {
            return null;
        }
        weImageView.setOnClickListener(new rc(finderLiveShoppingCouponView));
        return weImageView;
    }
}
