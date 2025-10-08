package n73;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rn0.q;
import wq4.bm5;
import wq4.cm5;
import wq4.g8;

/* loaded from: classes7.dex */
public class g extends n1 implements l0 {

    /* renamed from: d */
    public final o f309274d;

    /* renamed from: e */
    public u0 f309275e;

    /* renamed from: f */
    public final String f309276f;

    /* renamed from: g */
    public final String f309277g;

    /* renamed from: h */
    public final int f309278h;

    /* renamed from: i */
    public final String f309279i;

    /* renamed from: m */
    public final String f309280m;

    /* renamed from: n */
    public final String f309281n;

    /* renamed from: o */
    public final String f309282o;

    public g(String str, String str2, int i16, String str3, String str4, String str5, String str6) {
        this.f309276f = str;
        this.f309277g = str2;
        this.f309278h = i16;
        this.f309279i = str3;
        this.f309280m = str4;
        this.f309281n = str5;
        this.f309282o = str6;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new bm5();
        lVar.f66575b = new cm5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/sendappmsg";
        lVar.f66577d = 222;
        lVar.f66578e = 107;
        lVar.f66579f = 1000000107;
        this.f309274d = lVar.a();
        m2.j("MicroMsg.MsgSynchronizeSendAppMsgNetScene", "MsgSynchronizeSendAppMsgNetScene action[%s], messagaction[%s], fileId[%s], fileLen[%d], selfName[%s], stack[%s]", str4, str4, str, Integer.valueOf(i16), str3, new c4());
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f309275e = u0Var;
        q qVar = new q();
        qVar.f347423f = "ChatSync";
        qVar.f347427g = "ChatSync";
        qVar.f347435i = 35;
        qVar.f347439j = this.f309276f;
        String str = this.f309277g;
        qVar.S = str;
        qVar.f347447l = this.f309278h;
        qVar.T = str;
        qVar.I = 0;
        qVar.f347431h = "phone";
        qVar.X = this.f309280m;
        qVar.f347467q = "supportAfterSleep,supportGetMore";
        qVar.f347451m = this.f309281n;
        qVar.f347490v2 = this.f309282o;
        o oVar = this.f309274d;
        bm5 bm5Var = (bm5) oVar.f66620a.f66594a;
        g8 g8Var = new g8();
        String str2 = this.f309279i;
        g8Var.f399673d = str2;
        g8Var.f399675f = qVar.f347419e;
        g8Var.f399677h = 35;
        g8Var.f399676g = str2;
        g8Var.f399678i = q.s(qVar, null, null, 0, 0);
        g8Var.f399679m = (int) x8.i1();
        bm5Var.f395723d = g8Var;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 222;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.MsgSynchronizeSendAppMsgNetScene", "msgSynchronize sendAppMsg onGYNetEnd. [%d,%d,%s]", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f309275e.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }
}
