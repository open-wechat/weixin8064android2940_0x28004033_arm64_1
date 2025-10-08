package ko0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f291768d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f291769e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f291770f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f291771g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, String str, e eVar, Continuation continuation) {
        super(2, continuation);
        this.f291769e = mVar;
        this.f291770f = str;
        this.f291771g = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f291769e, this.f291770f, this.f291771g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f291768d;
        String str = this.f291770f;
        m mVar = this.f291769e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m.c(mVar, "query groupID " + str + " start", false, 2, null);
            f fVar = mVar.f291786a;
            this.f291768d = 1;
            if (fVar.b(str, this.f291771g, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        m.c(mVar, "query groupID " + str + " end", false, 2, null);
        return f0.f319900a;
    }
}
