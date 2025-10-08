package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ColorfulChatroomQRCodeUI f151473d;

    public d0(ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI) {
        this.f151473d = colorfulChatroomQRCodeUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        co.a.makeText(this.f151473d.getContext(), R.string.i87, 1).show();
    }
}
