package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;

/* loaded from: classes2.dex */
public final class p10 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f127338d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t40 f127339e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p10(String str, t40 t40Var) {
        super(0);
        this.f127338d = str;
        this.f127339e = t40Var;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f127338d);
        t40 t40Var = this.f127339e;
        oq4.l.j(t40Var.getActivity(), "webview", ".ui.tools.WebViewUI", intent, null);
        t40Var.f127840e = null;
        return oh5.f0.f319900a;
    }
}
