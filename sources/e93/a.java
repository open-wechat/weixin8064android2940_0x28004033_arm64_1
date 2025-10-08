package e93;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import wq4.dg4;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public dg4 f219886a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f219887b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f219888c;

    public a(dg4 dg4Var, boolean z16, boolean z17) {
        this.f219886a = dg4Var;
        this.f219887b = z16;
        this.f219888c = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f219886a, aVar.f219886a) && this.f219887b == aVar.f219887b && this.f219888c == aVar.f219888c;
    }

    public int hashCode() {
        dg4 dg4Var = this.f219886a;
        return ((((dg4Var == null ? 0 : dg4Var.hashCode()) * 31) + Boolean.hashCode(this.f219887b)) * 31) + Boolean.hashCode(this.f219888c);
    }

    public String toString() {
        return "MultiTaskAddExtraParams(reportData=" + this.f219886a + ", starOpt=" + this.f219887b + ", isSync=" + this.f219888c + ')';
    }

    public /* synthetic */ a(dg4 dg4Var, boolean z16, boolean z17, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : dg4Var, (i16 & 2) != 0 ? true : z16, (i16 & 4) != 0 ? false : z17);
    }
}
