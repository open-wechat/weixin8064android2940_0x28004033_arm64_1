package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ColorfulChatroomQRCodeUI f152141d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI) {
        super(0);
        this.f152141d = colorfulChatroomQRCodeUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f152141d.findViewById(R.id.lev);
    }
}
