package w14;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import wq4.a26;
import wq4.b26;
import wq4.c26;
import wq4.e26;
import wq4.f26;
import wq4.g26;
import wq4.nh5;
import wq4.z16;

/* loaded from: classes4.dex */
public final class e extends n1 implements l0 {

    /* renamed from: d */
    public final List f388425d;

    /* renamed from: e */
    public final List f388426e;

    /* renamed from: f */
    public final com.tencent.mm.modelbase.o f388427f;

    /* renamed from: g */
    public u0 f388428g;

    public e(List opList, List localIdList) {
        kotlin.jvm.internal.o.g(opList, "opList");
        kotlin.jvm.internal.o.g(localIdList, "localIdList");
        this.f388425d = opList;
        this.f388426e = localIdList;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new f26();
        lVar.f66575b = new g26();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmstoryobjectop";
        lVar.f66577d = 764;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f388427f = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StoryOpRequest");
        f26 f26Var = (f26) fVar;
        f26Var.f398730d = opList.size();
        Iterator it = opList.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            e26 e26Var = new e26();
            e26Var.f397864d = aVar.f388404a;
            int i16 = aVar.f388405b;
            e26Var.f397865e = i16;
            StringBuilder sb6 = new StringBuilder("op.id:");
            long j16 = aVar.f388404a;
            sb6.append(j16);
            sb6.append(" op.type:");
            sb6.append(i16);
            m2.j("MicroMsg.StoryCgi.NetSceneStoryObjectOp", sb6.toString(), null);
            if (aVar instanceof p) {
                b26 b26Var = new b26();
                b26Var.f395260d = j16;
                nh5 nh5Var = new nh5();
                nh5Var.d(b26Var.toByteArray());
                e26Var.f397866f = nh5Var;
            } else if (aVar instanceof n) {
                z16 z16Var = new z16();
                z16Var.f415687d = ((n) aVar).f388453c;
                nh5 nh5Var2 = new nh5();
                nh5Var2.d(z16Var.toByteArray());
                e26Var.f397866f = nh5Var2;
            } else if (aVar instanceof q) {
                c26 c26Var = new c26();
                c26Var.f396106e = ((q) aVar).f388455c;
                c26Var.f396105d = j16;
                nh5 nh5Var3 = new nh5();
                nh5Var3.d(c26Var.toByteArray());
                e26Var.f397866f = nh5Var3;
            } else if (aVar instanceof o) {
                a26 a26Var = new a26();
                a26Var.f394383e = ((o) aVar).f388454c;
                a26Var.f394382d = j16;
                nh5 nh5Var4 = new nh5();
                nh5Var4.d(a26Var.toByteArray());
                e26Var.f397866f = nh5Var4;
            }
            f26Var.f398731e.add(e26Var);
        }
    }

    public final a K() {
        List list = this.f388425d;
        if (list == null || !(!list.isEmpty())) {
            return null;
        }
        return (a) list.get(0);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f388428g = callback;
        return dispatch(dispatcher, this.f388427f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 764;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.StoryCgi.NetSceneStoryObjectOp", "netId : " + i16 + " errType :" + i17 + " errCode: " + i18 + " errMsg :" + str, null);
        com.tencent.mm.protobuf.f fVar = this.f388427f.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StoryOpResponse");
        int i19 = ((g26) fVar).f399578d;
        StringBuilder sb6 = new StringBuilder("respCount=");
        sb6.append(i19);
        m2.j("MicroMsg.StoryCgi.NetSceneStoryObjectOp", sb6.toString(), null);
        u0 u0Var = this.f388428g;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        } else {
            kotlin.jvm.internal.o.o("callback");
            throw null;
        }
    }
}
