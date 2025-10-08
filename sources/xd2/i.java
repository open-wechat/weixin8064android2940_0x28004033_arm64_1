package xd2;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public String f422665a;

    /* renamed from: b, reason: collision with root package name */
    public Bundle f422666b;

    /* renamed from: c, reason: collision with root package name */
    public Object f422667c;

    public i(String str, Bundle bundle, Object obj) {
        this.f422665a = str;
        this.f422666b = bundle;
        this.f422667c = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.o.b(this.f422665a, iVar.f422665a) && kotlin.jvm.internal.o.b(this.f422666b, iVar.f422666b) && kotlin.jvm.internal.o.b(this.f422667c, iVar.f422667c);
    }

    public int hashCode() {
        String str = this.f422665a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Bundle bundle = this.f422666b;
        int iHashCode2 = (iHashCode + (bundle == null ? 0 : bundle.hashCode())) * 31;
        Object obj = this.f422667c;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "StateWrapper:" + this.f422665a + ',' + this.f422666b;
    }
}
