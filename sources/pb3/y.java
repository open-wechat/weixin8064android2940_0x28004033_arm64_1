package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.p2;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f326494d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326495e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qb3.o f326496f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(MvvmList mvvmList, qb3.o oVar, Continuation continuation) {
        super(2, continuation);
        this.f326495e = mvvmList;
        this.f326496f = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f326495e, this.f326496f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f326494d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h2 h2Var = this.f326495e.f143243s;
            this.f326494d = 1;
            if (((p2) h2Var).emit(this.f326496f, this) == aVar) {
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
