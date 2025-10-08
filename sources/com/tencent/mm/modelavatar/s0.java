package com.tencent.mm.modelavatar;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.ne;
import wq4.oe;

/* loaded from: classes4.dex */
public class s0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f66431d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f66432e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f66433f = null;

    public s0(LinkedList linkedList) {
        this.f66432e = null;
        this.f66432e = linkedList;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        LinkedList linkedList = this.f66432e;
        if (linkedList == null || linkedList.size() <= 0) {
            m2.e("MicroMsg.NetSceneBatchGetHeadImg", eo.k.c() + "doScene ReqSize==0", null);
            return -1;
        }
        this.f66431d = u0Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ne();
        lVar.f66575b = new oe();
        lVar.f66576c = "/cgi-bin/micromsg-bin/batchgetheadimg";
        lVar.f66577d = 123;
        lVar.f66578e = 15;
        lVar.f66579f = 1000000015;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        ne neVar = (ne) oVarA.f66620a.f66594a;
        neVar.f405606e = linkedList;
        neVar.f405605d = linkedList.size();
        return dispatch(sVar, oVarA, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 123;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f66433f = ((oe) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a).f406503e;
        this.f66431d.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 20;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return p1.EOk;
    }
}
