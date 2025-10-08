package i85;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class e extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f268380d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f268381e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(boolean z16, h hVar, Continuation continuation) {
        super(2, continuation);
        this.f268380d = z16;
        this.f268381e = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f268380d, this.f268381e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        l85.f fVarE = l85.c.f296746a.e(this.f268380d);
        this.f268381e.f268399f.add(fVarE);
        return fVarE;
    }
}
