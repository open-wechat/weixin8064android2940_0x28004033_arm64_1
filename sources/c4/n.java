package c4;

import java.util.Locale;

/* loaded from: classes11.dex */
public final class n {

    /* renamed from: b, reason: collision with root package name */
    public static final n f19476b = new n(new p(m.a(new Locale[0])));

    /* renamed from: a, reason: collision with root package name */
    public final o f19477a;

    public n(o oVar) {
        this.f19477a = oVar;
    }

    public boolean equals(Object obj) {
        if (obj instanceof n) {
            if (this.f19477a.equals(((n) obj).f19477a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f19477a.hashCode();
    }

    public String toString() {
        return this.f19477a.toString();
    }
}
