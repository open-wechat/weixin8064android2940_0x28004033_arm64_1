package o01;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.wxmm.v2helper;
import java.util.LinkedList;
import wq4.b75;
import wq4.c75;

/* loaded from: classes8.dex */
public class p extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f315835d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f315836e;

    /* renamed from: f, reason: collision with root package name */
    public final int f315837f;

    public p(int i16) {
        this.f315837f = 0;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new b75();
        lVar.f66575b = new c75();
        lVar.f66576c = "/cgi-bin/micromsg-bin/rcptinforemove";
        lVar.f66577d = v2helper.EMethodEhanceHeadsetEC;
        lVar.f66578e = 201;
        lVar.f66579f = 1000000201;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f315836e = oVarA;
        this.f315837f = i16;
        ((b75) oVarA.f66620a.f66594a).f395357d = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f315835d = u0Var;
        return dispatch(sVar, this.f315836e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return v2helper.EMethodEhanceHeadsetEC;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            c75 c75Var = (c75) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            LinkedList linkedList = c75Var.f396213e.f414058e;
            if (linkedList != null) {
                linkedList.size();
                m01.l.aa();
                m01.l.fa().j(c75Var.f396213e.f414058e);
                m01.l.aa();
                m01.l.fa().i();
            }
        }
        this.f315835d.onSceneEnd(i17, i18, str, this);
    }
}
