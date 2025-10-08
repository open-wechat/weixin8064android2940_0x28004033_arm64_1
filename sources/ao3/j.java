package ao3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.scanner.model.e0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import rd5.t0;
import rg0.j1;
import wq4.oi5;

/* loaded from: classes13.dex */
public final class j extends q implements u0 {

    /* renamed from: e, reason: collision with root package name */
    public final long f8288e;

    /* renamed from: f, reason: collision with root package name */
    public final xn3.n f8289f;

    /* renamed from: g, reason: collision with root package name */
    public final g f8290g;

    /* renamed from: h, reason: collision with root package name */
    public final int f8291h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f8292i;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f8293m;

    public j(long j16, xn3.n request, g callback) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f8288e = j16;
        this.f8289f = request;
        this.f8290g = callback;
        this.f8293m = new ArrayList();
        this.f8291h = request.f425485c;
    }

    public final void a(int i16, int i17, String str) {
        ((t0) t0.f344539d).B(new h(i16, this, i17, str));
        this.f8290g.g(this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        Integer numValueOf = n1Var != null ? Integer.valueOf(n1Var.hashCode()) : null;
        n1 n1Var2 = this.f8289f.f425487e;
        if (kotlin.jvm.internal.o.b(numValueOf, n1Var2 != null ? Integer.valueOf(n1Var2.hashCode()) : null)) {
            this.f8309d = true;
            StringBuilder sb6 = new StringBuilder("retrieval onSceneEnd errType: ");
            sb6.append(i16);
            sb6.append(", errCode: ");
            sb6.append(i17);
            sb6.append(", errMsg: ");
            sb6.append(str);
            sb6.append(", type: ");
            sb6.append(n1Var != null ? Integer.valueOf(n1Var.getType()) : null);
            m2.j("MicroMsg.AiScanImageRetrievalTask", sb6.toString(), null);
            j1.d().s(5057, this);
            if (n1Var != null && n1Var.getType() == 5057) {
                if (i16 != 0 || i17 != 0) {
                    a(this.f8291h, i17, str);
                    return;
                }
                kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.scanner.model.NetSceneBizAiScanImageRetrievalV2");
                com.tencent.mm.protobuf.f fVar = ((e0) n1Var).f149519e.f66621b.f66604a;
                oi5 oi5Var = fVar != null ? (oi5) fVar : null;
                if (oi5Var != null) {
                    ((t0) t0.f344539d).B(new i(this, oi5Var, this.f8291h));
                    this.f8290g.g(this);
                } else {
                    m2.s("MicroMsg.AiScanImageRetrievalTask", "AiScanImage onSceneEnd success resp null", null);
                    a(this.f8291h, i17, str);
                }
            }
        }
    }
}
