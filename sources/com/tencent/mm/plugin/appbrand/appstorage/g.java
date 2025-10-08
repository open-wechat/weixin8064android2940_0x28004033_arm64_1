package com.tencent.mm.plugin.appbrand.appstorage;

/* loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final g f71784d = new g();

    public g() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        String appId = (String) obj2;
        kotlin.jvm.internal.o.g(appId, "appId");
        return jLongValue + '#' + appId + "#had_been_cleaned_dirty";
    }
}
