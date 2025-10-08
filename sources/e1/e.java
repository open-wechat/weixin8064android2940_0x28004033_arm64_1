package e1;

import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class e extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(b topStart, b topEnd, b bottomEnd, b bottomStart) {
        super(topStart, topEnd, bottomEnd, bottomStart);
        o.g(topStart, "topStart");
        o.g(topEnd, "topEnd");
        o.g(bottomEnd, "bottomEnd");
        o.g(bottomStart, "bottomStart");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!o.b(this.f217663a, eVar.f217663a)) {
            return false;
        }
        if (!o.b(this.f217664b, eVar.f217664b)) {
            return false;
        }
        if (o.b(this.f217665c, eVar.f217665c)) {
            return o.b(this.f217666d, eVar.f217666d);
        }
        return false;
    }

    public int hashCode() {
        return (((((this.f217663a.hashCode() * 31) + this.f217664b.hashCode()) * 31) + this.f217665c.hashCode()) * 31) + this.f217666d.hashCode();
    }

    public String toString() {
        return "RoundedCornerShape(topStart = " + this.f217663a + ", topEnd = " + this.f217664b + ", bottomEnd = " + this.f217665c + ", bottomStart = " + this.f217666d + ')';
    }
}
