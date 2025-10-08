package uv0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import wq4.gh6;
import wq4.hh6;
import wq4.nh5;
import wq4.oh5;

/* loaded from: classes11.dex */
public class b extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f376188d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f376189e;

    /* renamed from: f, reason: collision with root package name */
    public final String f376190f;

    /* renamed from: g, reason: collision with root package name */
    public final String f376191g;

    /* renamed from: h, reason: collision with root package name */
    public final String f376192h;

    /* renamed from: i, reason: collision with root package name */
    public final int f376193i;

    /* renamed from: m, reason: collision with root package name */
    public final int f376194m;

    /* renamed from: n, reason: collision with root package name */
    public final int f376195n;

    /* renamed from: p, reason: collision with root package name */
    public final int f376197p;

    /* renamed from: o, reason: collision with root package name */
    public int f376196o = 0;

    /* renamed from: q, reason: collision with root package name */
    public final e4 f376198q = new e4(new a(this), true);

    public b(String str, int i16, int i17, int i18, int i19) {
        this.f376190f = null;
        this.f376191g = null;
        this.f376192h = null;
        this.f376193i = 0;
        this.f376194m = 0;
        this.f376195n = 0;
        this.f376197p = 5;
        StringBuilder sb6 = new StringBuilder("");
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        this.f376190f = sb6.toString();
        this.f376192h = str;
        this.f376197p = i16;
        this.f376193i = i17;
        this.f376194m = i18;
        this.f376195n = i19;
        this.f376191g = rj.k.g(w6.O(str, 0, (int) w6.l(str)));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) throws Throwable {
        this.f376188d = u0Var;
        String str = this.f376192h;
        int iL = (int) w6.l(str);
        eo.k.c();
        int i16 = this.f376196o;
        if (iL <= 0) {
            m2.e("MicroMsg.NetSceneUploadMedia", "read failed :" + str, null);
            return -1;
        }
        int i17 = iL - i16;
        if (i17 > 3960) {
            i17 = 3960;
        }
        m2.j("MicroMsg.NetSceneUploadMedia", eo.k.c() + " read file:" + str + " filelen:" + iL + " oldoff:" + this.f376196o + "  canReadLen " + i17, null);
        byte[] bArrO = w6.O(str, this.f376196o, i17);
        if (bArrO == null) {
            m2.e("MicroMsg.NetSceneUploadMedia", "read data error", null);
            return -1;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new gh6();
        lVar.f66575b = new hh6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmuploadmedia";
        lVar.f66577d = 240;
        lVar.f66578e = 111;
        lVar.f66579f = 1000000111;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f376189e = oVarA;
        gh6 gh6Var = (gh6) oVarA.f66620a.f66594a;
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = this.f376190f;
        oh5Var.f406578e = true;
        gh6Var.f399928d = oh5Var;
        nh5 nh5Var = new nh5();
        nh5Var.d(bArrO);
        gh6Var.f399933i = nh5Var;
        gh6Var.f399932h = bArrO.length;
        oh5 oh5Var2 = new oh5();
        oh5Var2.f406577d = this.f376191g;
        oh5Var2.f406578e = true;
        gh6Var.f399929e = oh5Var2;
        gh6Var.f399930f = iL;
        gh6Var.f399931g = this.f376196o;
        gh6Var.f399934m = this.f376197p;
        gh6Var.f399935n = 1;
        gh6Var.f399936o = this.f376193i;
        gh6Var.f399937p = this.f376194m;
        gh6Var.f399938q = this.f376195n;
        return dispatch(sVar, this.f376189e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 240;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        updateDispatchId(i16);
        eo.k.c();
        com.tencent.mm.modelbase.o oVar = (com.tencent.mm.modelbase.o) v0Var;
        gh6 gh6Var = (gh6) oVar.f66620a.f66594a;
        String str2 = ((hh6) oVar.f66621b.f66604a).f400800d;
        Integer numValueOf = Integer.valueOf(gh6Var.f399930f);
        Integer numValueOf2 = Integer.valueOf(gh6Var.f399932h);
        Integer numValueOf3 = Integer.valueOf(gh6Var.f399931g);
        String str3 = this.f376192h;
        m2.j("MicroMsg.NetSceneUploadMedia", "fileName:%s, md5:%s, totalLen:%d, dataLen:%d, startPos:%d", str3, str2, numValueOf, numValueOf2, numValueOf3);
        if (i17 == 0 && i18 == 0) {
            if (gh6Var.f399930f <= gh6Var.f399932h + gh6Var.f399931g && str2 != null && !str2.equals("0")) {
                this.f376188d.onSceneEnd(i17, i18, str, this);
                return;
            } else {
                this.f376196o = gh6Var.f399931g + gh6Var.f399933i.f405658d;
                this.f376198q.c(500L, 500L);
                return;
            }
        }
        m2.e("MicroMsg.NetSceneUploadMedia", eo.k.c() + " onGYNetEnd file:" + str3 + " errType:" + i17 + " errCode:" + i18, null);
        this.f376188d.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 60;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }
}
