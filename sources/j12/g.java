package j12;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import rd5.t0;
import wq4.o61;

/* loaded from: classes9.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f275997d;

    /* renamed from: e */
    public /* synthetic */ Object f275998e;

    /* renamed from: f */
    public final /* synthetic */ String f275999f;

    /* renamed from: g */
    public final /* synthetic */ i f276000g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str, i iVar, Continuation continuation) {
        super(2, continuation);
        this.f275999f = str;
        this.f276000g = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g gVar = new g(this.f275999f, this.f276000g, continuation);
        gVar.f275998e = obj;
        return gVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objR2;
        de5.c cVarT;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f275997d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f275998e;
            k12.b bVar = k12.b.f285577e;
            String str = this.f275999f;
            this.f275998e = x0Var;
            this.f275997d = 1;
            objR2 = bVar.r2(str, this);
            if (objR2 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objR2 = ((Result) obj).getValue();
        }
        String str2 = this.f275999f;
        i iVar = this.f276000g;
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objR2);
        if (thM314exceptionOrNullimpl != null) {
            m2.e("Finder.AccountLogicHandler", "[doFinderInit.onFailure] " + thM314exceptionOrNullimpl.getMessage() + " source=" + str2, null);
            if (thM314exceptionOrNullimpl instanceof ch0.j) {
                com.tencent.mm.protobuf.f fVar = ((ch0.j) thM314exceptionOrNullimpl).f23800h;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderInitResponse");
                Integer num = new Integer(((o61) fVar).getInteger(16));
                if (!(num.intValue() > 0)) {
                    num = null;
                }
                if (num != null) {
                    int iIntValue = num.intValue();
                    t0 t0Var = (t0) t0.f344539d;
                    t0Var.getClass();
                    cVarT = t0Var.t(new f(iVar, iIntValue), iIntValue * 1000, null);
                } else {
                    cVarT = null;
                }
                if (cVarT == null) {
                    m2.j("Finder.AccountLogicHandler", "delay to next app foreground. ", null);
                    iVar.f276003d = 0L;
                }
            }
        }
        return f0.f319900a;
    }
}
