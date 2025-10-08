package os0;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f321898a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f321899b;

    public i(Boolean bool, Boolean bool2, int i16, kotlin.jvm.internal.i iVar) {
        bool = (i16 & 1) != 0 ? null : bool;
        bool2 = (i16 & 2) != 0 ? null : bool2;
        this.f321898a = bool;
        this.f321899b = bool2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.o.b(this.f321898a, iVar.f321898a) && kotlin.jvm.internal.o.b(this.f321899b, iVar.f321899b);
    }

    public int hashCode() {
        Boolean bool = this.f321898a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.f321899b;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "MusicPickerSwitchOption(musicMuted=" + this.f321898a + ", originMuted=" + this.f321899b + ')';
    }
}
