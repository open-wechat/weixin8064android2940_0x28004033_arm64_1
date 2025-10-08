package wf3;

import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class j extends m {

    /* renamed from: a, reason: collision with root package name */
    public final List f391612a;

    public j(List list) {
        super(null);
        this.f391612a = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && o.b(this.f391612a, ((j) obj).f391612a);
    }

    public int hashCode() {
        List list = this.f391612a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "deleteContactStates(deletedUserNameList=" + this.f391612a + ')';
    }
}
