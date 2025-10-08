package com.tencent.mm.plugin.mall.ui;

import com.tencent.mm.plugin.mall.ui.MallIndexUIv2;

/* loaded from: classes10.dex */
public class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallIndexUIv2.AnonymousClass4 f139567d;

    public b2(MallIndexUIv2.AnonymousClass4 anonymousClass4) {
        this.f139567d = anonymousClass4;
    }

    @Override // java.lang.Runnable
    public void run() {
        MallIndexUIv2 mallIndexUIv2 = MallIndexUIv2.this;
        if (mallIndexUIv2.H) {
            return;
        }
        mallIndexUIv2.H = true;
        mallIndexUIv2.finish();
    }
}
