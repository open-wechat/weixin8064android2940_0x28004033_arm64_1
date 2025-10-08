package ff3;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import rd5.t0;
import ug0.o;
import we3.n;
import wq4.d05;

/* loaded from: classes4.dex */
public final class g extends ug0.g implements u0 {

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f228703f;

    /* renamed from: g, reason: collision with root package name */
    public final long f228704g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(o plugin) {
        super(plugin);
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f228703f = new ArrayList();
        this.f228704g = 60000L;
    }

    public final void I3() {
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        gf3.j jVar = nVar.B;
        kotlin.jvm.internal.o.f(jVar, "getC2CMsgPreDownloader(...)");
        jVar.h(false);
        n nVar2 = (n) n0.c(n.class);
        nVar2.requireAccountInitialized();
        nVar2.B.g();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.PreDownloadCheckPLC", "pre download cgi scene end, errType:" + i16 + ", errCode:" + i17 + ", errMsg:" + str, null);
        if (i16 == 0 && i17 == 0) {
            kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.priority.model.precheck.NetScenePredownloadCheck");
            com.tencent.mm.protobuf.f fVar = ((d) n1Var).f228700e.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.PrevDownloadCheckResponse");
            ((t0) t0.f344539d).g(new e((d05) fVar));
            return;
        }
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        bf3.k kVar = nVar.f391484u.f15070b;
        if (kVar != null) {
            kVar.sendEmptyMessageDelayed(2, 300000L);
        }
    }
}
