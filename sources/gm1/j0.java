package gm1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import j61.y1;
import java.util.LinkedList;
import wq4.k33;
import wq4.l33;

/* loaded from: classes4.dex */
public class j0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f254438d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f254439e;

    /* renamed from: f */
    public LinkedList f254440f;

    /* renamed from: g */
    public int f254441g;

    /* renamed from: h */
    public int f254442h;

    /* renamed from: i */
    public int f254443i;

    public j0(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new k33();
        lVar.f66575b = new l33();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getcardserial";
        lVar.f66577d = y1.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254438d = oVarA;
        ((k33) oVarA.f66620a.f66594a).f402844d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254439e = u0Var;
        return dispatch(sVar, this.f254438d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return y1.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetCardSerial", "onGYNetEnd, errType = %d, errCode = %d", Integer.valueOf(i17), Integer.valueOf(i18));
        if (i17 == 0 && i18 == 0) {
            l33 l33Var = (l33) this.f254438d.f66621b.f66604a;
            this.f254440f = l33Var.f403714d;
            this.f254441g = l33Var.f403715e;
            this.f254442h = l33Var.f403716f;
            this.f254443i = l33Var.f403717g;
        }
        m2.j("MicroMsg.NetSceneGetCardSerial", "onGYNetEnd, resp request_time = %d, request_count = %d, refresh_interval = %d,", Integer.valueOf(this.f254441g), Integer.valueOf(this.f254442h), Integer.valueOf(this.f254443i));
        if (this.f254440f != null) {
            m2.j("MicroMsg.NetSceneGetCardSerial", "onGYNetEnd, resp codes size is " + this.f254440f.size(), null);
        }
        this.f254439e.onSceneEnd(i17, i18, str, this);
    }
}
