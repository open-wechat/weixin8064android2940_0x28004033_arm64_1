package h32;

import g32.k3;
import g32.l3;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;

/* loaded from: classes2.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f258768d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f258769e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j0 f258770f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f258771g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f258772h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f258773i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f258774m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ l75.a f258775n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f258776o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ l3 f258777p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.f f258778q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f258779r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ k3 f258780s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(j0 j0Var, int i16, com.tencent.mm.protobuf.g gVar, List list, boolean z16, l75.a aVar, com.tencent.mm.protobuf.g gVar2, l3 l3Var, com.tencent.mm.plugin.finder.feed.model.f fVar, boolean z17, k3 k3Var, Continuation continuation) {
        super(2, continuation);
        this.f258770f = j0Var;
        this.f258771g = i16;
        this.f258772h = gVar;
        this.f258773i = list;
        this.f258774m = z16;
        this.f258775n = aVar;
        this.f258776o = gVar2;
        this.f258777p = l3Var;
        this.f258778q = fVar;
        this.f258779r = z17;
        this.f258780s = k3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        i0 i0Var = new i0(this.f258770f, this.f258771g, this.f258772h, this.f258773i, this.f258774m, this.f258775n, this.f258776o, this.f258777p, this.f258778q, this.f258779r, this.f258780s, continuation);
        i0Var.f258769e = obj;
        return i0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        boolean z16;
        Object objJ;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f258768d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f258769e;
            j0 j0Var = this.f258770f;
            int i17 = this.f258771g;
            h0 h0Var = new h0(j0Var, i17, this.f258772h, this.f258773i, this.f258774m, this.f258775n, this.f258776o, this.f258777p, this.f258778q, this.f258779r, this.f258780s);
            j0Var.f258795t = i17;
            this.f258770f.f258794s = true;
            th5.l f7257e = x0Var.getF7257e();
            int i18 = q2.K0;
            j32.d dVar = new j32.d(h0Var, (q2) f7257e.get(p2.f293217d), null, 4, null);
            this.f258768d = 1;
            z16 = false;
            objJ = iq1.l.j(dVar, false, this, 1, null);
            if (objJ == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objJ = obj;
            z16 = false;
        }
        this.f258770f.f258794s = z16;
        return oh5.f0.f319900a;
    }
}
