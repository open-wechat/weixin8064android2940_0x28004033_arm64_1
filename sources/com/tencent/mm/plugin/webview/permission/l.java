package com.tencent.mm.plugin.webview.permission;

import oh5.f0;

/* loaded from: classes6.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f173374d;

    /* renamed from: e */
    public final /* synthetic */ int f173375e;

    /* renamed from: f */
    public final /* synthetic */ String f173376f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(r rVar, int i16, String str) {
        super(0);
        this.f173374d = rVar;
        this.f173375e = i16;
        this.f173376f = str;
    }

    @Override // di5.a
    public Object invoke() {
        a aVar = (a) this.f173374d.f173401a.get();
        if (aVar != null) {
            aVar.f(this.f173375e, this.f173376f);
        }
        return f0.f319900a;
    }
}
