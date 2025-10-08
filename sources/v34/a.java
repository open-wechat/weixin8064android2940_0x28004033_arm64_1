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
import wq4.ah0;
import wq4.bh0;
import wq4.e76;
import wq4.f76;

/* loaded from: classes8.dex */
public class a extends f {

    /* renamed from: d, reason: collision with root package name */
    public u0 f378042d;

    /* renamed from: e, reason: collision with root package name */
    public final o f378043e;

    /* renamed from: f, reason: collision with root package name */
    public final String f378044f;

    /* renamed from: g, reason: collision with root package name */
    public int f378045g;

    /* renamed from: h, reason: collision with root package name */
    public long f378046h;

    /* renamed from: i, reason: collision with root package name */
    public int f378047i;

    /* renamed from: m, reason: collision with root package name */
    public int f378048m;

    /* renamed from: n, reason: collision with root package name */
    public LinkedList f378049n;

    /* renamed from: o, reason: collision with root package name */
    public LinkedList f378050o;

    /* renamed from: p, reason: collision with root package name */
    public final int f378051p;

    public a(String str, int i16) {
        this.f378051p = 0;
        l lVar = new l();
        this.f378051p = i16;
        lVar.f66574a = new ah0();
        lVar.f66575b = new bh0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/entertalkroom";
        lVar.f66577d = 332;
        lVar.f66578e = 147;
        lVar.f66579f = 1000000147;
        o oVarA = lVar.a();
        this.f378043e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        ((ah0) fVar).f394770d = str;
        ((ah0) fVar).f394771e = i16;
        this.f378044f = str;
    }

    @Override // v34.f
    public String K() {
        return this.f378044f;
    }

    @Override // v34.f
    public int L() {
        return this.f378051p;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f378042d = u0Var;
        return dispatch(sVar, this.f378043e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 332;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 != 0 || i18 != 0) {
            this.f378042d.onSceneEnd(i17, i18, str, this);
            return;
        }
        bh0 bh0Var = (bh0) this.f378043e.f66621b.f66604a;
        m2.j("MicroMsg.NetSceneEnterTalkRoom", "resp %s", bh0Var.toString());
        this.f378045g = bh0Var.f395555d;
        this.f378046h = bh0Var.f395556e;
        this.f378047i = bh0Var.f395557f;
        this.f378048m = bh0Var.f395560i;
        LinkedList linkedList = bh0Var.f395559h;
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            f76 f76Var = (f76) it.next();
            if (!x8.K0(f76Var.f398857e)) {
                linkedList2.add(f76Var);
            }
        }
        this.f378049n = linkedList2;
        LinkedList linkedList3 = bh0Var.f395562n;
        LinkedList linkedList4 = new LinkedList();
        Iterator it5 = linkedList3.iterator();
        while (it5.hasNext()) {
            linkedList4.add((e76) it5.next());
        }
        this.f378050o = linkedList4;
        this.f378042d.onSceneEnd(i17, i18, str, this);
    }
}
