package db5;

/* loaded from: classes5.dex */
public final class t implements a0 {

    /* renamed from: b */
    public final int f209885b;

    public t(int i16, int i17, kotlin.jvm.internal.i iVar) {
        this.f209885b = (i17 & 1) != 0 ? 200 : i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && t.class == obj.getClass() && this.f209885b == ((t) obj).f209885b;
    }

    public int hashCode() {
        return this.f209885b;
    }

    public String toString() {
        return "DefaultPanToScaleTransformer(reference=" + this.f209885b + ')';
    }
}
