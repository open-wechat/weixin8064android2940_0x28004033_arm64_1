package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f326426d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326427e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f326428f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(di5.l lVar, MvvmList mvvmList, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f326426d = lVar;
        this.f326427e = mvvmList;
        this.f326428f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f326426d, this.f326427e, this.f326428f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i0 i0Var = (i0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MvvmList mvvmList = this.f326427e;
        this.f326426d.invoke(mvvmList.f143240p);
        mvvmList.k(k.f326433e, this.f326428f);
        return oh5.f0.f319900a;
    }
}
