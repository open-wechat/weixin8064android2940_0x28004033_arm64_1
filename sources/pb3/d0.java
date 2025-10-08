package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f326408e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(MvvmList mvvmList, String str, Continuation continuation) {
        super(2, continuation);
        this.f326407d = mvvmList;
        this.f326408e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f326407d, this.f326408e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d0 d0Var = (d0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MvvmList mvvmList = this.f326407d;
        Iterator it = mvvmList.f143240p.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            if (kotlin.jvm.internal.o.b(this.f326408e, ((d) next).v())) {
                it.remove();
            }
        }
        MvvmList.l(mvvmList, k.f326434f, false, 2, null);
        return oh5.f0.f319900a;
    }
}
