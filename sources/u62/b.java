package u62;

import kotlin.jvm.internal.q;
import wq4.jp1;

/* loaded from: classes.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f370266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f370267e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jp1 f370268f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i16, int i17, jp1 jp1Var) {
        super(0);
        this.f370266d = i16;
        this.f370267e = i17;
        this.f370268f = jp1Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("errCode:");
        sb6.append(this.f370266d);
        sb6.append(" errType:");
        sb6.append(this.f370267e);
        sb6.append(" svrId:");
        jp1 jp1Var = this.f370268f;
        sb6.append(jp1Var != null ? Long.valueOf(jp1Var.getLong(0)) : null);
        return sb6.toString();
    }
}
