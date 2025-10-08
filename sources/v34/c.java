package v34;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.f76;
import wq4.gf3;
import wq4.hf3;

/* loaded from: classes4.dex */
public class c extends f {

    /* renamed from: d */
    public u0 f378054d;

    /* renamed from: e */
    public final o f378055e;

    /* renamed from: f */
    public final String f378056f;

    /* renamed from: g */
    public int f378057g;

    /* renamed from: h */
    public LinkedList f378058h;

    /* renamed from: i */
    public final int f378059i;

    public c(int i16, long j16, String str, int i17) {
        this.f378059i = 0;
        this.f378059i = i17;
        l lVar = new l();
        lVar.f66574a = new gf3();
        lVar.f66575b = new hf3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/gettalkroommember";
        lVar.f66577d = 336;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f378055e = oVarA;
        gf3 gf3Var = (gf3) oVarA.f66620a.f66594a;
        gf3Var.f399854d = i16;
        gf3Var.f399855e = j16;
        this.f378056f = str;
        gf3Var.f399856f = i17;
    }

    @Override // v34.f
    public String K() {
        return this.f378056f;
    }

    @Override // v34.f
    public int L() {
        return this.f378059i;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f378054d = u0Var;
        return dispatch(sVar, this.f378055e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 336;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 != 0 || i18 != 0) {
            this.f378054d.onSceneEnd(i17, i18, str, this);
            return;
        }
        hf3 hf3Var = (hf3) this.f378055e.f66621b.f66604a;
        m2.j("MicroMsg.NetSceneGetTalkRoomMember", "resp %s", hf3Var.toString());
        this.f378057g = hf3Var.f400759d;
        LinkedList linkedList = hf3Var.f400761f;
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            f76 f76Var = (f76) it.next();
            if (!x8.K0(f76Var.f398857e)) {
                linkedList2.add(f76Var);
            }
        }
        this.f378058h = linkedList2;
        this.f378054d.onSceneEnd(i17, i18, str, this);
    }
}
