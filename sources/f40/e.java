package f40;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public boolean f225785a;

    /* renamed from: b, reason: collision with root package name */
    public String f225786b;

    /* renamed from: c, reason: collision with root package name */
    public int f225787c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f225788d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f225789e;

    /* renamed from: f, reason: collision with root package name */
    public a f225790f;

    public e(boolean z16, String desc, int i16, boolean z17, boolean z18, a aVar, int i17, i iVar) {
        z16 = (i17 & 1) != 0 ? false : z16;
        desc = (i17 & 2) != 0 ? "" : desc;
        i16 = (i17 & 4) != 0 ? 0 : i16;
        z17 = (i17 & 8) != 0 ? false : z17;
        z18 = (i17 & 16) != 0 ? true : z18;
        aVar = (i17 & 32) != 0 ? null : aVar;
        o.g(desc, "desc");
        this.f225785a = z16;
        this.f225786b = desc;
        this.f225787c = i16;
        this.f225788d = z17;
        this.f225789e = z18;
        this.f225790f = aVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f225785a == eVar.f225785a && o.b(this.f225786b, eVar.f225786b) && this.f225787c == eVar.f225787c && this.f225788d == eVar.f225788d && this.f225789e == eVar.f225789e && o.b(this.f225790f, eVar.f225790f);
    }

    public int hashCode() {
        int iHashCode = ((((((((Boolean.hashCode(this.f225785a) * 31) + this.f225786b.hashCode()) * 31) + Integer.hashCode(this.f225787c)) * 31) + Boolean.hashCode(this.f225788d)) * 31) + Boolean.hashCode(this.f225789e)) * 31;
        a aVar = this.f225790f;
        return iHashCode + (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "LabelContactDialogBottomTipsConfig(enableShow=" + this.f225785a + ", desc=" + this.f225786b + ", textColor=" + this.f225787c + ", enableClick=" + this.f225788d + ", enableDismissDialogOnClick=" + this.f225789e + ", listener=" + this.f225790f + ')';
    }
}
