package hp0;

import com.tencent.maas.base.MJID;
import cp0.i1;
import java.util.ArrayList;
import java.util.Iterator;
import oh5.f0;
import pq0.a0;
import pq0.r;
import rq0.y8;

/* loaded from: classes6.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f263836d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f263837e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(a0 a0Var, i1 i1Var) {
        super(1);
        this.f263836d = a0Var;
        this.f263837e = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object next;
        MJID segmentID = (MJID) obj;
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        Iterator it = ((ArrayList) this.f263836d.f329777g.f329857e).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((r) next).f329848b, segmentID)) {
                break;
            }
        }
        r rVar = (r) next;
        if (rVar != null) {
            i1 i1Var = this.f263837e;
            y8 y8VarG3 = i1Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            y8VarG3.h4(rVar.h(), true, 0L);
            i1Var.n4(rVar.h());
        }
        return f0.f319900a;
    }
}
