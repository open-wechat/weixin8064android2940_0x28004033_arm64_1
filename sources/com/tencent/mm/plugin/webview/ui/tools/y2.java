package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes9.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SDKOAuthWechatUI f177479d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(SDKOAuthWechatUI sDKOAuthWechatUI) {
        super(0);
        this.f177479d = sDKOAuthWechatUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeImageView) this.f177479d.findViewById(R.id.md3);
    }
}
