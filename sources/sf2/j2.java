package sf2;

import com.tencent.mm.plugin.finder.storage.FeedData;
import wq4.al2;

/* loaded from: classes2.dex */
public final class j2 {

    /* renamed from: a, reason: collision with root package name */
    public final yc2.u1 f355422a;

    /* renamed from: b, reason: collision with root package name */
    public final int f355423b;

    /* renamed from: c, reason: collision with root package name */
    public final String f355424c;

    /* renamed from: d, reason: collision with root package name */
    public final FeedData f355425d;

    /* renamed from: e, reason: collision with root package name */
    public final al2 f355426e;

    public j2(yc2.u1 actionType, int i16, String commentscene, FeedData feedData, al2 al2Var) {
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        this.f355422a = actionType;
        this.f355423b = i16;
        this.f355424c = commentscene;
        this.f355425d = feedData;
        this.f355426e = al2Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j2)) {
            return false;
        }
        j2 j2Var = (j2) obj;
        return this.f355422a == j2Var.f355422a && this.f355423b == j2Var.f355423b && kotlin.jvm.internal.o.b(this.f355424c, j2Var.f355424c) && kotlin.jvm.internal.o.b(this.f355425d, j2Var.f355425d) && kotlin.jvm.internal.o.b(this.f355426e, j2Var.f355426e);
    }

    public int hashCode() {
        int iHashCode = ((((this.f355422a.hashCode() * 31) + Integer.hashCode(this.f355423b)) * 31) + this.f355424c.hashCode()) * 31;
        FeedData feedData = this.f355425d;
        int iHashCode2 = (iHashCode + (feedData == null ? 0 : feedData.hashCode())) * 31;
        al2 al2Var = this.f355426e;
        return iHashCode2 + (al2Var != null ? al2Var.hashCode() : 0);
    }

    public String toString() {
        return "PageSelectedReportInfo(actionType=" + this.f355422a + ", index=" + this.f355423b + ", commentscene=" + this.f355424c + ", feedData=" + this.f355425d + ", contextObj=" + this.f355426e + ')';
    }
}
