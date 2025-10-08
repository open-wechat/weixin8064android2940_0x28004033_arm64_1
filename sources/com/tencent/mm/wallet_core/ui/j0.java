package com.tencent.mm.wallet_core.ui;

import android.view.View;

/* loaded from: classes10.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f200836d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f200837e;

    public j0(WalletBaseUI walletBaseUI, View view, int i16) {
        this.f200836d = view;
        this.f200837e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f200836d.scrollBy(0, this.f200837e);
    }
}
