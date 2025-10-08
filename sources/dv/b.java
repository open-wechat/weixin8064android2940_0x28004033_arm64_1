package dv;

import com.tencent.pigeon.biz.BizImageSelectInfo;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.p0;

/* loaded from: classes4.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f216182d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f216182d = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f216182d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b bVar = (b) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        bVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f216182d.invoke(new BizImageSelectInfo(p0.f327427d, null, null, null, 14, null));
        return f0.f319900a;
    }
}
