package com.tencent.mm.plugin.webview.ui.tools;

import android.widget.Button;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class v2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SDKOAuthWechatUI f176768d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(SDKOAuthWechatUI sDKOAuthWechatUI) {
        super(0);
        this.f176768d = sDKOAuthWechatUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (Button) this.f176768d.findViewById(R.id.mcy);
    }
}
