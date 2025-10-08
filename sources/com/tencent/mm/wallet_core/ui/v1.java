package com.tencent.mm.wallet_core.ui;

/* loaded from: classes10.dex */
public abstract class v1 {

    /* renamed from: a, reason: collision with root package name */
    public static int f200885a;

    /* renamed from: b, reason: collision with root package name */
    public static int f200886b;

    /* renamed from: c, reason: collision with root package name */
    public static String f200887c;

    public static void a(WalletBaseUI walletBaseUI) {
        if (f200885a == 1000) {
            int i16 = f200886b;
            if (i16 == 1) {
                if (!walletBaseUI.onProgressFinish()) {
                    walletBaseUI.setContentViewVisibility(0);
                }
                walletBaseUI.cleanUiData(0);
            } else if (i16 == 3) {
                com.tencent.mm.wallet_core.a.c(walletBaseUI.getContext(), walletBaseUI.getInput(), f200886b);
            } else if (walletBaseUI.isTransparent() || walletBaseUI.getContentViewVisibility() != 0) {
                walletBaseUI.finish();
            } else {
                walletBaseUI.cleanUiData(0);
            }
        } else {
            com.tencent.mm.wallet_core.a.b(walletBaseUI.getContext(), f200886b);
        }
        f200885a = 0;
        f200886b = 0;
        f200887c = null;
    }
}
