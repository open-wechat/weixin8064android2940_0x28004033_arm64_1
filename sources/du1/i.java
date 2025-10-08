package du1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.xd;
import wq4.yd;

/* loaded from: classes9.dex */
public class i extends n1 implements l0 {

    /* renamed from: d */
    public u0 f216088d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f216089e;

    public i(LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        xd xdVar = new xd();
        xdVar.f414214f = linkedList;
        xdVar.f414213e = 1;
        lVar.f66574a = xdVar;
        lVar.f66575b = new yd();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmbatchemojidownload";
        lVar.f66577d = 697;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f216089e = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f216088d = u0Var;
        return dispatch(sVar, this.f216089e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 697;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.emoji.NetSceneCheckEmoijExistByp", "errType:%d, errCode:%d", Integer.valueOf(i17), Integer.valueOf(i18));
        if (i17 != 0 || i18 != 0) {
            this.f216088d.onSceneEnd(i17, i18, str, this);
            return;
        }
        LinkedList linkedList = ((yd) this.f216089e.f66621b.f66604a).f415114g;
        if (linkedList == null || linkedList.size() <= 0) {
            m2.j("MicroMsg.emoji.NetSceneCheckEmoijExistByp", "Change MD5 to URL failed.", null);
        }
        this.f216088d.onSceneEnd(i17, i18, str, this);
    }
}
