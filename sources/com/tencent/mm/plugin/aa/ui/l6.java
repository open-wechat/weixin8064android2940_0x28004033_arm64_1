package com.tencent.mm.plugin.aa.ui;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class l6 implements tw4.a1 {

    /* renamed from: a */
    public final /* synthetic */ PaylistAAUI f68522a;

    public l6(PaylistAAUI paylistAAUI) {
        this.f68522a = paylistAAUI;
    }

    @Override // tw4.a1
    public boolean onFinish(CharSequence charSequence) {
        boolean zK0 = x8.K0(charSequence.toString());
        PaylistAAUI paylistAAUI = this.f68522a;
        if (zK0) {
            paylistAAUI.A = null;
            paylistAAUI.h7();
        } else {
            paylistAAUI.A = charSequence.toString();
            paylistAAUI.h7();
        }
        com.tencent.mm.sdk.platformtools.x3.i(new k6(this), 500L);
        return true;
    }
}
