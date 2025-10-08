package gm1;

import android.text.TextUtils;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.de;
import wq4.ee;
import wq4.o06;

/* loaded from: classes11.dex */
public class b0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f254387d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f254388e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f254389f;

    /* renamed from: g, reason: collision with root package name */
    public final String f254390g;

    public b0(LinkedList linkedList, o06 o06Var, int i16) {
        this(linkedList, o06Var, i16, "");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254388e = u0Var;
        return dispatch(sVar, this.f254387d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1099;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBatchGetCardItem", "onGYNetEnd, errType = %d, errCode = %d", Integer.valueOf(i17), Integer.valueOf(i18));
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneBatchGetCardItem", "onGYNetEnd, batch get fail, errType = %d, errCode = %d", Integer.valueOf(i17), Integer.valueOf(i18));
            this.f254388e.onSceneEnd(i17, i18, str, this);
            return;
        }
        String str2 = ((ee) this.f254387d.f66621b.f66604a).f398116d;
        if (TextUtils.isEmpty(str2)) {
            m2.e("MicroMsg.NetSceneBatchGetCardItem", "onGYNetEnd fail, resp json_ret is null", null);
            this.f254388e.onSceneEnd(4, -1, null, this);
            return;
        }
        ArrayList arrayListC = um1.t.c(str2);
        if (arrayListC != null) {
            um1.a0.J();
            this.f254389f.addAll(arrayListC);
        }
        this.f254388e.onSceneEnd(0, 0, str, this);
    }

    public b0(LinkedList linkedList, o06 o06Var, int i16, String str) {
        this.f254389f = new LinkedList();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new de();
        lVar.f66575b = new ee();
        lVar.f66576c = "/cgi-bin/micromsg-bin/batchgetcarditembytpinfo";
        lVar.f66577d = 1099;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254387d = oVarA;
        de deVar = (de) oVarA.f66620a.f66594a;
        deVar.f397297d = linkedList;
        deVar.f397298e = o06Var;
        deVar.f397299f = i16;
        this.f254390g = str;
    }
}
