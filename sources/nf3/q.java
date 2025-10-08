package nf3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import java.util.LinkedList;
import wq4.kz4;
import wq4.lz4;

/* loaded from: classes2.dex */
public class q extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f310935d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f310936e;

    /* renamed from: f, reason: collision with root package name */
    public String f310937f;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f310938g;

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f310939h;

    public q(LinkedList linkedList, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new kz4();
        lVar.f66575b = new lz4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/presubmitorder";
        lVar.f66577d = 554;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f310936e = oVarA;
        kz4 kz4Var = (kz4) oVarA.f66620a.f66594a;
        kz4Var.f403625e = linkedList;
        kz4Var.f403624d = linkedList != null ? linkedList.size() : 0;
        kz4Var.f403626f = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f310935d = u0Var;
        return dispatch(sVar, this.f310936e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 554;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        int i19;
        lz4 lz4Var = (lz4) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 == 0 && i18 == 0 && lz4Var.f404528g == 0) {
            String str2 = lz4Var.f404527f;
            this.f310938g = lz4Var.f404526e;
            this.f310937f = str2;
            this.f310939h = lz4Var.f404530i;
        }
        if (i18 == 0 && (i19 = lz4Var.f404528g) != 0) {
            str = lz4Var.f404529h;
            i18 = i19;
        }
        this.f310935d.onSceneEnd(i17, i18, str, this);
    }
}
