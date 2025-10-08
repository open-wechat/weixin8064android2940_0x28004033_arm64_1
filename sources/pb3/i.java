package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326425d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(MvvmList mvvmList, Continuation continuation) {
        super(2, continuation);
        this.f326425d = mvvmList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f326425d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MvvmList mvvmList = this.f326425d;
        androidx.lifecycle.n nVar = mvvmList.b().f7280c;
        androidx.lifecycle.n nVar2 = androidx.lifecycle.n.CREATED;
        if (nVar.compareTo(nVar2) < 0) {
            mvvmList.b().i(nVar2);
        }
        return oh5.f0.f319900a;
    }
}
