package as0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f8860d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ os0.l f8861e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f8862f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f8863g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(os0.l lVar, boolean z16, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f8861e = lVar;
        this.f8862f = z16;
        this.f8863g = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f8861e, this.f8862f, this.f8863g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f8860d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f8860d = 1;
            if (((MaasSdkUIC) this.f8861e).g4(this.f8862f, this.f8863g, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
