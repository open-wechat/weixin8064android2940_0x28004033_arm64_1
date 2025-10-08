package la2;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import xd2.p;

/* loaded from: classes3.dex */
public final class a implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final p f297010d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f297011e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f297012f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f297013g;

    public a(p pVar, boolean z16, boolean z17, boolean z18, int i16, i iVar) {
        pVar = (i16 & 1) != 0 ? null : pVar;
        z16 = (i16 & 2) != 0 ? false : z16;
        z17 = (i16 & 4) != 0 ? true : z17;
        z18 = (i16 & 8) != 0 ? false : z18;
        this.f297010d = pVar;
        this.f297011e = z16;
        this.f297012f = z17;
        this.f297013g = z18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f297010d, aVar.f297010d) && this.f297011e == aVar.f297011e && this.f297012f == aVar.f297012f && this.f297013g == aVar.f297013g;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }

    public int hashCode() {
        p pVar = this.f297010d;
        return ((((((pVar == null ? 0 : pVar.hashCode()) * 31) + Boolean.hashCode(this.f297011e)) * 31) + Boolean.hashCode(this.f297012f)) * 31) + Boolean.hashCode(this.f297013g);
    }

    public String toString() {
        return "MicChangeData(micUser=" + this.f297010d + ", isSelected=" + this.f297011e + ", isHeaderEnableClick=" + this.f297012f + ", isNeedHideRecoverIcon=" + this.f297013g + ')';
    }
}
