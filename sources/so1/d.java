package so1;

import android.util.Size;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.y2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f357681d;

    /* renamed from: e */
    public /* synthetic */ Object f357682e;

    /* renamed from: f */
    public final /* synthetic */ k f357683f;

    /* renamed from: g */
    public final /* synthetic */ o f357684g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k kVar, o oVar, Continuation continuation) {
        super(2, continuation);
        this.f357683f = kVar;
        this.f357684g = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        d dVar = new d(this.f357683f, this.f357684g, continuation);
        dVar.f357682e = obj;
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((uo1.b) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357681d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            uo1.c cVarA = ((uo1.b) this.f357682e).a();
            if (cVarA == null) {
                return null;
            }
            vo1.d dVar = this.f357683f.f357716g;
            m mVar = (m) this.f357684g;
            y2 y2Var = (y2) cVarA;
            Size drawSize = y2Var.getRenderSize();
            xo1.g gVarA = xo1.g.a(mVar.f357718b, 0, 0, 0, false, y2Var.getScaleType(), 15, null);
            kotlin.jvm.internal.o.g(mVar, "<this>");
            kotlin.jvm.internal.o.g(drawSize, "drawSize");
            vo1.e eVar = new vo1.e(gVarA, drawSize, mVar.f357719c.f298746e, true);
            this.f357681d = 1;
            obj = dVar.c(eVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (vo1.f) obj;
    }
}
