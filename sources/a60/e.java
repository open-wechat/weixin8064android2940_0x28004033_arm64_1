package a60;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public String f1359a;

    /* renamed from: b, reason: collision with root package name */
    public String f1360b;

    public e(h hVar) {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return super.equals(obj);
        }
        e eVar = (e) obj;
        return o.b(this.f1359a, eVar.f1359a) && o.b(this.f1360b, eVar.f1360b);
    }

    public int hashCode() {
        String str = this.f1359a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f1360b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
