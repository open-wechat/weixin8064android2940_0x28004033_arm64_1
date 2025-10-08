package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326415d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f326416e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(MvvmList mvvmList, d dVar, Continuation continuation) {
        super(2, continuation);
        this.f326415d = mvvmList;
        this.f326416e = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f326415d, this.f326416e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f0 f0Var = (f0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        f0Var.invokeSuspend(f0Var2);
        return f0Var2;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MvvmList mvvmList = this.f326415d;
        Iterator it = mvvmList.f143240p.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            if (kotlin.jvm.internal.o.b(this.f326416e.v(), ((d) next).v())) {
                it.remove();
            }
        }
        MvvmList.l(mvvmList, k.f326434f, false, 2, null);
        return oh5.f0.f319900a;
    }
}
