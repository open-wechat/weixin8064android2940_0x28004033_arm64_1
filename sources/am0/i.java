package am0;

/* loaded from: classes5.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f4311a;

    public i(int i16) {
        this.f4311a = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f4311a == ((i) obj).f4311a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f4311a);
    }

    public String toString() {
        return "CameraKitUiSetting(themeColor=" + this.f4311a + ')';
    }
}
