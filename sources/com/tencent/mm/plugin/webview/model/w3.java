package com.tencent.mm.plugin.webview.model;

import android.app.Activity;
import com.tencent.mm.plugin.webview.stub.WebViewStubProxyUI;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class w3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f173101d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z3 f173102e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(c4 c4Var, z3 z3Var) {
        super(0);
        this.f173101d = c4Var;
        this.f173102e = z3Var;
    }

    @Override // di5.a
    public Object invoke() {
        Activity activity;
        c4 c4Var = this.f173101d;
        if (!c4Var.f172781f) {
            c4Var.f172781f = true;
            WeakReference weakReferenceK = com.tencent.mm.app.x.k();
            if (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null) {
                WeakReference weakReferenceJ = com.tencent.mm.app.x.INSTANCE.j();
                activity = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
            }
            this.f173102e.hashCode();
            Objects.toString(activity);
            if ((activity instanceof WebViewUI) || (activity instanceof WebViewStubProxyUI)) {
                c4Var.c(vk4.a0.f383971f);
            }
        }
        return oh5.f0.f319900a;
    }
}
