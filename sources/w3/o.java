package w3;

import android.content.res.Resources;

/* loaded from: classes11.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f388720a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources.Theme f388721b;

    public o(Resources resources, Resources.Theme theme) {
        this.f388720a = resources;
        this.f388721b = theme;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        return this.f388720a.equals(oVar.f388720a) && f4.c.a(this.f388721b, oVar.f388721b);
    }

    public int hashCode() {
        return f4.c.b(this.f388720a, this.f388721b);
    }
}
