package com.tencent.mm.plugin.webview.permission;

import oh5.f0;

/* loaded from: classes6.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f173384d;

    /* renamed from: e */
    public final /* synthetic */ int f173385e;

    /* renamed from: f */
    public final /* synthetic */ String f173386f;

    /* renamed from: g */
    public final /* synthetic */ int f173387g;

    /* renamed from: h */
    public final /* synthetic */ int f173388h;

    /* renamed from: i */
    public final /* synthetic */ String f173389i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar, int i16, String str, int i17, int i18, String str2) {
        super(0);
        this.f173384d = rVar;
        this.f173385e = i16;
        this.f173386f = str;
        this.f173387g = i17;
        this.f173388h = i18;
        this.f173389i = str2;
    }

    @Override // di5.a
    public Object invoke() {
        a aVar = (a) this.f173384d.f173401a.get();
        if (aVar != null) {
            aVar.c(this.f173385e, this.f173386f, this.f173387g, this.f173388h, this.f173389i);
        }
        return f0.f319900a;
    }
}
