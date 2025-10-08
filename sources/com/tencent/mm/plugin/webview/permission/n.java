package com.tencent.mm.plugin.webview.permission;

import oh5.f0;

/* loaded from: classes6.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f173380d;

    /* renamed from: e */
    public final /* synthetic */ int f173381e;

    /* renamed from: f */
    public final /* synthetic */ String f173382f;

    /* renamed from: g */
    public final /* synthetic */ String f173383g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(r rVar, int i16, String str, String str2) {
        super(0);
        this.f173380d = rVar;
        this.f173381e = i16;
        this.f173382f = str;
        this.f173383g = str2;
    }

    @Override // di5.a
    public Object invoke() {
        a aVar = (a) this.f173380d.f173401a.get();
        if (aVar != null) {
            aVar.b(this.f173381e, this.f173382f, this.f173383g);
        }
        return f0.f319900a;
    }
}
