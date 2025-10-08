package com.tencent.mm.plugin.finder.convert;

import android.widget.LinearLayout;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class pc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98551d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f98552e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc(BaseFinderFeed baseFinderFeed, LinearLayout linearLayout) {
        super(1);
        this.f98551d = baseFinderFeed;
        this.f98552e = linearLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinearLayout linearLayout;
        int iIntValue = ((Number) obj).intValue();
        if ((this.f98551d.getNeedShowAnchorTips() || iIntValue != 0) && (linearLayout = this.f98552e) != null) {
            linearLayout.setVisibility(iIntValue);
        }
        return oh5.f0.f319900a;
    }
}
