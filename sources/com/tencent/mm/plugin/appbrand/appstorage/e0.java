package com.tencent.mm.plugin.appbrand.appstorage;

/* loaded from: classes8.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f71756d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 f0Var) {
        super(2);
        this.f71756d = f0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        this.f71756d.f71777e.putString(key, value);
        return oh5.f0.f319900a;
    }
}
