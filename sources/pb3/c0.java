package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326405d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f326406e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(MvvmList mvvmList, n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f326405d = mvvmList;
        this.f326406e = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f326405d, this.f326406e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MvvmList mvvmList = this.f326405d;
        if (!mvvmList.f143237m) {
            mvvmList.a(k.f326436h, this.f326406e);
        }
        return oh5.f0.f319900a;
    }
}
