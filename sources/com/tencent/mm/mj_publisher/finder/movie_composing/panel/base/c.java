package com.tencent.mm.mj_publisher.finder.movie_composing.panel.base;

import oh5.f0;

/* loaded from: classes6.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f65144d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseComposingPanel f65145e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f65146f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(di5.a aVar, BaseComposingPanel baseComposingPanel, boolean z16) {
        super(0);
        this.f65144d = aVar;
        this.f65145e = baseComposingPanel;
        this.f65146f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        di5.a aVar = this.f65144d;
        if (aVar != null) {
            aVar.invoke();
        }
        int i16 = BaseComposingPanel.f65121z;
        this.f65145e.v(this.f65146f);
        return f0.f319900a;
    }
}
