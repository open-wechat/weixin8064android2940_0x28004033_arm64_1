package ff3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.Iterator;
import java.util.List;
import wq4.c05;
import wq4.d05;
import wq4.nk;

/* loaded from: classes4.dex */
public final class d extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f228699d;

    /* renamed from: e, reason: collision with root package name */
    public final o f228700e;

    public d(List biz_reqs) {
        kotlin.jvm.internal.o.g(biz_reqs, "biz_reqs");
        l lVar = new l();
        lVar.f66574a = new c05();
        lVar.f66575b = new d05();
        lVar.f66576c = "/cgi-bin/micromsg-bin/predownload_check";
        lVar.f66577d = 10910;
        o oVarA = lVar.a();
        this.f228700e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.PrevDownloadCheckRequest");
        c05 c05Var = (c05) fVar;
        if (w4.z(a3.f181960a)) {
            c05Var.f396035e = 1L;
        }
        Iterator it = biz_reqs.iterator();
        while (it.hasNext()) {
            c05Var.f396034d.add((nk) it.next());
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f228699d = callback;
        return dispatch(dispatcher, this.f228700e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 10910;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetScenePredownloadCheck", "onGYNetEnd errType: %s, errCode: %s, errMsg: %s.", Integer.valueOf(i17), Integer.valueOf(i18), str);
        u0 u0Var = this.f228699d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
