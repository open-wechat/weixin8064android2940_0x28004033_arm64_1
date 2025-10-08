package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326410d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f326411e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(MvvmList mvvmList, List list, Continuation continuation) {
        super(2, continuation);
        this.f326410d = mvvmList;
        this.f326411e = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f326410d, this.f326411e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e0 e0Var = (e0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MvvmList mvvmList = this.f326410d;
        Iterator it = mvvmList.f143240p.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            if (this.f326411e.contains(((d) next).v())) {
                it.remove();
            }
        }
        MvvmList.l(mvvmList, k.f326434f, false, 2, null);
        return oh5.f0.f319900a;
    }
}
