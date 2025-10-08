package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;

/* loaded from: classes3.dex */
public class q0 implements View.OnFocusChangeListener {
    public q0(ChatFooter chatFooter) {
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "onFocusChange: %s", Boolean.valueOf(z16));
    }
}
