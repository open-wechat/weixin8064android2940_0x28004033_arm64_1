package er0;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f223244d;

    /* renamed from: e, reason: collision with root package name */
    public int f223245e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f223246f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f223247g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ double f223248h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ double f223249i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(k kVar, double d16, double d17, Continuation continuation) {
        super(2, continuation);
        this.f223247g = kVar;
        this.f223248h = d16;
        this.f223249i = d17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        b bVar = new b(this.f223247g, this.f223248h, this.f223249i, continuation);
        bVar.f223246f = obj;
        return bVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, kotlinx.coroutines.x0] */
    /* JADX WARN: Type inference failed for: r1v7, types: [kotlinx.coroutines.x0] */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        ?? r16;
        k kVar;
        Object value;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f223245e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                ?? r17 = (x0) this.f223246f;
                k kVar2 = this.f223247g;
                double d16 = this.f223248h;
                double d17 = this.f223249i;
                Result.Companion companion = Result.INSTANCE;
                this.f223246f = r17;
                this.f223244d = kVar2;
                this.f223245e = 1;
                Object objA = k.a(kVar2, d16, d17, this);
                if (objA == aVar) {
                    return aVar;
                }
                kVar = kVar2;
                value = objA;
                i16 = r17;
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kVar = (k) this.f223244d;
                ?? r18 = (x0) this.f223246f;
                ResultKt.throwOnFailure(obj);
                value = ((Result) obj).getValue();
                i16 = r18;
            }
            kVar.f223272d = Result.m310boximpl(value);
            objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
            r16 = i16;
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            r16 = i16;
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            k kVar3 = this.f223247g;
            m2.n("Finder.LocationHelper", thM314exceptionOrNullimpl, "", new Object[0]);
            kVar3.f223272d = Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(thM314exceptionOrNullimpl)));
        }
        k kVar4 = this.f223247g;
        synchronized (r16) {
            try {
                di5.l lVar = kVar4.f223273e;
                if (lVar != null) {
                    Result result = kVar4.f223272d;
                    lVar.invoke(Result.m310boximpl(result != null ? result.getValue() : Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException("No Location")))));
                }
                kVar4.f223273e = null;
            } catch (Throwable th7) {
                throw th7;
            }
        }
        return f0.f319900a;
    }
}
