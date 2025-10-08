package com.tencent.mm.plugin.lite.ui;

import android.view.View;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class w extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ WxaHalfScreenLiteAppView f135833d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView) {
        super(3);
        this.f135833d = wxaHalfScreenLiteAppView;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        int iIntValue = ((Number) obj2).intValue();
        ((Number) obj3).floatValue();
        kotlin.jvm.internal.o.g((a) obj, "<anonymous parameter 0>");
        WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView = this.f135833d;
        View backgroundView = wxaHalfScreenLiteAppView.getBackgroundView();
        if (backgroundView != null) {
            backgroundView.setBackgroundColor(0);
        }
        WxaHalfScreenLiteAppView.h(wxaHalfScreenLiteAppView, a.f135726d, iIntValue);
        return oh5.f0.f319900a;
    }
}
