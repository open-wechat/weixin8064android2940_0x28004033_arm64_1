package com.tencent.mm.plugin.webview.core;

import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q0 f171979d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(q0 q0Var) {
        super(0);
        this.f171979d = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        q0 q0Var = this.f171979d;
        q0Var.f171890f.dead();
        MMWebView mMWebView = q0Var.f171880a;
        mMWebView.clearView();
        mMWebView.destroy();
        try {
            q0Var.D0();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(q0Var.U(), "destroy ex:" + e16, null);
        }
        return oh5.f0.f319900a;
    }
}
