package wy;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: d, reason: collision with root package name */
    public static final n f418105d = new n(null);

    /* renamed from: a, reason: collision with root package name */
    public final b f418106a;

    /* renamed from: b, reason: collision with root package name */
    public final JSONObject f418107b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f418108c;

    public o(b menuItem, JSONObject jSONObject, boolean z16) {
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        this.f418106a = menuItem;
        this.f418107b = jSONObject;
        this.f418108c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f418106a == oVar.f418106a && kotlin.jvm.internal.o.b(this.f418107b, oVar.f418107b) && this.f418108c == oVar.f418108c;
    }

    public int hashCode() {
        int iHashCode = this.f418106a.hashCode() * 31;
        JSONObject jSONObject = this.f418107b;
        return ((iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31) + Boolean.hashCode(this.f418108c);
    }

    public String toString() {
        return "EcsShareMenuItem(menuItem=" + this.f418106a + ", customItem=" + this.f418107b + ", disable=" + this.f418108c + ')';
    }

    public /* synthetic */ o(b bVar, JSONObject jSONObject, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(bVar, (i16 & 2) != 0 ? null : jSONObject, (i16 & 4) != 0 ? false : z16);
    }
}
