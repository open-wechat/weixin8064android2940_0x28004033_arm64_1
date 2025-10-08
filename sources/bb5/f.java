package bb5;

import di5.l;
import eb5.a1;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.flow.g3;
import oh5.f0;

/* loaded from: classes14.dex */
public final class f extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f14105d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(1);
        this.f14105d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a1 it = (a1) obj;
        o.g(it, "it");
        g gVar = this.f14105d;
        ((g3) gVar.f14129w).i(it.f220169s);
        ((g3) gVar.f14130x).i(it.f220170t);
        ((g3) gVar.f14128v).i(it.f220171u);
        ((g3) gVar.f14131y).i(Float.valueOf(it.f220172v));
        ((g3) gVar.f14132z).i(Float.valueOf(it.f220173w));
        ((g3) gVar.A).i(Float.valueOf(it.f220174x));
        ((g3) gVar.B).i(it.f220175y);
        ((g3) gVar.C).i(wa5.o.d(it.f220175y));
        ((g3) gVar.D).i(it.f220176z);
        ((g3) gVar.E).i(wa5.o.d(it.f220176z));
        ((g3) gVar.F).i(it.A);
        ((g3) gVar.G).i(wa5.o.d(it.A));
        ((g3) gVar.H).i(it.B);
        ((g3) gVar.I).i(wa5.o.d(it.B));
        ((g3) gVar.f14106J).i(new wa5.q(it.C));
        ((g3) gVar.K).i(it.D);
        ((g3) gVar.L).i(wa5.o.d(it.D));
        ((g3) gVar.M).i(it.F);
        ((g3) gVar.N).i(wa5.o.d(it.F));
        ((g3) gVar.O).i(it.E);
        ((g3) gVar.P).i(Integer.valueOf(it.G));
        return f0.f319900a;
    }
}
