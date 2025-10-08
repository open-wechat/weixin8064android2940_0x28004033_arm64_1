package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.AspectRatio;
import com.tencent.maas.moviecomposing.ComposingFactory;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class ib extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f348041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.moviecomposing.c f348042e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib(List list, com.tencent.maas.moviecomposing.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f348041d = list;
        this.f348042e = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ib(this.f348041d, this.f348042e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ib) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return ComposingFactory.a(this.f348041d, AspectRatio.a(this.f348042e), MJTime.fromSeconds(3.0d), MJTime.fromSeconds(0.1d), false, null);
    }
}
