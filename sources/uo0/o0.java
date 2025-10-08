package uo0;

import com.tencent.maas.model.time.MJTime;

/* loaded from: classes5.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final MJTime f374601a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f374602b;

    public o0(MJTime time, boolean z16) {
        kotlin.jvm.internal.o.g(time, "time");
        this.f374601a = time;
        this.f374602b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return kotlin.jvm.internal.o.b(this.f374601a, o0Var.f374601a) && this.f374602b == o0Var.f374602b;
    }

    public int hashCode() {
        return (this.f374601a.hashCode() * 31) + Boolean.hashCode(this.f374602b);
    }

    public String toString() {
        return "SnapTime(time=" + this.f374601a + ", isStartTime=" + this.f374602b + ')';
    }
}
