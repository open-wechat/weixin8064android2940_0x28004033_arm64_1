package u70;

import com.tencent.mm.repairer.config.remark.RepairerConfigRecommendRemarkProfileExposeLimit;
import wq4.s50;

/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f370433a;

    /* renamed from: b, reason: collision with root package name */
    public final s50 f370434b;

    public b0(boolean z16, s50 s50Var) {
        this.f370433a = z16;
        this.f370434b = s50Var;
    }

    public final boolean a() {
        s50 s50Var;
        if (this.f370433a || (s50Var = this.f370434b) == null || s50Var.getInteger(2) == 1 || s50Var.getInteger(2) == 2) {
            return false;
        }
        boolean z16 = s50Var.getInteger(1) >= qy1.d.g().c(new RepairerConfigRecommendRemarkProfileExposeLimit());
        if (z16) {
            s50Var.set(2, 2);
        }
        return !z16;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("shownResult[");
        sb6.append(this.f370433a);
        sb6.append(' ');
        s50 s50Var = this.f370434b;
        sb6.append(s50Var != null ? Integer.valueOf(s50Var.getInteger(1)) : null);
        sb6.append(' ');
        sb6.append(s50Var != null ? Integer.valueOf(s50Var.getInteger(2)) : null);
        sb6.append(']');
        return sb6.toString();
    }
}
