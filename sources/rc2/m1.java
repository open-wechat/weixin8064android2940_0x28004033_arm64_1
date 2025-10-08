package rc2;

import wq4.jx1;

/* loaded from: classes.dex */
public final class m1 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ y1 f344254a;

    /* renamed from: b */
    public final /* synthetic */ jx1 f344255b;

    /* renamed from: c */
    public final /* synthetic */ di5.l f344256c;

    public m1(y1 y1Var, jx1 jx1Var, di5.l lVar) {
        this.f344254a = y1Var;
        this.f344255b = jx1Var;
        this.f344256c = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        String str = this.f344254a.f344336f;
        StringBuilder sb6 = new StringBuilder("[getJumpInfo] type = ");
        jx1 jx1Var = this.f344255b;
        sb6.append(jx1Var.getInteger(1));
        sb6.append(", jumpId:");
        String string = jx1Var.getString(4);
        if (string == null) {
            string = "";
        }
        sb6.append(string);
        sb6.append(", errcode = ");
        sb6.append(fVar.f66521b);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        int i16 = fVar.f66520a;
        di5.l lVar = this.f344256c;
        if (i16 == 0 && fVar.f66521b == 0) {
            lVar.invoke(fVar.f66523d);
        } else {
            lVar.invoke(null);
        }
        return oh5.f0.f319900a;
    }
}
