package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f326430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326431e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(di5.l lVar, MvvmList mvvmList, Continuation continuation) {
        super(2, continuation);
        this.f326430d = lVar;
        this.f326431e = mvvmList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f326430d, this.f326431e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j0 j0Var = (j0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MvvmList mvvmList = this.f326431e;
        this.f326430d.invoke(mvvmList.f143240p);
        MvvmList.l(mvvmList, k.f326433e, false, 2, null);
        return oh5.f0.f319900a;
    }
}
