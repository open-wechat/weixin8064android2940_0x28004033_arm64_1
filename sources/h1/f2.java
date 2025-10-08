package h1;

import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class f2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f257427d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x2 f257428e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f257429f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i3.f f257430g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.p f257431h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f257432i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(x2 x2Var, Map map, o1 o1Var, i3.f fVar, di5.p pVar, float f16, Continuation continuation) {
        super(2, continuation);
        this.f257428e = x2Var;
        this.f257429f = map;
        this.f257430g = fVar;
        this.f257431h = pVar;
        this.f257432i = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f2(this.f257428e, this.f257429f, null, this.f257430g, this.f257431h, this.f257432i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f257427d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x2 x2Var = this.f257428e;
            Map map = (Map) ((j1.p4) x2Var.f257884i).getValue();
            Map map2 = this.f257429f;
            kotlin.jvm.internal.o.g(map2, "<set-?>");
            ((j1.p4) x2Var.f257884i).setValue(map2);
            ((j1.p4) x2Var.f257890o).setValue(null);
            di5.p pVar = this.f257431h;
            i3.f fVar = this.f257430g;
            ((j1.p4) x2Var.f257888m).setValue(new e2(map2, pVar, fVar));
            float fQ = fVar.Q(this.f257432i);
            ((j1.p4) x2Var.f257889n).setValue(Float.valueOf(fQ));
            this.f257427d = 1;
            if (x2Var.d(map, map2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
