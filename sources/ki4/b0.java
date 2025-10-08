package ki4;

import java.util.List;

/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f290354a;

    public b0(List items) {
        kotlin.jvm.internal.o.g(items, "items");
        this.f290354a = items;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b0) && kotlin.jvm.internal.o.b(this.f290354a, ((b0) obj).f290354a);
    }

    public int hashCode() {
        return this.f290354a.hashCode();
    }

    public String toString() {
        return "FTSGlobalTeachSettingData(items=" + this.f290354a + ')';
    }
}
