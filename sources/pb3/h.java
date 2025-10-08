package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326421d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(MvvmList mvvmList, Continuation continuation) {
        super(2, continuation);
        this.f326421d = mvvmList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f326421d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h hVar = (h) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MvvmList mvvmList = this.f326421d;
        Iterator it = mvvmList.f143235h.iterator();
        while (it.hasNext()) {
            mvvmList.f143240p.add(((d) it.next()).F0());
        }
        return oh5.f0.f319900a;
    }
}
