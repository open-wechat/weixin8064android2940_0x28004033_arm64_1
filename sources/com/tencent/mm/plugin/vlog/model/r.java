package com.tencent.mm.plugin.vlog.model;

import java.nio.ByteBuffer;

/* loaded from: classes5.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final ByteBuffer f165644a;

    /* renamed from: b, reason: collision with root package name */
    public final long f165645b;

    public r(ByteBuffer buffer, long j16) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        this.f165644a = buffer;
        this.f165645b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.o.b(this.f165644a, rVar.f165644a) && this.f165645b == rVar.f165645b;
    }

    public int hashCode() {
        return (this.f165644a.hashCode() * 31) + Long.hashCode(this.f165645b);
    }

    public String toString() {
        return "PendingYuvBuffer(buffer=" + this.f165644a + ", timestamp=" + this.f165645b + ')';
    }
}
