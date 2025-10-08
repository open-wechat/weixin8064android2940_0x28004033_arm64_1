package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class vc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShoppingCouponView f125170d;

    /* renamed from: e */
    public final /* synthetic */ Context f125171e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc(FinderLiveShoppingCouponView finderLiveShoppingCouponView, Context context) {
        super(0);
        this.f125170d = finderLiveShoppingCouponView;
        this.f125171e = context;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f125170d.findViewById(R.id.obc);
        textView.setTextSize(1, (14.0f * js4.e.g()) / 400);
        return textView;
    }
}
