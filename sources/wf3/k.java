package wf3;

import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class k extends m {

    /* renamed from: a, reason: collision with root package name */
    public final List f391613a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(List dataList) {
        super(null);
        o.g(dataList, "dataList");
        this.f391613a = dataList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && o.b(this.f391613a, ((k) obj).f391613a);
    }

    public int hashCode() {
        return this.f391613a.hashCode();
    }

    public String toString() {
        return "getContactStates(dataList=" + this.f391613a + ')';
    }
}
