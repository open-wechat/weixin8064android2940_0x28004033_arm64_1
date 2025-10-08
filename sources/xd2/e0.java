package xd2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import ph5.n0;
import wq4.cl1;

/* loaded from: classes3.dex */
public final class e0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f422653a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.i f422654b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Continuation f422655c;

    public e0(f0 f0Var, com.tencent.mm.modelbase.i iVar, Continuation continuation) {
        this.f422653a = f0Var;
        this.f422654b = iVar;
        this.f422655c = continuation;
    }

    @Override // a65.a
    public Object call(Object obj) {
        long j16;
        cl1 cl1Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.d(fVar);
        yd2.x xVar = (yd2.x) this.f422653a;
        xVar.getClass();
        com.tencent.mm.modelbase.i cgi = this.f422654b;
        kotlin.jvm.internal.o.g(cgi, "cgi");
        if (fVar.f66520a == 0 && fVar.f66521b == 0 && (cl1Var = (cl1) fVar.f66523d) != null) {
            j16 = cl1Var.f396539d;
            yd2.p pVar = yd2.h0.f434904i;
            LinkedList box_readdot_list = cl1Var.f396540e;
            kotlin.jvm.internal.o.f(box_readdot_list, "box_readdot_list");
            String str = "polling reddot resp, ".concat(n0.e0(box_readdot_list, null, null, null, 0, null, yd2.u.f434964d, 31, null));
            kotlin.jvm.internal.o.g(str, "str");
            m2.j("Finder.BoxDataStore", "redDotFlowLog ".concat(str), null);
            if (box_readdot_list.size() > 0) {
                kotlinx.coroutines.l.f(null, new yd2.w(cl1Var, xVar.f434974c, cgi, null), 1, null);
            }
        } else {
            j16 = 1000;
        }
        this.f422655c.resumeWith(Result.m311constructorimpl(new i0(true, j16)));
        return oh5.f0.f319900a;
    }
}
