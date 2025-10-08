package pl1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import wq4.ap;
import wq4.ep;
import wq4.fp;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes7.dex */
public abstract class a extends n1 implements l0 {

    /* renamed from: h */
    public static final Set f328115h = Collections.synchronizedSet(new HashSet());

    /* renamed from: d */
    public final ap f328116d;

    /* renamed from: e */
    public final o f328117e;

    /* renamed from: f */
    public u0 f328118f;

    /* renamed from: g */
    public final ep f328119g;

    public a(int i16, ap pack) {
        kotlin.jvm.internal.o.g(pack, "pack");
        this.f328116d = pack;
        ep epVar = new ep();
        this.f328119g = epVar;
        l lVar = new l();
        epVar.f398357e = pack;
        epVar.f398356d = i16;
        lVar.f66574a = epVar;
        fp fpVar = new fp();
        fpVar.setBaseResponse(new kd());
        fpVar.getBaseResponse().f403045e = new oh5();
        lVar.f66575b = fpVar;
        lVar.f66576c = "/cgi-bin/micromsg-bin/bypsend";
        lVar.f66577d = 3862;
        this.f328117e = lVar.a();
    }

    public long K() {
        return 0L;
    }

    public void L(int i16, int i17, String str, fp resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
    }

    public void M(fp resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f328118f = u0Var;
        f328115h.add(Long.valueOf(K()));
        return dispatch(sVar, this.f328117e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3862;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 rr5, byte[] bArr) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        com.tencent.mm.protobuf.f fVar = this.f328117e.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.BypSendResponse");
        fp fpVar = (fp) fVar;
        m2.j("Byp.CgiBypSend", "[onCgiBack] errType=" + i17 + " errCode=" + i18 + " errMsg=" + str + " resp=" + fpVar, null);
        f328115h.remove(Long.valueOf(K()));
        if (i17 == 0 && i18 == 0) {
            M(fpVar);
        } else {
            L(i17, i18, str, fpVar);
        }
        u0 u0Var = this.f328118f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
