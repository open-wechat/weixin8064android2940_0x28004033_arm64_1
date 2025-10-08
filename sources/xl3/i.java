package xl3;

import kotlin.jvm.internal.q;
import kotlinx.coroutines.flow.g3;
import oh5.f0;

/* loaded from: classes9.dex */
public final class i extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ o f424721d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(o oVar) {
        super(1);
        this.f424721d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c7.a aVar;
        y64.b it = (y64.b) obj;
        kotlin.jvm.internal.o.g(it, "it");
        o oVar = this.f424721d;
        ((g3) oVar.f424732e).i(new e(oVar.f424736i, 3));
        ((g3) oVar.f424734g).i(new f(0L, null, 3));
        ua4.b bVar = oVar.f424738n;
        if (bVar != null && (aVar = bVar.f371687a) != null) {
            h7.f fVar = aVar.f19824b;
            if (fVar != null) {
                fVar.pause();
            }
            if (fVar != null) {
                fVar.b();
            }
            if (fVar != null) {
                fVar.release();
            }
        }
        return f0.f319900a;
    }
}
