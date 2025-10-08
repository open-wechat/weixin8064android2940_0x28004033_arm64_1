package com.tencent.mm.plugin.webview.ui.tools;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SDKOAuthWechatUI f174050d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(SDKOAuthWechatUI sDKOAuthWechatUI) {
        super(0);
        this.f174050d = sDKOAuthWechatUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f174050d.findViewById(R.id.md4);
    }
}
