package com.tencent.xweb;

/* loaded from: classes6.dex */
public class c0 implements zf5.d {

    /* renamed from: b, reason: collision with root package name */
    public static c0 f204206b;

    /* renamed from: a, reason: collision with root package name */
    public zf5.d f204207a;

    public static synchronized c0 a() {
        if (f204206b == null) {
            f204206b = new c0();
        }
        return f204206b;
    }

    @Override // zf5.d
    public zf5.c getOrCreateProfile(String str) {
        gg5.b1.a();
        zf5.d dVar = this.f204207a;
        if (dVar != null) {
            return dVar.getOrCreateProfile(str);
        }
        return null;
    }
}
