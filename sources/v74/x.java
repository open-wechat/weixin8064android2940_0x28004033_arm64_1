package v74;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.d00;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vj.a9;
import vj.fa;
import vj.ga;
import vj.ia;

/* loaded from: classes12.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f380080d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f380081e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ge4.e f380082f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f380083g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a9 f380084h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(ArrayList arrayList, ge4.e eVar, a aVar, a9 a9Var, Continuation continuation) {
        super(2, continuation);
        this.f380081e = arrayList;
        this.f380082f = eVar;
        this.f380083g = aVar;
        this.f380084h = a9Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f380081e, this.f380082f, this.f380083g, this.f380084h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f380080d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.TingMembershipHelper", "showWeCoinSubscribeView startSubscribeMemberLogic priceTierList: " + this.f380081e.size(), null);
            af4.f fVar = (af4.f) n0.c(af4.f.class);
            this.f380080d = 1;
            ((cf4.e) fVar).getClass();
            obj = new cf4.n0(this.f380082f).e(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        int iOrdinal = ((ge4.f) obj).f237828a.ordinal();
        ia iaVar = iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? ia.f383104d : ia.f383105e : ia.f383107g : ia.f383106f;
        StringBuilder sb6 = new StringBuilder("showWeCoinSubscribeView startSubscribeMemberLogic result status: ");
        sb6.append(iaVar);
        sb6.append(", selectedInfo: ");
        a aVar2 = this.f380083g;
        d00 d00Var = aVar2.f380033a;
        sb6.append(d00Var != null ? d00Var.f239147q[1] ? d00Var.f239137d : "" : null);
        sb6.append(", succHalfPanel != null: ");
        sb6.append(aVar2.f380034b != null);
        m2.j("MicroMsg.TingMembershipHelper", sb6.toString(), null);
        ga gaVar = new ga(iaVar, fa.f383056e);
        gaVar.f383075c = aVar2.f380034b;
        d00 d00Var2 = aVar2.f380033a;
        gaVar.f383076d = d00Var2;
        gaVar.f383077e = d00Var2 != null ? d00Var2.f239140g : false;
        a9 a9Var = this.f380084h;
        if (a9Var != null) {
            a9Var.a(gaVar);
        }
        return f0.f319900a;
    }
}
