package hx1;

import com.tencent.mm.plugin.report.service.g0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y3;
import oh5.f0;

/* loaded from: classes13.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f265572d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f265573e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f265574f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(b bVar, r rVar, Continuation continuation) {
        super(2, continuation);
        this.f265573e = bVar;
        this.f265574f = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f265573e, this.f265574f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f265572d;
        r rVar = this.f265574f;
        b bVar = this.f265573e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m mVar = new m(bVar, rVar, null);
            this.f265572d = 1;
            obj = y3.c(10000L, mVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((f0) obj) == null) {
            g0.INSTANCE.idkeyStat(932L, 114L, 1L, false);
            int i17 = bVar.f265554a;
        } else {
            kotlinx.coroutines.l.d(rVar.f265580b, null, null, new l(rVar, null), 3, null);
        }
        return f0.f319900a;
    }
}
