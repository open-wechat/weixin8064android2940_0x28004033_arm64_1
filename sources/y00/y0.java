package y00;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f428604a;

    /* renamed from: b, reason: collision with root package name */
    public final long f428605b;

    /* renamed from: c, reason: collision with root package name */
    public final float f428606c;

    /* renamed from: d, reason: collision with root package name */
    public final int f428607d;

    public y0(int i16, long j16, float f16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        f16 = (i18 & 4) != 0 ? a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36506cn) : f16;
        i17 = (i18 & 8) != 0 ? -1 : i17;
        this.f428604a = i16;
        this.f428605b = j16;
        this.f428606c = f16;
        this.f428607d = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return this.f428604a == y0Var.f428604a && this.f428605b == y0Var.f428605b && Float.compare(this.f428606c, y0Var.f428606c) == 0 && this.f428607d == y0Var.f428607d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f428604a) * 31) + Long.hashCode(this.f428605b)) * 31) + Float.hashCode(this.f428606c)) * 31) + Integer.hashCode(this.f428607d);
    }

    public String toString() {
        return "LiveFluentAnimConfig(bgColor=" + this.f428604a + ", duration=" + this.f428605b + ", clipCanvasRadius=" + this.f428606c + ", frameBgColor=" + this.f428607d + ')';
    }
}
