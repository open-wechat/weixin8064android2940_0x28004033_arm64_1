package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ColorfulChatroomQRCodeUI f151891d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI) {
        super(0);
        this.f151891d = colorfulChatroomQRCodeUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f151891d.getResources().getDimensionPixelSize(R.dimen.dj));
    }
}
