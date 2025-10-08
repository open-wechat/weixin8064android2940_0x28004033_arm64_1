package com.tencent.mm.smiley;

import java.nio.ByteBuffer;

/* loaded from: classes5.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final ByteBuffer f182905a;

    /* renamed from: b, reason: collision with root package name */
    public final int f182906b;

    /* renamed from: c, reason: collision with root package name */
    public final int f182907c;

    public t(ByteBuffer buffer, int i16, int i17) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        this.f182905a = buffer;
        this.f182906b = i16;
        this.f182907c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return kotlin.jvm.internal.o.b(this.f182905a, tVar.f182905a) && this.f182906b == tVar.f182906b && this.f182907c == tVar.f182907c;
    }

    public int hashCode() {
        return (((this.f182905a.hashCode() * 31) + Integer.hashCode(this.f182906b)) * 31) + Integer.hashCode(this.f182907c);
    }

    public String toString() {
        return "ImageBuffer(buffer=" + this.f182905a + ", width=" + this.f182906b + ", height=" + this.f182907c + ')';
    }
}
