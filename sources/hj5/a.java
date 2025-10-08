package hj5;

import java.util.Set;
import kk5.c0;
import kk5.x2;
import kk5.z0;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class a extends c0 {

    /* renamed from: a, reason: collision with root package name */
    public final x2 f262271a;

    /* renamed from: b, reason: collision with root package name */
    public final c f262272b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f262273c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f262274d;

    /* renamed from: e, reason: collision with root package name */
    public final Set f262275e;

    /* renamed from: f, reason: collision with root package name */
    public final z0 f262276f;

    public /* synthetic */ a(x2 x2Var, c cVar, boolean z16, boolean z17, Set set, z0 z0Var, int i16, kotlin.jvm.internal.i iVar) {
        this(x2Var, (i16 & 2) != 0 ? c.f262277d : cVar, (i16 & 4) != 0 ? false : z16, (i16 & 8) != 0 ? false : z17, (i16 & 16) != 0 ? null : set, (i16 & 32) != 0 ? null : z0Var);
    }

    public static a a(a aVar, x2 howThisTypeIsUsed, c cVar, boolean z16, boolean z17, Set set, z0 z0Var, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            howThisTypeIsUsed = aVar.f262271a;
        }
        if ((i16 & 2) != 0) {
            cVar = aVar.f262272b;
        }
        c flexibility = cVar;
        if ((i16 & 4) != 0) {
            z16 = aVar.f262273c;
        }
        boolean z18 = z16;
        if ((i16 & 8) != 0) {
            z17 = aVar.f262274d;
        }
        boolean z19 = z17;
        if ((i16 & 16) != 0) {
            set = aVar.f262275e;
        }
        Set set2 = set;
        if ((i16 & 32) != 0) {
            z0Var = aVar.f262276f;
        }
        aVar.getClass();
        o.g(howThisTypeIsUsed, "howThisTypeIsUsed");
        o.g(flexibility, "flexibility");
        return new a(howThisTypeIsUsed, flexibility, z18, z19, set2, z0Var);
    }

    public final a b(c flexibility) {
        o.g(flexibility, "flexibility");
        return a(this, null, flexibility, false, false, null, null, 61, null);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(aVar.f262276f, this.f262276f) && aVar.f262271a == this.f262271a && aVar.f262272b == this.f262272b && aVar.f262273c == this.f262273c && aVar.f262274d == this.f262274d;
    }

    @Override // kk5.c0
    public int hashCode() {
        z0 z0Var = this.f262276f;
        int iHashCode = z0Var != null ? z0Var.hashCode() : 0;
        int iHashCode2 = iHashCode + (iHashCode * 31) + this.f262271a.hashCode();
        int iHashCode3 = iHashCode2 + (iHashCode2 * 31) + this.f262272b.hashCode();
        int i16 = iHashCode3 + (iHashCode3 * 31) + (this.f262273c ? 1 : 0);
        return i16 + (i16 * 31) + (this.f262274d ? 1 : 0);
    }

    public String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f262271a + ", flexibility=" + this.f262272b + ", isRaw=" + this.f262273c + ", isForAnnotationParameter=" + this.f262274d + ", visitedTypeParameters=" + this.f262275e + ", defaultType=" + this.f262276f + ')';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(x2 howThisTypeIsUsed, c flexibility, boolean z16, boolean z17, Set set, z0 z0Var) {
        super(howThisTypeIsUsed, set, z0Var);
        o.g(howThisTypeIsUsed, "howThisTypeIsUsed");
        o.g(flexibility, "flexibility");
        this.f262271a = howThisTypeIsUsed;
        this.f262272b = flexibility;
        this.f262273c = z16;
        this.f262274d = z17;
        this.f262275e = set;
        this.f262276f = z0Var;
    }
}
