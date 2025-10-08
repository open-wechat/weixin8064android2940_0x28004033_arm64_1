package com.tencent.liteapp.ui;

import android.content.res.Resources;
import com.tencent.mm.plugin.lite.LiteAppCenter;

/* loaded from: classes12.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiteAppCenter.PageInfo f27737d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppTransparentUI f27738e;

    public p0(WxaLiteAppTransparentUI wxaLiteAppTransparentUI, LiteAppCenter.PageInfo pageInfo) {
        this.f27738e = wxaLiteAppTransparentUI;
        this.f27737d = pageInfo;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, Resources.NotFoundException, InstantiationException, ClassNotFoundException {
        LiteAppCenter.PageInfo pageInfo = this.f27737d;
        int i16 = pageInfo.flags;
        WxaLiteAppTransparentUI wxaLiteAppTransparentUI = this.f27738e;
        wxaLiteAppTransparentUI.setFlags(i16);
        wxaLiteAppTransparentUI.setPageOrientation(pageInfo.pageOrientation);
        if (pageInfo.appId.equals(wxaLiteAppTransparentUI.f27613u)) {
            return;
        }
        wxaLiteAppTransparentUI.K6(false, true);
    }
}
