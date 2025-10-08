package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public final class o6 extends q6 {

    /* renamed from: a, reason: collision with root package name */
    public final int f79982a;

    public o6(int i16) {
        super(null);
        this.f79982a = i16;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("CACHED(");
        int i16 = this.f79982a;
        sb6.append(i16 != 0 ? i16 != 1 ? i16 != 2 ? "" : "SHARED_TEMPLATE" : "SHARED_MODULE" : "SELF");
        sb6.append(')');
        return sb6.toString();
    }
}
