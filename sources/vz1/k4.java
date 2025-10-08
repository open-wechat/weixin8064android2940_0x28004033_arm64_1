package vz1;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import wq4.le;
import wq4.me;
import wq4.ml0;

/* loaded from: classes13.dex */
public class k4 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: m, reason: collision with root package name */
    public static final AtomicInteger f387368m = new AtomicInteger(0);

    /* renamed from: n, reason: collision with root package name */
    public static int f387369n = 0;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f387370d;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f387372f;

    /* renamed from: h, reason: collision with root package name */
    public final int f387374h;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f387371e = null;

    /* renamed from: g, reason: collision with root package name */
    public int f387373g = 0;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f387375i = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_fav_scene_xml_null_batch_get, true);

    public k4(LinkedList linkedList) {
        this.f387374h = 100;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new le();
        lVar.f66575b = new me();
        lVar.f66576c = "/cgi-bin/micromsg-bin/batchgetfavitem";
        lVar.f66577d = 402;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f387370d = lVar.a();
        this.f387372f = linkedList;
        f387368m.incrementAndGet();
        if (com.tencent.mm.sdk.platformtools.m2.k()) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.c4.b(true);
        }
        this.f387374h = v55.c1.f378898a.i(v55.y.RepairerConfig_Fav_SceneLimit_Int, 100);
        HashSet hashSet = new HashSet(linkedList);
        linkedList.clear();
        linkedList.addAll(hashSet);
        System.currentTimeMillis();
    }

    public static void K() {
        f387368m.decrementAndGet();
        com.tencent.mm.sdk.platformtools.m2.k();
    }

    public final boolean L() {
        boolean z16 = x8.q1((Integer) rg0.j1.u().d().l(8217, null)) == 0;
        LinkedList linkedList = this.f387372f;
        boolean z17 = linkedList != null && this.f387373g < linkedList.size();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchgetFav", "check needContinue, notInit %B indexOK %B", Boolean.valueOf(z16), Boolean.valueOf(z17));
        return !z16 && z17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchgetFav", "ashutest::doscene count:%d", Integer.valueOf(f387368m.get()));
        LinkedList linkedList = this.f387372f;
        if (linkedList == null || linkedList.isEmpty() || this.f387373g >= linkedList.size()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneBatchgetFav", "klem doScene, idlist size = " + linkedList.size() + ", begIndex = " + this.f387373g + ", xmlError = false", null);
            return -1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchgetFav", "ashutest::do netscene size %d, begIndex %d, total %s", Integer.valueOf(linkedList.size()), Integer.valueOf(this.f387373g), linkedList);
        if (x8.q1((Integer) rg0.j1.u().d().l(8217, null)) == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneBatchgetFav", "klem doScene, init not done, do not batchget", null);
            return -1;
        }
        com.tencent.mm.modelbase.o oVar = this.f387370d;
        le leVar = (le) oVar.f66620a.f66594a;
        LinkedList linkedList2 = new LinkedList();
        int i16 = this.f387373g;
        linkedList2.addAll(linkedList.subList(i16, Math.min(i16 + 15, linkedList.size())));
        leVar.f403990e = linkedList2;
        leVar.f403989d = linkedList2.size();
        this.f387373g += 15;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchgetFav", "ashutest::do netscene checkd size %d, %s", Integer.valueOf(linkedList2.size()), linkedList2);
        this.f387371e = u0Var;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 402;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        int i19;
        boolean z16;
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        Integer numValueOf3 = Integer.valueOf(i18);
        Integer numValueOf4 = Integer.valueOf(this.f387373g);
        LinkedList linkedList = this.f387372f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchgetFav", "netId %d errType %d errCode %d begIndex %d idListSize %d errMsg[%s]", numValueOf, numValueOf2, numValueOf3, numValueOf4, Integer.valueOf(linkedList.size()), str);
        AtomicInteger atomicInteger = f387368m;
        if (i17 != 0 || i18 != 0) {
            if (!L()) {
                K();
                this.f387371e.onSceneEnd(i17, i18, str, this);
                return;
            }
            int iDoScene = doScene(dispatcher(), this.f387371e);
            if (iDoScene != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchgetFav", "doScene ret:%s, minus sceneCount, cur:%s", Integer.valueOf(iDoScene), Integer.valueOf(atomicInteger.get()));
                K();
                return;
            }
            return;
        }
        me meVar = (me) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        int i26 = meVar.f404860d;
        LinkedList linkedList2 = meVar.f404861e;
        int size = linkedList2.size();
        if (i26 != size) {
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(size);
            objArr[1] = Integer.valueOf(i26);
            objArr[2] = Integer.valueOf(this.f387373g > linkedList.size() ? linkedList.size() % 15 : 15);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneBatchgetFav", "klem onGYNet resp list size:%d, return count %d, request count %d", objArr);
            if (!L()) {
                K();
                this.f387371e.onSceneEnd(i17, -1, str, this);
                return;
            }
            int iDoScene2 = doScene(dispatcher(), this.f387371e);
            if (iDoScene2 != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchgetFav", "doScene ret:%s, minus sceneCount, cur:%s", Integer.valueOf(iDoScene2), Integer.valueOf(atomicInteger.get()));
                K();
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchgetFav", "onGYNetEnd listSize:%s", Integer.valueOf(size));
        int i27 = 0;
        while (i27 < size) {
            ml0 ml0Var = (ml0) linkedList2.get(i27);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchgetFav", "klem onGYNet index:%s favid:%d, status:%d", Integer.valueOf(i27), Integer.valueOf(ml0Var.f404996d), Integer.valueOf(ml0Var.f404997e));
            if (ml0Var.f404997e == 0) {
                d2 d2VarZ7 = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().z7(ml0Var.f404996d);
                if (d2VarZ7 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneBatchgetFav", "klem onGYNet favid:%d not exist!", Integer.valueOf(ml0Var.f404996d));
                    i19 = size;
                    z16 = true;
                    i27++;
                    size = i19;
                } else {
                    String str2 = ml0Var.f404998f;
                    d2VarZ7.field_xml = str2;
                    d2VarZ7.Z0(str2);
                    d2VarZ7.field_flag = ml0Var.f404999g;
                    d2VarZ7.field_localSeq = ml0Var.f405001i;
                    i19 = size;
                    d2VarZ7.field_updateTime = (ml0Var.f405000h * 1000) + i27;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchgetFav", "field_update", null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchgetFav", "huahuahailang:item field_xml batgch get :\n %s", d2VarZ7.field_xml);
                    Boolean bool = Boolean.FALSE;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchgetFav", "data dealed needUpload:%b  needDownload:%b", bool, bool);
                    d2VarZ7.field_itemStatus = 10;
                    ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().H(d2VarZ7, gl.d4.COL_LOCALID);
                    o1.H0(d2VarZ7);
                    d2VarZ7.F0("MicroMsg.NetSceneBatchgetFav", d2.f387298z1);
                }
            } else {
                i19 = size;
            }
            z16 = true;
            if ((ml0Var.f404999g & 1) != 0) {
                o1.l(((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().z7(ml0Var.f404996d), null, 4);
            }
            i27++;
            size = i19;
        }
        ((g02.q) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka()).K3();
        if (L()) {
            int iDoScene3 = doScene(dispatcher(), this.f387371e);
            if (iDoScene3 != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchgetFav", "doScene ret:%s, minus sceneCount, cur:%s", Integer.valueOf(iDoScene3), Integer.valueOf(atomicInteger.get()));
                K();
                return;
            }
            return;
        }
        K();
        if (this.f387375i) {
            f387369n = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneBatchgetFav", "report sync flow end, retry count = " + f387369n, null);
        this.f387371e.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return this.f387374h;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(com.tencent.mm.modelbase.o1 o1Var) {
        if (o1Var == com.tencent.mm.modelbase.o1.EReachMaxLimit) {
            this.f387371e.onSceneEnd(3, -1, "EReachMaxLimit", this);
        }
    }
}
