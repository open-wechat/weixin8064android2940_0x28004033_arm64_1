package com.tencent.mm.sdk.platformtools;

/* loaded from: classes7.dex */
public final class z4 {

    /* renamed from: a, reason: collision with root package name */
    public final r4 f182644a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f182645b;

    public z4(r4 mmkv) {
        kotlin.jvm.internal.o.g(mmkv, "mmkv");
        this.f182644a = mmkv;
        this.f182645b = oh5.h.a(y4.f182611d);
    }

    public final boolean a(String key, String str, boolean z16) {
        kotlin.jvm.internal.o.g(key, "key");
        boolean zA = this.f182644a.A(key, str);
        if (zA && z16) {
            ((at4.g) ((oh5.n) this.f182645b).getValue()).notify(new z3(a4.f181969d, key));
        }
        return zA;
    }
}
