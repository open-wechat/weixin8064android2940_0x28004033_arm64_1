package com.tencent.mm.plugin.offline.ui;

import android.widget.ScrollView;
import com.tencent.mm.ui.oj;

/* loaded from: classes10.dex */
public class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f143847d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f143848e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f143849f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f143850g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f143851h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143852i;

    public k1(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26) {
        this.f143852i = walletOfflineCoinPurseUI;
        this.f143847d = z16;
        this.f143848e = z17;
        this.f143849f = z18;
        this.f143850g = z19;
        this.f143851h = z26;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143852i;
        ScrollView scrollView = walletOfflineCoinPurseUI.f143748w;
        if (scrollView == null) {
            return;
        }
        int[] iArr = new int[2];
        scrollView.getLocationInWindow(iArr);
        int iJ = oj.h(walletOfflineCoinPurseUI.getContext()).y;
        if (oj.k(walletOfflineCoinPurseUI.getContext())) {
            iJ -= oj.j(walletOfflineCoinPurseUI.getContext());
        }
        int bottom = this.f143847d ? iArr[1] + walletOfflineCoinPurseUI.V.getBottom() : 0;
        if (this.f143848e) {
            bottom = iArr[1] + walletOfflineCoinPurseUI.Y.getBottom();
        }
        if (this.f143849f) {
            bottom = iArr[1] + walletOfflineCoinPurseUI.W.getBottom();
        }
        if (this.f143850g) {
            bottom = iArr[1] + walletOfflineCoinPurseUI.X.getBottom();
        }
        if (this.f143851h) {
            bottom = walletOfflineCoinPurseUI.Z.getBottom() + iArr[1];
        }
        int i16 = bottom - iJ;
        if (i16 > 0) {
            walletOfflineCoinPurseUI.f143748w.scrollBy(0, i16);
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_PAY_OR_RECV_HAS_SHOW_RED_DOT_BOOLEAN_SYNC, Boolean.TRUE);
    }
}
