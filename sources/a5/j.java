package a5;

import zk5.y0;

/* loaded from: classes9.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final y0 f1057a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1058b;

    public j(y0 channel, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 2) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(channel, "channel");
        this.f1057a = channel;
        this.f1058b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.o.b(this.f1057a, jVar.f1057a) && this.f1058b == jVar.f1058b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        y0 y0Var = this.f1057a;
        int iHashCode = (y0Var != null ? y0Var.hashCode() : 0) * 31;
        boolean z16 = this.f1058b;
        int i16 = z16;
        if (z16 != 0) {
            i16 = 1;
        }
        return iHashCode + i16;
    }

    public String toString() {
        return "ChannelEntry(channel=" + this.f1057a + ", _receivedValue=" + this.f1058b + ")";
    }
}
