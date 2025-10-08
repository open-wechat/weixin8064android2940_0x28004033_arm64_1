package com.tencent.mm.plugin.voip.ui;

/* loaded from: classes3.dex */
public final class a implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f166893d;

    /* renamed from: e, reason: collision with root package name */
    public int f166894e;

    public a(String key, int i16) {
        kotlin.jvm.internal.o.g(key, "key");
        this.f166893d = key;
        this.f166894e = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f166893d, aVar.f166893d) && this.f166894e == aVar.f166894e;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return 0;
    }

    public int hashCode() {
        return (this.f166893d.hashCode() * 31) + Integer.hashCode(this.f166894e);
    }

    public String toString() {
        return "BeautyParams(key=" + this.f166893d + ", value=" + this.f166894e + ')';
    }
}
