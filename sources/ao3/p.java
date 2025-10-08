package ao3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.scanner.model.c0;
import com.tencent.mm.plugin.scanner.model.h1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import rd5.t0;
import rg0.j1;
import wq4.ri5;
import xn3.z;

/* loaded from: classes13.dex */
public final class p extends q implements u0 {

    /* renamed from: e */
    public final long f8305e;

    /* renamed from: f */
    public final xn3.p f8306f;

    /* renamed from: g */
    public final m f8307g;

    /* renamed from: h */
    public boolean f8308h;

    public p(long j16, xn3.p request, m callback) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f8305e = j16;
        this.f8306f = request;
        this.f8307g = callback;
    }

    public void a(xn3.p request, z productItem) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(productItem, "productItem");
        productItem.f425599a = request.f425485c;
        productItem.f425600b = request.f425484b;
        productItem.f425601c = request.a();
        productItem.f425602d = request.f425571f;
    }

    public final void b(int i16, int i17, int i18, String str, List list) {
        ((t0) t0.f344539d).B(new n(i16, this, list, i17, i18, str));
        this.f8307g.g(this);
        if (i18 == 10003) {
            h1 h1Var = h1.f149559a;
            m2.j("MicroMsg.ScanFastFocusEngineManager", "disableDetectingByServerAsNoModel", null);
            h1.f149565g = true;
            h1 h1Var2 = h1.f149559a;
            h1.f149566h = true;
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        ArrayList arrayList;
        Integer numValueOf = n1Var != null ? Integer.valueOf(n1Var.hashCode()) : null;
        n1 n1Var2 = this.f8306f.f425487e;
        if (kotlin.jvm.internal.o.b(numValueOf, n1Var2 != null ? Integer.valueOf(n1Var2.hashCode()) : null)) {
            StringBuilder sb6 = new StringBuilder("uploadImage onSceneEnd errType: ");
            sb6.append(i16);
            sb6.append(", errCode: ");
            sb6.append(i17);
            sb6.append(", errMsg: ");
            sb6.append(str);
            sb6.append(", type: ");
            sb6.append(n1Var != null ? Integer.valueOf(n1Var.getType()) : null);
            m2.j("MicroMsg.AiScanImageUploadTask", sb6.toString(), null);
            j1.d().s(5105, this);
            if (n1Var != null && n1Var.getType() == 5105) {
                this.f8309d = true;
                c0 c0Var = n1Var instanceof c0 ? (c0) n1Var : null;
                if (c0Var == null || (arrayList = c0Var.f149503f) == null) {
                    arrayList = new ArrayList();
                }
                ArrayList arrayList2 = arrayList;
                if (i16 != 0 || i17 != 0) {
                    b(this.f8306f.f425485c, i16, i17, str, arrayList2);
                    return;
                }
                kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.scanner.model.NetSceneAiScanImageV2");
                com.tencent.mm.protobuf.f fVar = ((c0) n1Var).f149502e.f66621b.f66604a;
                ri5 ri5Var = fVar != null ? (ri5) fVar : null;
                if (ri5Var != null) {
                    ((t0) t0.f344539d).B(new o(this.f8306f.f425485c, this, ri5Var, arrayList2, str));
                    this.f8307g.g(this);
                } else {
                    m2.s("MicroMsg.AiScanImageUploadTask", "AiScanImage onSceneEnd success resp null", null);
                    b(this.f8306f.f425485c, i16, i17, str, arrayList2);
                }
            }
        }
    }
}
