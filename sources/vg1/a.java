package vg1;

import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public List f381495a;

    /* renamed from: b, reason: collision with root package name */
    public Long f381496b;

    public a(List list, Long l16) {
        this.f381495a = list;
        this.f381496b = l16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f381495a, aVar.f381495a) && o.b(this.f381496b, aVar.f381496b);
    }

    public int hashCode() {
        List list = this.f381495a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Long l16 = this.f381496b;
        return iHashCode + (l16 != null ? l16.hashCode() : 0);
    }

    public String toString() {
        return "LastSplitPatMsg(lastPatMsgs=" + this.f381495a + ", lastSvrId=" + this.f381496b + ')';
    }
}
