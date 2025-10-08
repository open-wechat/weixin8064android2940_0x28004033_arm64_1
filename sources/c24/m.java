package c24;

import java.util.ArrayList;
import nt0.kc;

/* loaded from: classes4.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f19191a;

    /* renamed from: b, reason: collision with root package name */
    public int f19192b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f19193c;

    /* renamed from: d, reason: collision with root package name */
    public int f19194d;

    public m(String username, int i16, ArrayList items, int i17, int i18, kotlin.jvm.internal.i iVar) {
        if ((i18 & 8) != 0) {
            int iE = kc.e();
            v14.n.f377868a.a();
            i17 = iE - 86400;
        }
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(items, "items");
        this.f19191a = username;
        this.f19192b = i16;
        this.f19193c = items;
        this.f19194d = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.o.b(this.f19191a, mVar.f19191a) && this.f19192b == mVar.f19192b && kotlin.jvm.internal.o.b(this.f19193c, mVar.f19193c) && this.f19194d == mVar.f19194d;
    }

    public int hashCode() {
        return (((((this.f19191a.hashCode() * 31) + Integer.hashCode(this.f19192b)) * 31) + this.f19193c.hashCode()) * 31) + Integer.hashCode(this.f19194d);
    }

    public String toString() {
        return "UserData(username=" + this.f19191a + ", state=" + this.f19192b + ", items=" + this.f19193c + ", timestampBound=" + this.f19194d + ')';
    }
}
