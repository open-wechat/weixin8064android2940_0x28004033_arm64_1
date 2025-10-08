package ob4;

import android.graphics.Bitmap;
import android.view.Surface;
import com.tencent.mm.plugin.vlog.model.l1;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes13.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f317734d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(y yVar) {
        super(0);
        this.f317734d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        y yVar = this.f317734d;
        hm0.d dVar = yVar.f317741f;
        v vVar = new v(yVar);
        try {
            yVar.f317739d = eo.h.c(23) ? new jm0.p(dVar, vVar) : new jm0.l(dVar, vVar);
        } catch (Exception e16) {
            m2.n("MicroMsg.VLogRemuxer", e16, "remux error", new Object[0]);
            yVar.b();
            di5.r rVar = yVar.f317754s;
            if (rVar != null) {
                rVar.E("", "", Boolean.FALSE, 3);
            }
        }
        jm0.b bVar = yVar.f317739d;
        if (bVar != null) {
            Surface surfaceC = bVar.c();
            l1 l1Var = yVar.f317737b;
            int i16 = l1Var.f165588d;
            int i17 = l1Var.f165589e;
            l lVar = new l(surfaceC, i16, i17, i16, i17, l1Var.f165585a, dVar.f263312e, yVar.f317748m, yVar.f317749n, yVar.f317736a, new p(yVar, bVar), new q(bVar));
            yVar.f317740e = lVar;
            boolean z16 = yVar.f317755t;
            nb4.i iVar = lVar.f317717d;
            if (z16) {
                iVar.f309685j = new k(lVar, new s(yVar));
            }
            iVar.b(null);
            l lVar2 = yVar.f317740e;
            if (lVar2 != null) {
                boolean z17 = yVar.f317755t;
                m2.j("MicroMsg.VLogDecoder", "startDecode, withSnapshot:" + z17, null);
                lVar2.f317722i = z17;
                nb4.i.a(lVar2.f317717d, (Bitmap) ((j) lVar2.f317723j).invoke(0L), z17, null, 4, null);
            }
        }
        return f0.f319900a;
    }
}
