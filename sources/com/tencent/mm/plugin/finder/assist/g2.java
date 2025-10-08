package com.tencent.mm.plugin.finder.assist;

/* loaded from: classes.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f96691d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f96692e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(String str, di5.a aVar) {
        super(0);
        this.f96691d = str;
        this.f96692e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderDebounceMgr", "finder debounced task execute with taskID:" + this.f96691d, null);
        this.f96692e.invoke();
        return oh5.f0.f319900a;
    }
}
