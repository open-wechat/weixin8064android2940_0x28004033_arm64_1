package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes9.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SDKOAuthWechatUI f177468d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(SDKOAuthWechatUI sDKOAuthWechatUI) {
        super(0);
        this.f177468d = sDKOAuthWechatUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeImageView) this.f177468d.findViewById(R.id.md1);
    }
}
