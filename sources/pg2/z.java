package pg2;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import dz0.w6;
import g32.i4;
import to2.c0;
import wq4.al2;
import wq4.v21;
import wq4.w21;

/* loaded from: classes2.dex */
public final class z extends qp2.u {

    /* renamed from: g */
    public u0 f327092g;

    /* renamed from: h */
    public final com.tencent.mm.modelbase.o f327093h;

    public /* synthetic */ z(al2 al2Var, int i16, String str, String str2, String str3, String str4, int i17, kotlin.jvm.internal.i iVar) {
        this(al2Var, (i17 & 2) != 0 ? 0 : i16, (i17 & 4) != 0 ? "" : str, (i17 & 8) != 0 ? "" : str2, (i17 & 16) != 0 ? "" : str3, (i17 & 32) != 0 ? "" : str4);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f327092g;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f327092g = u0Var;
        return dispatch(sVar, this.f327093h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4210;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(al2 al2Var, int i16, String byPass, String title, String encrypted_object_id, String object_nonce_id) {
        super(al2Var);
        kotlin.jvm.internal.o.g(byPass, "byPass");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(encrypted_object_id, "encrypted_object_id");
        kotlin.jvm.internal.o.g(object_nonce_id, "object_nonce_id");
        oh5.l lVarC3 = ((c0) d05.u.f207372a.e(w6.class).a(c0.class)).C3();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        v21 v21Var = new v21();
        v21Var.set(1, i4.f235504a.b(4210, al2Var));
        v21Var.set(2, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        v21Var.set(3, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        v21Var.set(4, Integer.valueOf(i16));
        v21Var.set(5, byPass);
        v21Var.set(7, encrypted_object_id);
        v21Var.set(8, object_nonce_id);
        v21Var.set(6, title);
        lVar.f66574a = v21Var;
        lVar.f66575b = new w21();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetlivetabs";
        lVar.f66577d = 4210;
        this.f327093h = lVar.a();
    }
}
