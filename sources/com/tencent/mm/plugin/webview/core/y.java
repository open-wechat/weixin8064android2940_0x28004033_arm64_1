package com.tencent.mm.plugin.webview.core;

import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes3.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f171986d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f171987e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f171988f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(q0 q0Var, String str, di5.l lVar) {
        super(0);
        this.f171986d = q0Var;
        this.f171987e = str;
        this.f171988f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        MMWebView mMWebView = this.f171986d.f171880a;
        di5.l lVar = this.f171988f;
        mMWebView.evaluateJavascript(this.f171987e, lVar != null ? new x(lVar) : null);
        return oh5.f0.f319900a;
    }
}
