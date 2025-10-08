package rq0;

import java.util.Objects;
import wq4.g31;

/* loaded from: classes2.dex */
public final class q5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g31 f348280a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.i f348281b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f348282c;

    public q5(int i16, g31 g31Var, com.tencent.mm.modelbase.i iVar, di5.l lVar) {
        this.f348280a = g31Var;
        this.f348281b = iVar;
        this.f348282c = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        Objects.toString(fVar);
        if (fVar.f66523d == null) {
            fVar.f66523d = this.f348280a;
        }
        this.f348281b.dead();
        String string = null;
        if (fVar.b() && fVar.f66520a == 0 && fVar.f66521b == 0 && ((g31) fVar.f66523d).getBoolean(1)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiaoJianUtils", "getMiaojianCgi success", null);
            g31 g31Var = (g31) fVar.f66523d;
            if (g31Var != null) {
                string = g31Var.getString(2);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiaoJianUtils", "getMiaojianCgi failed, errType:" + fVar.f66520a + ", errCode:" + fVar.f66521b + ", exist:" + ((g31) fVar.f66523d).getBoolean(1), null);
        }
        this.f348282c.invoke(string);
        return oh5.f0.f319900a;
    }
}
