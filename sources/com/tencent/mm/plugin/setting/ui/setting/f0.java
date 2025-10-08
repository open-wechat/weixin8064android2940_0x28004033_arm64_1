package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ColorfulChatroomQRCodeUI f151550d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI) {
        super(0);
        this.f151550d = colorfulChatroomQRCodeUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f151550d.findViewById(R.id.lf7);
    }
}
