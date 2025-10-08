package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326419d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f326420e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(MvvmList mvvmList, List list, Continuation continuation) {
        super(2, continuation);
        this.f326419d = mvvmList;
        this.f326420e = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f326419d, this.f326420e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g0 g0Var = (g0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MvvmList mvvmList = this.f326419d;
        ArrayList arrayList = mvvmList.f143240p;
        arrayList.clear();
        arrayList.addAll(this.f326420e);
        mvvmList.k(k.f326435g, false);
        return oh5.f0.f319900a;
    }
}
