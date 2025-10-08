package nd0;

import java.util.Objects;

/* loaded from: classes12.dex */
public class t extends s {
    public t(x xVar, t tVar) {
        super(xVar, tVar);
    }

    @Override // nd0.w
    public x a() {
        return new x(this.f310075c.consumeDisplayCutout());
    }

    @Override // nd0.r, nd0.w
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Objects.equals(this.f310075c, tVar.f310075c) && Objects.equals(this.f310079g, tVar.f310079g);
    }

    @Override // nd0.w
    public int hashCode() {
        return this.f310075c.hashCode();
    }
}
