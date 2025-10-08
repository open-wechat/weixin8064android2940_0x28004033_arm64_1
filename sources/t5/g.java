package t5;

import android.net.Uri;

/* loaded from: classes11.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f361484a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f361485b;

    public g(Uri uri, boolean z16) {
        this.f361484a = uri;
        this.f361485b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return this.f361485b == gVar.f361485b && this.f361484a.equals(gVar.f361484a);
    }

    public int hashCode() {
        return (this.f361484a.hashCode() * 31) + (this.f361485b ? 1 : 0);
    }
}
