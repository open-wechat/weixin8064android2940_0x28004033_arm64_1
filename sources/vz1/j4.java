package vz1;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import wq4.jb6;
import wq4.n80;
import wq4.td;
import wq4.ud;

/* loaded from: classes4.dex */
public class j4 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f387357d;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f387359f;

    /* renamed from: h, reason: collision with root package name */
    public final Map f387361h;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f387358e = null;

    /* renamed from: g, reason: collision with root package name */
    public int f387360g = 0;

    public j4(LinkedList linkedList, Map map) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new td();
        lVar.f66575b = new ud();
        lVar.f66576c = "/cgi-bin/micromsg-bin/batchdelfavitem";
        lVar.f66577d = 403;
        lVar.f66578e = 194;
        lVar.f66579f = 1000000194;
        this.f387357d = lVar.a();
        this.f387359f = linkedList;
        this.f387361h = map;
    }

    public final boolean K() {
        boolean z16 = false;
        LinkedList linkedList = this.f387359f;
        if (linkedList != null && this.f387360g < linkedList.size()) {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchDelFavItem", "check need continue, indexOK %B", Boolean.valueOf(z16));
        return z16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        LinkedList linkedList;
        LinkedList linkedList2 = this.f387359f;
        if (linkedList2 == null || linkedList2.isEmpty() || this.f387360g >= linkedList2.size()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneBatchDelFavItem", "klem doScene idList null, begIndex %d", Integer.valueOf(this.f387360g));
            return -1;
        }
        this.f387358e = u0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchDelFavItem", "ashutest::do netscene size %d, begIndex %d, total %s", Integer.valueOf(linkedList2.size()), Integer.valueOf(this.f387360g), linkedList2);
        com.tencent.mm.modelbase.o oVar = this.f387357d;
        td tdVar = (td) oVar.f66620a.f66594a;
        tdVar.f410682e.clear();
        int i16 = this.f387360g;
        int i17 = 0;
        while (true) {
            int size = linkedList2.size();
            linkedList = tdVar.f410684g;
            if (i16 >= size) {
                break;
            }
            int iIntValue = ((Integer) linkedList2.get(i16)).intValue();
            if (iIntValue > 0) {
                tdVar.f410682e.add(Integer.valueOf(iIntValue));
                i17++;
                String str = (String) this.f387361h.get(Integer.valueOf(iIntValue));
                if (!x8.K0(str)) {
                    jb6 jb6Var = new jb6();
                    jb6Var.f402257e = iIntValue;
                    jb6Var.f402256d = str;
                    linkedList.add(jb6Var);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchDelFavItem", "id = " + iIntValue + ", ctx = " + str, null);
                }
            }
            if (i17 >= 20) {
                break;
            }
            i16++;
        }
        this.f387360g = i16 + 1;
        tdVar.f410681d = tdVar.f410682e.size();
        tdVar.f410683f = linkedList.size();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchDelFavItem", "id size = " + tdVar.f410681d + ", ctx size = " + tdVar.f410683f, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchDelFavItem", "ashutest::do netscene checkd size %d, %s", Integer.valueOf(tdVar.f410681d), tdVar.f410682e);
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 403;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchDelFavItem", "netId %d errType %d errCode %d begIndex %d idListSize %d errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(this.f387360g), Integer.valueOf(this.f387359f.size()), str);
        if (i17 != 0 || i18 != 0) {
            if (K()) {
                doScene(dispatcher(), this.f387358e);
                return;
            } else {
                this.f387358e.onSceneEnd(i17, i18, str, this);
                return;
            }
        }
        LinkedList linkedList = ((ud) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a).f411546e;
        if (linkedList == null || linkedList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneBatchDelFavItem", "klem onGYNet resp list null", null);
            if (K()) {
                doScene(dispatcher(), this.f387358e);
                return;
            } else {
                this.f387358e.onSceneEnd(i17, i18, str, this);
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchDelFavItem", "klem onGYNet respList size:%d", Integer.valueOf(linkedList.size()));
        for (int i19 = 0; i19 < linkedList.size(); i19++) {
            n80 n80Var = (n80) linkedList.get(i19);
            if (n80Var.f405485d < 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneBatchDelFavItem", "klem onGYNet favId:%d, delete failed", Integer.valueOf(n80Var.f405486e));
            } else {
                arrayList.add(Integer.valueOf(n80Var.f405486e));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchDelFavItem", "klem onGYNet favId:%d deleted", Integer.valueOf(n80Var.f405486e));
            }
        }
        o1.v0(arrayList);
        if (K()) {
            doScene(dispatcher(), this.f387358e);
        } else {
            this.f387358e.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 10;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }
}
