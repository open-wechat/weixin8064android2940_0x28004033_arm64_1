package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes6.dex */
public class e7 implements d30.y {

    /* renamed from: a */
    public final /* synthetic */ CountDownLatch f174976a;

    public e7(f7 f7Var, CountDownLatch countDownLatch) {
        this.f174976a = countDownLatch;
    }

    @Override // d30.y
    public void a(Bitmap bitmap, byte[] bArr) {
        this.f174976a.countDown();
    }
}
