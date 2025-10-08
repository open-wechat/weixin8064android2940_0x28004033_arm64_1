package com.tencent.mm.plugin.webview.webcompt;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f177756d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar) {
        super(0);
        this.f177756d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        y yVar = this.f177756d;
        if (yVar.f177759d) {
            h0 h0Var = f1.f177608e;
            m2.j("MicroMsg.WebComponent", "jsEngine resume", null);
            yVar.f177759d = false;
            h0.b(h0Var).resume();
        }
        return oh5.f0.f319900a;
    }
}
