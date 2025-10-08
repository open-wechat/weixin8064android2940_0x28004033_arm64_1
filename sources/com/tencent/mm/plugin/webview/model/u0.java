package com.tencent.mm.plugin.webview.model;

import java.util.concurrent.CountDownLatch;
import wq4.tz;

/* loaded from: classes4.dex */
public class u0 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int[] f173061a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f173062b;

    public u0(v0 v0Var, int[] iArr, CountDownLatch countDownLatch) {
        this.f173061a = iArr;
        this.f173062b = countDownLatch;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneCheckTextLanguage", "onSceneEnd errType = %d, errCode = %d ,errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        int[] iArr = this.f173061a;
        iArr[0] = 2;
        CountDownLatch countDownLatch = this.f173062b;
        if (i16 != 0 || i17 != 0) {
            countDownLatch.countDown();
            return;
        }
        int i18 = ((tz) oVar.f66621b.f66604a).f411166e;
        if (i18 == 1) {
            iArr[0] = 0;
        } else if (i18 == 2) {
            iArr[0] = 1;
        }
        countDownLatch.countDown();
    }
}
