package com.tencent.mm.plugin.webview.ui.tools;

import android.widget.Button;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class w2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SDKOAuthWechatUI f176815d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(SDKOAuthWechatUI sDKOAuthWechatUI) {
        super(0);
        this.f176815d = sDKOAuthWechatUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (Button) this.f176815d.findViewById(R.id.mcz);
    }
}
