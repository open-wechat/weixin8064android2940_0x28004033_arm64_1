package wh5;

import java.io.Serializable;
import kotlin.jvm.internal.o;
import ph5.h;
import ph5.z;

/* loaded from: classes8.dex */
public final class c extends h implements a, Serializable {

    /* renamed from: e, reason: collision with root package name */
    public final Enum[] f392162e;

    public c(Enum[] entries) {
        o.g(entries, "entries");
        this.f392162e = entries;
    }

    @Override // ph5.b, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum element = (Enum) obj;
        o.g(element, "element");
        return ((Enum) z.Q(this.f392162e, element.ordinal())) == element;
    }

    @Override // ph5.b
    public int d() {
        return this.f392162e.length;
    }

    @Override // java.util.List
    public Object get(int i16) {
        Enum[] enumArr = this.f392162e;
        int length = enumArr.length;
        if (i16 >= 0 && i16 < length) {
            return enumArr[i16];
        }
        throw new IndexOutOfBoundsException("index: " + i16 + ", size: " + length);
    }

    @Override // ph5.h, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        o.g(element, "element");
        int iOrdinal = element.ordinal();
        if (((Enum) z.Q(this.f392162e, iOrdinal)) == element) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // ph5.h, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        o.g(element, "element");
        return indexOf(element);
    }
}
