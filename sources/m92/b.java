package m92;

import java.util.LinkedList;
import kotlin.jvm.internal.o;
import wq4.th1;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final th1 f303617a;

    /* renamed from: b, reason: collision with root package name */
    public final int f303618b;

    /* renamed from: c, reason: collision with root package name */
    public final int f303619c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f303620d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f303621e;

    public b(th1 th1Var, int i16, int i17, int i18, boolean z16, LinkedList linkedList, int i19, kotlin.jvm.internal.i iVar) {
        z16 = (i19 & 16) != 0 ? false : z16;
        linkedList = (i19 & 32) != 0 ? null : linkedList;
        this.f303617a = th1Var;
        this.f303618b = i16;
        this.f303619c = i17;
        this.f303620d = z16;
        this.f303621e = linkedList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f303617a, bVar.f303617a) && this.f303618b == bVar.f303618b && this.f303619c == bVar.f303619c && this.f303620d == bVar.f303620d && o.b(this.f303621e, bVar.f303621e);
    }

    public int hashCode() {
        th1 th1Var = this.f303617a;
        int iHashCode = (((((((((th1Var == null ? 0 : th1Var.hashCode()) * 31) + Integer.hashCode(this.f303618b)) * 31) + Integer.hashCode(this.f303619c)) * 31) + Integer.hashCode(0)) * 31) + Boolean.hashCode(this.f303620d)) * 31;
        LinkedList linkedList = this.f303621e;
        return iHashCode + (linkedList != null ? linkedList.hashCode() : 0);
    }

    public String toString() {
        return "FinderLiveContactInfo(contact=" + this.f303617a + ", type=" + this.f303618b + ", onlineCnt=" + this.f303619c + ", offlineCnt=0, isMySelf=" + this.f303620d + ", giftItems=" + this.f303621e + ')';
    }
}
