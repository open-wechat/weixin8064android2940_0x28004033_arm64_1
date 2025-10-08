package s14;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public boolean f351462a;

    public e(boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this.f351462a = (i16 & 1) != 0 ? false : z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f351462a == ((e) obj).f351462a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f351462a);
    }

    public String toString() {
        return "StoryNewFeatureConfig(visitorEnable=" + this.f351462a + ')';
    }
}
