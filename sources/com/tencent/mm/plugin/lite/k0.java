package com.tencent.mm.plugin.lite;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes12.dex */
public class k0 implements com.tencent.mm.plugin.lite.api.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f135235a;

    public k0(w wVar, CountDownLatch countDownLatch) {
        this.f135235a = countDownLatch;
    }

    public void a(ArrayList arrayList) {
        m2.j("MicroMsg.MMWxaLiteAppCenter", "batchCheckLiteApp appIds:" + arrayList.toString(), null);
        this.f135235a.countDown();
    }
}
