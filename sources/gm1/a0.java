package gm1;

import com.tencent.mm.modelbase.n1;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.fe;
import wq4.ge;

/* loaded from: classes8.dex */
public class a0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f254376d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f254377e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f254378f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f254379g = new LinkedList();

    public a0(LinkedList linkedList) {
        this.f254378f = linkedList;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new fe();
        lVar.f66575b = new ge();
        lVar.f66576c = "/cgi-bin/micromsg-bin/batchgetcarditem";
        lVar.f66577d = 1074;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254376d = oVarA;
        fe feVar = (fe) oVarA.f66620a.f66594a;
        LinkedList linkedList2 = new LinkedList();
        if (linkedList != null && linkedList.size() != 0) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                r0 r0Var = (r0) it.next();
                if (r0Var != null) {
                    linkedList2.add(r0Var.field_cardUserId);
                }
            }
        }
        feVar.f399002d = linkedList2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254377e = u0Var;
        return dispatch(sVar, this.f254376d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1074;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0188  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r18, int r19, int r20, java.lang.String r21, com.tencent.mm.network.v0 r22, byte[] r23) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gm1.a0.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }
}
