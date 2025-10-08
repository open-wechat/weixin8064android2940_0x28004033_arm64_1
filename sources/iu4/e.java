package iu4;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f272563a;

    /* renamed from: b, reason: collision with root package name */
    public final int f272564b;

    public e(ArrayList flipItem, int i16) {
        kotlin.jvm.internal.o.g(flipItem, "flipItem");
        this.f272563a = flipItem;
        this.f272564b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.o.b(this.f272563a, eVar.f272563a) && this.f272564b == eVar.f272564b;
    }

    public int hashCode() {
        return (this.f272563a.hashCode() * 31) + Integer.hashCode(this.f272564b);
    }

    public String toString() {
        return "GalleryData(flipItem=" + this.f272563a + ", position=" + this.f272564b + ')';
    }
}
