package com.tencent.mm.plugin.webview.core;

import com.tencent.mm.ui.widget.MMWebView;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes6.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f171732d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(q0 q0Var) {
        super(0);
        this.f171732d = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        q0 q0Var = this.f171732d;
        Set set = q0Var.f171884c;
        com.tencent.mm.plugin.webview.permission.v vVar = q0Var.Q;
        MMWebView mMWebView = q0Var.f171880a;
        gj4.m mVar = set == null ? new gj4.m(mMWebView, vVar, q0Var.V(), q0Var.f171886d) : new gj4.m(mMWebView, vVar, q0Var.V(), q0Var.f171884c);
        tm4.q qVar = ((jc0.i) bv4.n0.c(jc0.i.class)) != null ? new tm4.q() : null;
        if (qVar != null) {
            ArrayList arrayList = (ArrayList) mVar.f247447y;
            if (!arrayList.contains(qVar)) {
                arrayList.add(qVar);
            }
        }
        mMWebView.addJavascriptInterface(mVar, "__wx");
        if (mVar.x() != null) {
            mMWebView.addJavascriptInterface(mVar.x(), "__wxtag");
        }
        mMWebView.addJavascriptInterface(q0Var.o0(mVar), "WXTransInterface");
        if (mVar.E == null) {
            mVar.E = new ij4.a();
        }
        ij4.a aVar = mVar.E;
        aVar.f270531a = mVar.f247423a;
        mMWebView.addJavascriptInterface(aVar, "CustomFullscreenApi");
        mMWebView.addJavascriptInterface(q0Var.f171902l, "__wxWebEnv");
        mMWebView.setRandomStr(mVar.f247440r);
        return mVar;
    }
}
