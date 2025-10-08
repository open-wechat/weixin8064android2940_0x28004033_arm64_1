package w54;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final a f389062a;

    /* renamed from: b, reason: collision with root package name */
    public int f389063b;

    /* renamed from: c, reason: collision with root package name */
    public String f389064c;

    public b(a aVar, int i16, String str, int i17, i iVar) {
        aVar = (i17 & 1) != 0 ? null : aVar;
        i16 = (i17 & 2) != 0 ? 0 : i16;
        str = (i17 & 4) != 0 ? "" : str;
        this.f389062a = aVar;
        this.f389063b = i16;
        this.f389064c = str;
    }

    public final int a() {
        if (this.f389063b > 0) {
            return 1;
        }
        return this.f389062a != null ? 2 : 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f389062a, bVar.f389062a) && this.f389063b == bVar.f389063b && o.b(this.f389064c, bVar.f389064c);
    }

    public int hashCode() {
        a aVar = this.f389062a;
        int iHashCode = (((aVar == null ? 0 : aVar.hashCode()) * 31) + Integer.hashCode(this.f389063b)) * 31;
        String str = this.f389064c;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "TextStatusNotifyShowInfo(latestNewMsgInfo=" + this.f389062a + ", notifyUnreadCount=" + this.f389063b + ", notifyUnreadCountUser=" + this.f389064c + ')';
    }
}
