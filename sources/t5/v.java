package t5;

/* loaded from: classes11.dex */
public final class v extends y {

    /* renamed from: a, reason: collision with root package name */
    public final m f361527a = m.f361500b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v.class != obj.getClass()) {
            return false;
        }
        return this.f361527a.equals(((v) obj).f361527a);
    }

    public int hashCode() {
        return (v.class.getName().hashCode() * 31) + this.f361527a.hashCode();
    }

    public String toString() {
        return "Failure {mOutputData=" + this.f361527a + '}';
    }
}
