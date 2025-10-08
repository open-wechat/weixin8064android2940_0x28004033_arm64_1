package li3;

import android.os.Bundle;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f298293a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f298294b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f298295c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f298296d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f298297e;

    public c(int i16, boolean z16, Bundle bundle, boolean z17, boolean z18) {
        this.f298293a = i16;
        this.f298294b = z16;
        this.f298295c = bundle;
        this.f298296d = z17;
        this.f298297e = z18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f298293a == cVar.f298293a && this.f298294b == cVar.f298294b && o.b(this.f298295c, cVar.f298295c) && this.f298296d == cVar.f298296d && this.f298297e == cVar.f298297e;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f298293a) * 31) + Boolean.hashCode(this.f298294b)) * 31;
        Bundle bundle = this.f298295c;
        return ((((iHashCode + (bundle == null ? 0 : bundle.hashCode())) * 31) + Boolean.hashCode(this.f298296d)) * 31) + Boolean.hashCode(this.f298297e);
    }

    public String toString() {
        return "MenuInfo(type=" + this.f298293a + ", selected=" + this.f298294b + ", extra=" + this.f298295c + ", isCanSelect=" + this.f298296d + ", isSelectStateChange=" + this.f298297e + ')';
    }

    public /* synthetic */ c(int i16, boolean z16, Bundle bundle, boolean z17, boolean z18, int i17, i iVar) {
        this(i16, (i17 & 2) != 0 ? false : z16, (i17 & 4) != 0 ? null : bundle, (i17 & 8) != 0 ? true : z17, (i17 & 16) != 0 ? true : z18);
    }
}
