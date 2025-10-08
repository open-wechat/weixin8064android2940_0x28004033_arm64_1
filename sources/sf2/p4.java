package sf2;

import com.tencent.mm.plugin.finder.view.oe;
import wq4.al2;
import wq4.gh2;

/* loaded from: classes2.dex */
public final class p4 {

    /* renamed from: a, reason: collision with root package name */
    public o4 f355515a;

    /* renamed from: b, reason: collision with root package name */
    public gh2 f355516b;

    /* renamed from: c, reason: collision with root package name */
    public oe f355517c;

    /* renamed from: d, reason: collision with root package name */
    public al2 f355518d;

    public p4(o4 state, gh2 gh2Var, oe hideReason, al2 al2Var, int i16, kotlin.jvm.internal.i iVar) {
        state = (i16 & 1) != 0 ? o4.f355505e : state;
        gh2Var = (i16 & 2) != 0 ? null : gh2Var;
        hideReason = (i16 & 4) != 0 ? oe.f124734e : hideReason;
        al2Var = (i16 & 8) != 0 ? null : al2Var;
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(hideReason, "hideReason");
        this.f355515a = state;
        this.f355516b = gh2Var;
        this.f355517c = hideReason;
        this.f355518d = al2Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p4)) {
            return false;
        }
        p4 p4Var = (p4) obj;
        return this.f355515a == p4Var.f355515a && kotlin.jvm.internal.o.b(this.f355516b, p4Var.f355516b) && this.f355517c == p4Var.f355517c && kotlin.jvm.internal.o.b(this.f355518d, p4Var.f355518d);
    }

    public int hashCode() {
        int iHashCode = this.f355515a.hashCode() * 31;
        gh2 gh2Var = this.f355516b;
        int iHashCode2 = (((iHashCode + (gh2Var == null ? 0 : gh2Var.hashCode())) * 31) + this.f355517c.hashCode()) * 31;
        al2 al2Var = this.f355518d;
        return iHashCode2 + (al2Var != null ? al2Var.hashCode() : 0);
    }

    public String toString() {
        return "FinderPopupTips(state=" + this.f355515a + ", finderPopup=" + this.f355516b + ", hideReason=" + this.f355517c + ", lastReportContextObj=" + this.f355518d + ')';
    }
}
