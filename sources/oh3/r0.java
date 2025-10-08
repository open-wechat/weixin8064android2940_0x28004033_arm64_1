package oh3;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ab6;
import wq4.uf;
import wq4.vf;
import wq4.zk0;

/* loaded from: classes7.dex */
public class r0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f319798d;

    /* renamed from: g, reason: collision with root package name */
    public final mh3.b0 f319801g;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f319799e = null;

    /* renamed from: f, reason: collision with root package name */
    public String f319800f = "";

    /* renamed from: h, reason: collision with root package name */
    public final SparseArray f319802h = new SparseArray();

    /* renamed from: i, reason: collision with root package name */
    public final SparseBooleanArray f319803i = new SparseBooleanArray();

    /* renamed from: m, reason: collision with root package name */
    public int f319804m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f319805n = 0;

    public r0(mh3.b0 b0Var) {
        this.f319801g = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new uf();
        lVar.f66575b = new vf();
        lVar.f66576c = "/cgi-bin/micromsg-bin/batchtranscdnitem";
        lVar.f66577d = 632;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f319798d = lVar.a();
        this.f319801g = b0Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        String str;
        boolean z16;
        this.f319799e = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f319798d;
        uf ufVar = (uf) oVar.f66620a.f66594a;
        SparseArray sparseArray = this.f319802h;
        sparseArray.clear();
        SparseBooleanArray sparseBooleanArray = this.f319803i;
        sparseBooleanArray.clear();
        mh3.b0 b0Var = this.f319801g;
        String str2 = "MicroMsg.NetSceneTransCDN";
        if (b0Var.field_dataProto.f410838f.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneTransCDN", "doScene data list null", null);
            this.f319804m = -100;
            return -100;
        }
        LinkedList linkedList = new LinkedList();
        int i16 = this.f319805n;
        while (true) {
            if (i16 >= b0Var.field_dataProto.f410838f.size()) {
                str = str2;
                break;
            }
            zk0 zk0Var = (zk0) b0Var.field_dataProto.f410838f.get(i16);
            z16 = false;
            if (zk0Var.N && x8.K0(zk0Var.f416107s)) {
                str = str2;
                break;
            }
            if (x8.K0(zk0Var.f416107s)) {
                str = str2;
            } else {
                ab6 ab6Var = new ab6();
                ab6Var.f394609e = zk0Var.f416107s;
                ab6Var.f394610f = zk0Var.f416111u;
                ab6Var.f394611g = zk0Var.I;
                str = str2;
                ab6Var.f394612h = (int) zk0Var.R;
                String str3 = zk0Var.T;
                if (str3 == null) {
                    str3 = "";
                }
                ab6Var.f394608d = str3.hashCode();
                linkedList.add(ab6Var);
                sparseArray.put(ab6Var.f394608d, zk0Var);
                sparseBooleanArray.put(ab6Var.f394608d, false);
            }
            if (!x8.K0(zk0Var.f416085h)) {
                ab6 ab6Var2 = new ab6();
                ab6Var2.f394609e = zk0Var.f416085h;
                ab6Var2.f394610f = zk0Var.f416093m;
                ab6Var2.f394611g = 2;
                ab6Var2.f394612h = (int) zk0Var.f416118x0;
                String str4 = zk0Var.T;
                ab6Var2.f394608d = (str4 != null ? str4 : "").concat("@thumb").hashCode();
                linkedList.add(ab6Var2);
                sparseArray.put(ab6Var2.f394608d, zk0Var);
                sparseBooleanArray.put(ab6Var2.f394608d, true);
            }
            if (linkedList.size() >= 20) {
                break;
            }
            i16++;
            str2 = str;
        }
        z16 = true;
        this.f319805n = i16 + 1;
        ufVar.f411571d = linkedList.size();
        LinkedList linkedList2 = ufVar.f411572e;
        linkedList2.clear();
        linkedList2.addAll(linkedList);
        String str5 = str;
        com.tencent.mm.sdk.platformtools.m2.j(str5, "ashutest::data list size %d, need check size %d, nextIndex %d", Integer.valueOf(b0Var.field_dataProto.f410838f.size()), Integer.valueOf(sparseArray.size()), Integer.valueOf(this.f319805n));
        if (ufVar.f411571d > 0 && z16) {
            return dispatch(sVar, oVar, this);
        }
        this.f319800f = g2.g(b0Var.field_title, b0Var.field_desc, b0Var.field_dataProto);
        com.tencent.mm.sdk.platformtools.m2.s(str5, "doScene no more data", null);
        this.f319804m = -100;
        return -100;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 632;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        Iterator it;
        int i19 = i17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneTransCDN", "netId %d errType %d errCode %d localErrCode %d begIndex %d errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(this.f319804m), Integer.valueOf(this.f319805n), str);
        mh3.b0 b0Var = this.f319801g;
        if (i19 == 3 && this.f319804m == -100) {
            this.f319800f = g2.g(b0Var.field_title, b0Var.field_desc, b0Var.field_dataProto);
            this.f319799e.onSceneEnd(0, 0, str, this);
            return;
        }
        if (i19 != 0 || i18 != 0) {
            this.f319799e.onSceneEnd(i19, i18, str, this);
            return;
        }
        Iterator it5 = ((vf) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a).f412462e.iterator();
        while (it5.hasNext()) {
            ab6 ab6Var = (ab6) it5.next();
            zk0 zk0Var = (zk0) this.f319802h.get(ab6Var.f394608d);
            if (zk0Var != null) {
                if (this.f319803i.get(ab6Var.f394608d)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneTransCDN", "trans end, client id[%d], dataId[%s], isThumb[true], old thumb url[%s], new thumb url[%s], old size[%d], new size[%d]", Integer.valueOf(ab6Var.f394608d), zk0Var.T, zk0Var.f416085h, ab6Var.f394609e, Long.valueOf(zk0Var.f416118x0), Long.valueOf(ab6Var.f394612h));
                    zk0Var.g0(ab6Var.f394609e);
                    zk0Var.f0(ab6Var.f394610f);
                    if (!x8.K0(ab6Var.f394609e) && !x8.K0(ab6Var.f394610f)) {
                        long j16 = ab6Var.f394612h;
                        if (j16 > 0) {
                            zk0Var.O0(j16);
                            it = it5;
                            it5 = it;
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneTransCDN", "match error server return", null);
                    it = it5;
                    i19 = 3;
                    it5 = it;
                } else {
                    it = it5;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneTransCDN", "trans end, client id[%d], dataId[%s], isThumb[false], old url[%s], new url[%s], old size[%d], new size[%d]", Integer.valueOf(ab6Var.f394608d), zk0Var.T, zk0Var.f416107s, ab6Var.f394609e, Long.valueOf(zk0Var.R), Long.valueOf(ab6Var.f394612h));
                    zk0Var.e0(ab6Var.f394609e);
                    zk0Var.d0(ab6Var.f394610f);
                    if (!x8.K0(ab6Var.f394609e) && !x8.K0(ab6Var.f394610f)) {
                        long j17 = ab6Var.f394612h;
                        if (j17 > 0) {
                            zk0Var.u0(j17);
                            it5 = it;
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneTransCDN", "match error server return", null);
                    i19 = 3;
                    it5 = it;
                }
            }
        }
        boolean z16 = true;
        boolean z17 = this.f319805n < b0Var.field_dataProto.f410838f.size();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneTransCDN", "check need continue, indexOK %B", Boolean.valueOf(z17));
        if (z17) {
            z16 = doScene(dispatcher(), this.f319799e) == -100;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneTransCDN", "do callback", null);
            this.f319800f = g2.g(b0Var.field_title, b0Var.field_desc, b0Var.field_dataProto);
            this.f319799e.onSceneEnd(i19, i18, str, this);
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
