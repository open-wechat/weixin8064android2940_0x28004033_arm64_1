package com.tencent.mm.plugin.finder.live.view;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes3.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAfterPluginRecommendLiveView f110110d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView) {
        super(1);
        this.f110110d = finderLiveAfterPluginRecommendLiveView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        this.f110110d.getClass();
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return Boolean.valueOf(!((((float) rect.height()) * 1.0f) / ((float) view.getHeight()) < 0.5f || (((float) rect.width()) * 1.0f) / ((float) view.getWidth()) < 0.5f));
    }
}
