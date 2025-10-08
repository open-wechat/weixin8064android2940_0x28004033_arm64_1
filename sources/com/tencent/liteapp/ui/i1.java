package com.tencent.liteapp.ui;

import android.content.res.Resources;
import com.tencent.mm.plugin.lite.LiteAppCenter;

/* loaded from: classes12.dex */
public class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiteAppCenter.PageInfo f27689d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppUI f27690e;

    public i1(WxaLiteAppUI wxaLiteAppUI, LiteAppCenter.PageInfo pageInfo) {
        this.f27690e = wxaLiteAppUI;
        this.f27689d = pageInfo;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, Resources.NotFoundException, InstantiationException, ClassNotFoundException {
        LiteAppCenter.PageInfo pageInfo = this.f27689d;
        int i16 = pageInfo.flags;
        WxaLiteAppUI wxaLiteAppUI = this.f27690e;
        wxaLiteAppUI.setFlags(i16);
        wxaLiteAppUI.setPageOrientation(pageInfo.pageOrientation);
        if (pageInfo.appId.equals(wxaLiteAppUI.f27636w)) {
            return;
        }
        wxaLiteAppUI.Q6(false, true);
    }
}
