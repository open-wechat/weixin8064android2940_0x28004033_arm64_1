package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f326397d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326398e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f326399f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(List list, MvvmList mvvmList, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f326397d = list;
        this.f326398e = mvvmList;
        this.f326399f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f326397d, this.f326398e, this.f326399f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b0 b0Var = (b0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Iterator it = this.f326397d.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            MvvmList mvvmList = this.f326398e;
            if (!zHasNext) {
                MvvmList.l(mvvmList, k.f326432d, false, 2, null);
                return oh5.f0.f319900a;
            }
            d dVar = (d) it.next();
            if (this.f326399f) {
                mvvmList.f143240p.add(dVar);
            } else if (!mvvmList.f143240p.contains(dVar)) {
                mvvmList.f143240p.add(dVar);
            }
        }
    }
}
