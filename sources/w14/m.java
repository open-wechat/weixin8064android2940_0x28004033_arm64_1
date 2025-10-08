package w14;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import dv0.e2;
import java.util.LinkedList;
import tq4.ci;
import wq4.c20;
import wq4.j26;
import wq4.k26;
import wq4.nh5;

/* loaded from: classes4.dex */
public final class m extends n1 implements l0 {

    /* renamed from: h, reason: collision with root package name */
    public static final LinkedList f388448h = new LinkedList();

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f388449d;

    /* renamed from: e, reason: collision with root package name */
    public final l f388450e = new l(this);

    /* renamed from: f, reason: collision with root package name */
    public final int f388451f = 10;

    /* renamed from: g, reason: collision with root package name */
    public u0 f388452g;

    public m(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new j26();
        lVar.f66575b = new k26();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmstorysync";
        lVar.f66577d = 513;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f388449d = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StorySyncRequest");
        ((j26) fVar).f402060d = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        byte[] bArrA = e2.f216291a.a();
        nh5 nh5Var = new nh5();
        nh5Var.d(bArrA);
        com.tencent.mm.modelbase.o oVar = this.f388449d;
        com.tencent.mm.protobuf.f fVar = oVar.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StorySyncRequest");
        ((j26) fVar).f402061e = nh5Var;
        this.f388452g = callback;
        return dispatch(dispatcher, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 513;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        com.tencent.mm.protobuf.g gVar;
        if (i17 != 0 || i18 != 0) {
            u0 u0Var = this.f388452g;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            } else {
                kotlin.jvm.internal.o.o("callback");
                throw null;
            }
        }
        com.tencent.mm.modelbase.o oVar = this.f388449d;
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StorySyncResponse");
        k26 k26Var = (k26) fVar;
        c20 c20Var = k26Var.f402838d;
        LinkedList linkedList = c20Var != null ? c20Var.f396095e : null;
        if (linkedList == null) {
            linkedList = new LinkedList();
        }
        if (linkedList.size() > 0) {
            l lVar = this.f388450e;
            lVar.getClass();
            lVar.f388446a = linkedList;
            lVar.f388447b.sendEmptyMessage(0);
            return;
        }
        nh5 nh5Var = k26Var.f402840f;
        if (nh5Var != null && (gVar = nh5Var.f405660f) != null) {
            byte[] bArrG = gVar.g();
            com.tencent.mm.protobuf.f fVar2 = oVar.f66620a.f66594a;
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StorySyncRequest");
            byte[] bArrC = ci.c(((j26) fVar2).f402061e.f405660f.g(), bArrG);
            if (bArrC != null) {
                if (!(bArrC.length == 0)) {
                    e2.f216291a.d(bArrC, true);
                }
            }
        }
        u0 u0Var2 = this.f388452g;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        } else {
            kotlin.jvm.internal.o.o("callback");
            throw null;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return this.f388451f;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }
}
