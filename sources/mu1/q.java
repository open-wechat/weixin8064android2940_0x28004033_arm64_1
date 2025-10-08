package mu1;

/* loaded from: classes5.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final int f307051a;

    /* renamed from: b, reason: collision with root package name */
    public int f307052b;

    /* renamed from: c, reason: collision with root package name */
    public final int f307053c;

    public q(int i16, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        i16 = (i19 & 1) != 0 ? -1 : i16;
        i17 = (i19 & 2) != 0 ? -1 : i17;
        i18 = (i19 & 4) != 0 ? -1 : i18;
        this.f307051a = i16;
        this.f307052b = i17;
        this.f307053c = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f307051a == qVar.f307051a && this.f307052b == qVar.f307052b && this.f307053c == qVar.f307053c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f307051a) * 31) + Integer.hashCode(this.f307052b)) * 31) + Integer.hashCode(this.f307053c);
    }

    public String toString() {
        return "EmojiStoreV3EmotionRecRange(startPos=" + this.f307051a + ", endPos=" + this.f307052b + ", reportScene=" + this.f307053c + ')';
    }
}
