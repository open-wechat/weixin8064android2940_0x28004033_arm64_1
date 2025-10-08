package pv;

import com.tencent.pigeon.biz.BizPOIInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f330903d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f330904e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f330905f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f330906g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(r0 r0Var, float f16, float f17, Continuation continuation) {
        super(2, continuation);
        this.f330904e = r0Var;
        this.f330905f = f16;
        this.f330906g = f17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k0 k0Var = new k0(this.f330904e, this.f330905f, this.f330906g, continuation);
        k0Var.f330903d = obj;
        return k0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k0 k0Var = (k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f330903d;
        r0 r0Var = this.f330904e;
        float f16 = this.f330905f;
        float f17 = this.f330906g;
        try {
            Result.Companion companion = Result.INSTANCE;
            r0Var.f330982b = Result.m310boximpl(Result.m311constructorimpl(new BizPOIInfo(new Double(f16), new Double(f17), "")));
            objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            r0 r0Var2 = this.f330904e;
            com.tencent.mm.sdk.platformtools.m2.n("FlutterBizGetPOIHelper", thM314exceptionOrNullimpl, "", new Object[0]);
            r0Var2.f330982b = Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(thM314exceptionOrNullimpl)));
        }
        r0 r0Var3 = this.f330904e;
        synchronized (x0Var) {
            if (kotlinx.coroutines.y0.h(x0Var)) {
                di5.l lVar = r0Var3.f330983c;
                if (lVar != null) {
                    Result result = r0Var3.f330982b;
                    lVar.invoke(Result.m310boximpl(result != null ? result.getValue() : Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException("No Location")))));
                }
                r0Var3.f330983c = null;
            }
        }
        return oh5.f0.f319900a;
    }
}
