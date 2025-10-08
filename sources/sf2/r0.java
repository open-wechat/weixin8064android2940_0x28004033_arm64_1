package sf2;

import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public final class r0 {

    /* renamed from: a */
    public final long f355554a;

    /* renamed from: b */
    public final int f355555b;

    /* renamed from: c */
    public final int f355556c;

    /* renamed from: d */
    public final boolean f355557d;

    /* renamed from: e */
    public final boolean f355558e;

    public r0(long j16, int i16, int i17, boolean z16, boolean z17, int i18, kotlin.jvm.internal.i iVar) {
        if ((i18 & 1) != 0) {
            a20 a20Var = a20.f118939a;
            j16 = ((Number) ((o32.g) ((oh5.n) a20.W6).getValue()).p()).intValue();
        }
        i16 = (i18 & 2) != 0 ? -1 : i16;
        i17 = (i18 & 4) != 0 ? -1 : i17;
        z16 = (i18 & 8) != 0 ? true : z16;
        z17 = (i18 & 16) != 0 ? false : z17;
        this.f355554a = j16;
        this.f355555b = i16;
        this.f355556c = i17;
        this.f355557d = z16;
        this.f355558e = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return this.f355554a == r0Var.f355554a && this.f355555b == r0Var.f355555b && this.f355556c == r0Var.f355556c && this.f355557d == r0Var.f355557d && this.f355558e == r0Var.f355558e;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.f355554a) * 31) + Integer.hashCode(this.f355555b)) * 31) + Integer.hashCode(this.f355556c)) * 31) + Boolean.hashCode(this.f355557d)) * 31) + Boolean.hashCode(this.f355558e);
    }

    public String toString() {
        return "Config(fastScrollThreshold=" + this.f355554a + ", fastScrollCount=" + this.f355555b + ", continueFastScrollCount=" + this.f355556c + ", resetDataAfterCallback=" + this.f355557d + ", fastScrollCheckWhenStateIdle=" + this.f355558e + ')';
    }
}
