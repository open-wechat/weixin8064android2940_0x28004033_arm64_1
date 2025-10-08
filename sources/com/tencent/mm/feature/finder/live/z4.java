package com.tencent.mm.feature.finder.live;

/* loaded from: classes8.dex */
public final class z4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ga1.f f63176d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f63177e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(ga1.f fVar, int i16) {
        super(2);
        this.f63176d = fVar;
        this.f63177e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String event = (String) obj;
        String params = (String) obj2;
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(params, "params");
        this.f63176d.a(this.f63177e, event, params);
        return oh5.f0.f319900a;
    }
}
