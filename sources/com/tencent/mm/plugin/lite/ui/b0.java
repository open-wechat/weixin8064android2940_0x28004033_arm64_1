package com.tencent.mm.plugin.lite.ui;

import org.json.JSONException;

/* loaded from: classes10.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaHalfScreenLiteAppView f135734d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView) {
        super(3);
        this.f135734d = wxaHalfScreenLiteAppView;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        int iIntValue = ((Number) obj2).intValue();
        ((Number) obj3).floatValue();
        kotlin.jvm.internal.o.g((a) obj, "<anonymous parameter 0>");
        WxaHalfScreenLiteAppView.h(this.f135734d, a.f135728f, iIntValue);
        return oh5.f0.f319900a;
    }
}
