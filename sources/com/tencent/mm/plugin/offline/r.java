package com.tencent.mm.plugin.offline;

import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f143681d;

    public r(u uVar) {
        this.f143681d = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar = this.f143681d;
        v vVar = uVar.f143687c;
        vVar.o(uVar.f390010a, 0, vVar.f200444c);
        ((WalletBaseUI) uVar.f390010a).hideLoading();
    }
}
