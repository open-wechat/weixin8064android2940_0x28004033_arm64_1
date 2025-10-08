package com.tencent.mm.plugin.webview.permission;

import oh5.f0;

/* loaded from: classes6.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f173377d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f173378e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f173379f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar, int i16, String str) {
        super(0);
        this.f173377d = rVar;
        this.f173378e = i16;
        this.f173379f = str;
    }

    @Override // di5.a
    public Object invoke() {
        a aVar = (a) this.f173377d.f173401a.get();
        if (aVar != null) {
            aVar.d(this.f173378e, this.f173379f);
        }
        return f0.f319900a;
    }
}
