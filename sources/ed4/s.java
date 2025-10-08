package ed4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.ua;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.fq6;
import wq4.gq6;
import wq4.iq6;

/* loaded from: classes13.dex */
public class s extends e0 {
    public s(int i16, long j16, int i17, int i18, int i19, int[] iArr, LinkedList linkedList) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new fq6();
        lVar.f66575b = new gq6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/voipRedirect";
        lVar.f66577d = ua.CTRL_INDEX;
        lVar.f66578e = 240;
        lVar.f66579f = 1000000240;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f220545d = oVarA;
        fq6 fq6Var = (fq6) oVarA.f66620a.f66594a;
        fq6Var.f399302d = i16;
        fq6Var.f399303e = j16;
        fq6Var.f399304f = i17;
        fq6Var.f399305g = i18;
        fq6Var.f399306h = i19;
        fq6Var.f399313r = System.currentTimeMillis();
        int i26 = 0;
        int i27 = 0;
        while (i26 < i19) {
            iq6 iq6Var = new iq6();
            int i28 = i27 + 1;
            iq6Var.f401814d = iArr[i27];
            int i29 = i28 + 1;
            iq6Var.f401815e = iArr[i28];
            int i36 = i29 + 1;
            iq6Var.f401816f = iArr[i29];
            int i37 = i36 + 1;
            iq6Var.f401817g = iArr[i36];
            iq6Var.f401818h = iArr[i37];
            fq6Var.f399307i.add(iq6Var);
            i26++;
            i27 = i37 + 1;
        }
        fq6Var.f399308m = this.f220548g.f166478x.Q1.B != 0 ? (int) ((System.currentTimeMillis() - this.f220548g.f166478x.Q1.B) / 1000) : 0;
        if (linkedList != null) {
            fq6Var.f399309n = linkedList.size();
            fq6Var.f399310o = linkedList;
        }
    }

    @Override // ed4.e0
    public void L(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 != 0 || i18 != 0) {
            m2.j("MicroMsg.Voip.Redirect", "Redirect error", null);
            return;
        }
        gq6 gq6Var = (gq6) this.f220545d.f66621b.f66604a;
        if (gq6Var != null) {
            m2.j("MicroMsg.Voip.Redirect", "roomId:%d, roomKey:%s, member:%d", Integer.valueOf(gq6Var.f400181d), Long.valueOf(gq6Var.f400186i), Integer.valueOf(gq6Var.f400187m));
        }
    }

    @Override // ed4.e0
    public u0 M() {
        return new r(this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return ua.CTRL_INDEX;
    }
}
