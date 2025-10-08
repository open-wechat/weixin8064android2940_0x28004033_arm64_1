package com.tencent.mm.plugin.mall.ui;

import com.tencent.mm.plugin.mall.ui.MallIndexOSUIv2;

/* loaded from: classes10.dex */
public class o0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MallIndexOSUIv2.AnonymousClass2 f139679d;

    public o0(MallIndexOSUIv2.AnonymousClass2 anonymousClass2) {
        this.f139679d = anonymousClass2;
    }

    @Override // java.lang.Runnable
    public void run() {
        MallIndexOSUIv2 mallIndexOSUIv2 = MallIndexOSUIv2.this;
        if (mallIndexOSUIv2.G) {
            return;
        }
        mallIndexOSUIv2.finish();
    }
}
