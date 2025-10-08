package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326478d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f326479e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(MvvmList mvvmList, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f326478d = mvvmList;
        this.f326479e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f326478d, this.f326479e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s sVar = (s) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        sVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MvvmList mvvmList = this.f326478d;
        ph5.g0.s(mvvmList.f143240p);
        this.f326479e.invoke(mvvmList.f143240p);
        return oh5.f0.f319900a;
    }
}
