package com.tencent.mm.plugin.appbrand.utils;

import android.view.ViewGroup;
import android.view.inputmethod.InputConnection;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes12.dex */
public final class x4 implements ee1.d {
    public void a(ViewGroup viewGroup, ee1.b bVar) {
        if (bVar != null) {
            vm4.l lVar = (vm4.l) bv4.n0.c(vm4.l.class);
            InputConnection inputConnectionA = bVar.a();
            ((gf4.g) lVar).getClass();
            if (viewGroup instanceof WcPayKeyboard) {
                ((WcPayKeyboard) viewGroup).setInputConnection(inputConnectionA);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletService", "setNumKeyboardInputConnection error, kbView is not WcPayKeyboard", null);
            }
        }
    }
}
