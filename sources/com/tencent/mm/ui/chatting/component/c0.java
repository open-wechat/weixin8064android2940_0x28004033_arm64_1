package com.tencent.mm.ui.chatting.component;

/* loaded from: classes14.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f187154d = new c0();

    public c0() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).longValue();
        z statefulStatInfo = (z) obj2;
        kotlin.jvm.internal.o.g(statefulStatInfo, "statefulStatInfo");
        q qVar = statefulStatInfo.f188393a;
        return Boolean.valueOf(qVar.f187974l || 0 < qVar.a());
    }
}
