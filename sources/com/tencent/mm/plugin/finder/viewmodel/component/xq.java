package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class xq extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yq f128327d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq(yq yqVar) {
        super(0);
        this.f128327d = yqVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.feed.dj djVar = this.f128327d.f128412e;
        if (djVar != null) {
            djVar.a();
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }
}
