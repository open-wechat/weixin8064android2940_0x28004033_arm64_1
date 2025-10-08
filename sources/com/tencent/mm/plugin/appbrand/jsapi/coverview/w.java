package com.tencent.mm.plugin.appbrand.jsapi.coverview;

/* loaded from: classes12.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WxaScrollView f76000d;

    /* renamed from: e */
    public final /* synthetic */ int f76001e;

    public w(x xVar, WxaScrollView wxaScrollView, int i16) {
        this.f76000d = wxaScrollView;
        this.f76001e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        WxaScrollView wxaScrollView = this.f76000d;
        wxaScrollView.scrollTo(wxaScrollView.getScrollX(), this.f76001e);
    }
}
