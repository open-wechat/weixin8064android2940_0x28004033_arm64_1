package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ScrollView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class u0 extends ScrollView {

    /* renamed from: d */
    public final /* synthetic */ WxaScrollView f75995d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(WxaScrollView wxaScrollView, Context context) {
        super(context);
        this.f75995d = wxaScrollView;
    }

    @Override // android.view.View
    public void onScrollChanged(int i16, int i17, int i18, int i19) {
        super.onScrollChanged(i16, i17, i18, i19);
        WxaScrollView wxaScrollView = this.f75995d;
        r0 r0Var = wxaScrollView.f75929g;
        if (r0Var != null) {
            r0Var.a(wxaScrollView, i16, i17, i18, i19);
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 2 || this.f75995d.f75930h) {
            return super.onTouchEvent(motionEvent);
        }
        m2.e("MicroMsg.WxaScrollView", "can not move", null);
        return false;
    }
}
