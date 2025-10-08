package ao3;

import android.graphics.Point;
import android.graphics.RectF;
import com.tencent.mm.plugin.scanner.model.h1;
import com.tencent.mm.sdk.platformtools.m2;
import ph5.n0;
import xn3.a0;
import xn3.z;

/* loaded from: classes13.dex */
public final class e implements m {

    /* renamed from: a */
    public final /* synthetic */ f f8274a;

    public e(f fVar) {
        this.f8274a = fVar;
    }

    @Override // ao3.m
    public void a(a0 result) {
        kotlin.jvm.internal.o.g(result, "result");
        m2.j("MicroMsg.AiScanImageGetProductTask", "getProductTask onUploadSuccess and run imageRetrievalTask", null);
        f fVar = this.f8274a;
        fVar.f8276e.a(result);
        if (!fVar.f8275d.f425577l) {
            fVar.f8276e.g(fVar);
            return;
        }
        if (result.f425490c == 1) {
            f.a(fVar, result);
            return;
        }
        z zVar = (z) n0.X(result.f425491d);
        RectF rectF = zVar != null ? zVar.f425608j : null;
        if (rectF == null) {
            m2.e("MicroMsg.AiScanImageGetProductTask", "getProductTask uploadFullImage success but no goodsObject", null);
            h1.f149564f = false;
            fVar.f8276e.b(result, result.f425488a, result.f425489b, 4, -1, "upload full image no goodsObject");
            fVar.f8276e.g(fVar);
            return;
        }
        jn3.q qVar = jn3.q.f281506u;
        xn3.p pVar = fVar.f8275d;
        int i16 = pVar.f425578m;
        byte[] bArr = pVar.f425579n;
        Point point = pVar.f425580o;
        int i17 = point.x;
        int i18 = point.y;
        d dVar = new d(result, fVar);
        if (qVar.f281513e) {
            jn3.q.e(new jn3.h(qVar, i16, rectF, bArr, i17, i18, dVar));
        } else {
            m2.e("MicroMsg.ReIdAiScanImageDecodeQueue", "decodeFullImage is not working", null);
        }
    }

    @Override // ao3.m
    public void b(a0 result, int i16, long j16, int i17, int i18, String str) {
        kotlin.jvm.internal.o.g(result, "result");
        f fVar = this.f8274a;
        fVar.f8276e.b(result, i16, j16, i17, i18, str);
        fVar.f8276e.g(fVar);
        if (result.f425490c != 1) {
            h1.f149564f = false;
        }
    }

    @Override // ao3.m
    public void f(xn3.p request) {
        kotlin.jvm.internal.o.g(request, "request");
        this.f8274a.f8276e.f(request);
    }

    @Override // ao3.k
    public void g(l task) {
        kotlin.jvm.internal.o.g(task, "task");
    }

    @Override // ao3.k
    public void h(l task) {
        kotlin.jvm.internal.o.g(task, "task");
        f fVar = this.f8274a;
        fVar.f8276e.h(fVar);
    }

    @Override // ao3.k
    public void j(l task) {
        kotlin.jvm.internal.o.g(task, "task");
        f fVar = this.f8274a;
        fVar.f8276e.j(fVar);
    }
}
