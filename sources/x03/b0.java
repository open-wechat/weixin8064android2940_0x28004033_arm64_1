package x03;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.ab3;
import wq4.bb3;
import wq4.lr4;
import wq4.nh5;
import yy0.j1;

/* loaded from: classes10.dex */
public class b0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f419190d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f419191e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f419192f;

    /* renamed from: g, reason: collision with root package name */
    public String f419193g;

    /* renamed from: h, reason: collision with root package name */
    public final List f419194h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public byte[] f419195i = null;

    /* renamed from: m, reason: collision with root package name */
    public boolean f419196m = false;

    /* renamed from: n, reason: collision with root package name */
    public final String f419197n;

    /* renamed from: o, reason: collision with root package name */
    public int f419198o;

    public b0(ab3 ab3Var, String str) {
        this.f419197n = "";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ab3Var;
        lVar.f66575b = new bb3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getpoilist";
        lVar.f66577d = 457;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f419191e = oVarA;
        ab3 ab3Var2 = (ab3) oVarA.f66620a.f66594a;
        int i16 = ab3Var2.f394595e;
        this.f419197n = str;
        boolean z16 = ab3Var2.f394597g.f405658d == 0;
        this.f419192f = z16;
        m2.j("MicroMsg.NetSceneGetPoiList", "lat: %f lng: %f scene: %d opcode: %d oriLat\uff1a %f oriLng: %f isAutoQuery: %s isFirst:%s, indoorSwitch:%s, buildingId:%s, poiFloor: %s", Double.valueOf(ab3Var2.f394599i), Double.valueOf(ab3Var2.f394598h), Integer.valueOf(ab3Var2.f394594d), Integer.valueOf(ab3Var2.f394595e), Double.valueOf(ab3Var2.f394601n), Double.valueOf(ab3Var2.f394600m), Integer.valueOf(ab3Var2.f394602o), Boolean.valueOf(z16), Integer.valueOf(ab3Var2.f394605r), ab3Var2.f394606s, ab3Var2.f394607t);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        m2.j("MicroMsg.NetSceneGetPoiList", "NetSceneGetPoiList done.", null);
        this.f419190d = u0Var;
        return dispatch(sVar, this.f419191e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 457;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        bb3 bb3Var = (bb3) this.f419191e.f66621b.f66604a;
        List list = this.f419194h;
        ((ArrayList) list).clear();
        String str2 = bb3Var.f395431m;
        this.f419193g = bb3Var.f395435q;
        this.f419198o = bb3Var.f395434p;
        LinkedList linkedList = bb3Var.f395426e;
        if (linkedList != null) {
            linkedList.size();
            if (linkedList.size() > 0) {
                String str3 = ((lr4) linkedList.get(0)).f404341e;
                String str4 = ((lr4) linkedList.get(0)).f404347n;
                String str5 = ((lr4) linkedList.get(0)).f404350q;
                String str6 = ((lr4) linkedList.get(0)).f404348o;
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((ArrayList) list).add(new com.tencent.mm.plugin.location.ui.impl.d0((lr4) it.next(), this.f419193g));
            }
        }
        nh5 nh5Var = bb3Var.f395429h;
        if (nh5Var != null) {
            this.f419195i = j1.d(nh5Var);
        }
        this.f419196m = bb3Var.f395428g == 1;
        this.f419190d.onSceneEnd(i17, i18, str, this);
    }
}
