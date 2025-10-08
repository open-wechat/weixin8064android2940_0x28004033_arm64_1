package fu2;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.l;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final l f233646a;

    /* renamed from: b, reason: collision with root package name */
    public final e f233647b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f233648c;

    /* renamed from: d, reason: collision with root package name */
    public final int f233649d;

    public c(l topTip, e user, boolean z16, int i16) {
        o.g(topTip, "topTip");
        o.g(user, "user");
        this.f233646a = topTip;
        this.f233647b = user;
        this.f233648c = z16;
        this.f233649d = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.f233646a, cVar.f233646a) && o.b(this.f233647b, cVar.f233647b) && this.f233648c == cVar.f233648c && this.f233649d == cVar.f233649d;
    }

    public int hashCode() {
        return (((((this.f233646a.hashCode() * 31) + this.f233647b.hashCode()) * 31) + Boolean.hashCode(this.f233648c)) * 31) + Integer.hashCode(this.f233649d);
    }

    public String toString() {
        return "MentionUserWrapper(topTip=" + this.f233646a + ", user=" + this.f233647b + ", showFooter=" + this.f233648c + ", reportPosition=" + this.f233649d + ')';
    }

    public /* synthetic */ c(l lVar, e eVar, boolean z16, int i16, int i17, i iVar) {
        this((i17 & 1) != 0 ? new l(Boolean.FALSE, null) : lVar, eVar, (i17 & 4) != 0 ? false : z16, (i17 & 8) != 0 ? -1 : i16);
    }
}
