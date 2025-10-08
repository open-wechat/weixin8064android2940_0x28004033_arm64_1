package od2;

import java.util.LinkedList;
import java.util.List;
import wq4.th1;

/* loaded from: classes3.dex */
public final class f5 {

    /* renamed from: a, reason: collision with root package name */
    public final th1 f318127a;

    /* renamed from: b, reason: collision with root package name */
    public final int f318128b;

    /* renamed from: c, reason: collision with root package name */
    public final int f318129c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f318130d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f318131e;

    /* renamed from: f, reason: collision with root package name */
    public final int f318132f;

    /* renamed from: g, reason: collision with root package name */
    public final List f318133g;

    public f5(th1 th1Var, int i16, int i17, int i18, boolean z16, LinkedList linkedList, int i19, List list, int i26, kotlin.jvm.internal.i iVar) {
        z16 = (i26 & 16) != 0 ? false : z16;
        linkedList = (i26 & 32) != 0 ? null : linkedList;
        i19 = (i26 & 64) != 0 ? -1 : i19;
        list = (i26 & 128) != 0 ? null : list;
        this.f318127a = th1Var;
        this.f318128b = i16;
        this.f318129c = i17;
        this.f318130d = z16;
        this.f318131e = linkedList;
        this.f318132f = i19;
        this.f318133g = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f5)) {
            return false;
        }
        f5 f5Var = (f5) obj;
        return kotlin.jvm.internal.o.b(this.f318127a, f5Var.f318127a) && this.f318128b == f5Var.f318128b && this.f318129c == f5Var.f318129c && this.f318130d == f5Var.f318130d && kotlin.jvm.internal.o.b(this.f318131e, f5Var.f318131e) && this.f318132f == f5Var.f318132f && kotlin.jvm.internal.o.b(this.f318133g, f5Var.f318133g);
    }

    public int hashCode() {
        th1 th1Var = this.f318127a;
        int iHashCode = (((((((((th1Var == null ? 0 : th1Var.hashCode()) * 31) + Integer.hashCode(this.f318128b)) * 31) + Integer.hashCode(this.f318129c)) * 31) + Integer.hashCode(0)) * 31) + Boolean.hashCode(this.f318130d)) * 31;
        LinkedList linkedList = this.f318131e;
        int iHashCode2 = (((iHashCode + (linkedList == null ? 0 : linkedList.hashCode())) * 31) + Integer.hashCode(this.f318132f)) * 31;
        List list = this.f318133g;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "FinderLiveContactInfo(contact=" + this.f318127a + ", type=" + this.f318128b + ", onlineCnt=" + this.f318129c + ", offlineCnt=0, isMySelf=" + this.f318130d + ", giftItems=" + this.f318131e + ", honorRank=" + this.f318132f + ", honorContacts=" + this.f318133g + ')';
    }
}
