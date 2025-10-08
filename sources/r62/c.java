package r62;

import ah0.b0;
import wq4.g21;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public int f342817a;

    /* renamed from: b, reason: collision with root package name */
    public int f342818b;

    /* renamed from: c, reason: collision with root package name */
    public b f342819c;

    /* renamed from: d, reason: collision with root package name */
    public String f342820d = "";

    public String toString() {
        Object objG;
        g21 g21Var;
        StringBuilder sb6 = new StringBuilder("FinderGetLiveMsgRespWrapper: errCode:");
        sb6.append(this.f342817a);
        sb6.append(",errType:");
        sb6.append(this.f342818b);
        sb6.append(",resp:");
        b bVar = this.f342819c;
        if (bVar == null || (g21Var = bVar.f342815a) == null || (objG = b0.g(g21Var)) == null) {
            objG = "";
        }
        sb6.append(objG);
        sb6.append(",reqVisitorRoleType:");
        b bVar2 = this.f342819c;
        sb6.append(bVar2 != null ? Integer.valueOf(bVar2.f342816b) : null);
        sb6.append(",uniqueId:");
        sb6.append(this.f342820d);
        sb6.append(',');
        return sb6.toString();
    }
}
