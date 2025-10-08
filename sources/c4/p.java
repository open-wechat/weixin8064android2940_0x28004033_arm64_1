package c4;

import android.os.LocaleList;

/* loaded from: classes11.dex */
public final class p implements o {

    /* renamed from: a, reason: collision with root package name */
    public final LocaleList f19478a;

    public p(Object obj) {
        this.f19478a = (LocaleList) obj;
    }

    @Override // c4.o
    public Object a() {
        return this.f19478a;
    }

    public boolean equals(Object obj) {
        return this.f19478a.equals(((o) obj).a());
    }

    public int hashCode() {
        return this.f19478a.hashCode();
    }

    public String toString() {
        return this.f19478a.toString();
    }
}
