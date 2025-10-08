package com.tencent.mm.plugin.lite;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes6.dex */
public class p0 implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String[] f135525a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f135526b;

    public p0(w wVar, String[] strArr, CountDownLatch countDownLatch) {
        this.f135525a = strArr;
        this.f135526b = countDownLatch;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String str, int i16) {
        m2.e("MicroMsg.MMWxaLiteAppCenter", "checkLiteAppAndGetPath check fail, errCode: " + i16, null);
        this.f135526b.countDown();
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) {
        m2.j("MicroMsg.MMWxaLiteAppCenter", "checkLiteAppAndGetPath check success, path: " + wxaLiteAppInfo.path, null);
        this.f135525a[0] = wxaLiteAppInfo.path;
        this.f135526b.countDown();
    }
}
