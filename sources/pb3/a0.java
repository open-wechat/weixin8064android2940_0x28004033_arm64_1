package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f326388d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326389e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f326390f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(boolean z16, MvvmList mvvmList, d dVar, Continuation continuation) {
        super(2, continuation);
        this.f326388d = z16;
        this.f326389e = mvvmList;
        this.f326390f = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f326388d, this.f326389e, this.f326390f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a0 a0Var = (a0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f326388d;
        d dVar = this.f326390f;
        MvvmList mvvmList = this.f326389e;
        if (z16 || !mvvmList.f143240p.contains(dVar)) {
            mvvmList.f143240p.add(dVar);
            MvvmList.l(mvvmList, k.f326432d, false, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
