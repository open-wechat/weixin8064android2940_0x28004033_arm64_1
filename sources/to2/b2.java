package to2;

import java.util.LinkedList;
import java.util.List;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class b2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f366172a;

    /* renamed from: b, reason: collision with root package name */
    public List f366173b;

    /* renamed from: c, reason: collision with root package name */
    public vr2 f366174c;

    public b2(String keyWord) {
        kotlin.jvm.internal.o.g(keyWord, "keyWord");
        this.f366172a = keyWord;
        this.f366173b = new LinkedList();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b2) && kotlin.jvm.internal.o.b(this.f366172a, ((b2) obj).f366172a);
    }

    public int hashCode() {
        return this.f366172a.hashCode();
    }

    public String toString() {
        return "Cache(keyWord=" + this.f366172a + ')';
    }
}
