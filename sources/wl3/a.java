package wl3;

import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class a extends b {

    /* renamed from: a, reason: collision with root package name */
    public final List f393459a;

    /* renamed from: b, reason: collision with root package name */
    public final int f393460b;

    public a(List list, int i16) {
        super(null);
        this.f393459a = list;
        this.f393460b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f393459a, aVar.f393459a) && this.f393460b == aVar.f393460b;
    }

    public int hashCode() {
        List list = this.f393459a;
        return ((list == null ? 0 : list.hashCode()) * 31) + Integer.hashCode(this.f393460b);
    }

    public String toString() {
        return "Success(exclusiveLists=" + this.f393459a + ", uiState=" + this.f393460b + ')';
    }
}
