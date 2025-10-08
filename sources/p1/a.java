package p1;

import kotlin.jvm.internal.i;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f323640a;

    public a(int i16, int i17, i iVar) {
        this.f323640a = (i17 & 1) != 0 ? 0 : i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f323640a == ((a) obj).f323640a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f323640a);
    }

    public String toString() {
        return "DeltaCounter(count=" + this.f323640a + ')';
    }
}
