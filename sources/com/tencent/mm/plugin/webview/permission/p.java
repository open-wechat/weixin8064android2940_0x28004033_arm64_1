package com.tencent.mm.plugin.webview.permission;

import oh5.f0;

/* loaded from: classes6.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f173390d;

    /* renamed from: e */
    public final /* synthetic */ int f173391e;

    /* renamed from: f */
    public final /* synthetic */ String f173392f;

    /* renamed from: g */
    public final /* synthetic */ String f173393g;

    /* renamed from: h */
    public final /* synthetic */ Object f173394h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, int i16, String str, String str2, Object obj) {
        super(0);
        this.f173390d = rVar;
        this.f173391e = i16;
        this.f173392f = str;
        this.f173393g = str2;
        this.f173394h = obj;
    }

    @Override // di5.a
    public Object invoke() {
        a aVar = (a) this.f173390d.f173401a.get();
        if (aVar != null) {
            aVar.e(this.f173391e, this.f173392f, this.f173393g, this.f173394h);
        }
        return f0.f319900a;
    }
}
