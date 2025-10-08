package com.tencent.mm.plugin.collect.reward.ui;

import com.tencent.mm.plugin.collect.reward.ui.QrRewardGrantUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QrRewardGrantUI.AnonymousClass8 f90892d;

    public j(QrRewardGrantUI.AnonymousClass8 anonymousClass8) {
        this.f90892d = anonymousClass8;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.QrRewardGrantUI", "click kinda finish button", null);
        QrRewardGrantUI.this.finish();
    }
}
