package u62;

import kotlin.jvm.internal.q;
import qb2.nc;
import wq4.jp1;
import zd2.x0;

/* loaded from: classes.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f370264d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f370265e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i16, int i17) {
        super(0);
        this.f370264d = i16;
        this.f370265e = i17;
    }

    @Override // di5.a
    public Object invoke() {
        jp1 jp1Var;
        StringBuilder sb6 = new StringBuilder("errCode:");
        sb6.append(this.f370264d);
        sb6.append(" errType:");
        sb6.append(this.f370265e);
        sb6.append(" localId:");
        x0 x0Var = (x0) nc.f334681a.i(x0.class);
        sb6.append((x0Var == null || (jp1Var = x0Var.f444317q) == null) ? null : Long.valueOf(jp1Var.getLong(0)));
        return sb6.toString();
    }
}
