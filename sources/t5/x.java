package t5;

/* loaded from: classes11.dex */
public final class x extends y {

    /* renamed from: a */
    public final m f361529a;

    public x(m mVar) {
        this.f361529a = mVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x.class != obj.getClass()) {
            return false;
        }
        return this.f361529a.equals(((x) obj).f361529a);
    }

    public int hashCode() {
        return (x.class.getName().hashCode() * 31) + this.f361529a.hashCode();
    }

    public String toString() {
        return "Success {mOutputData=" + this.f361529a + '}';
    }
}
