package y62;

import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class qr extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f431570d;

    /* renamed from: e */
    public final /* synthetic */ MMActivity f431571e;

    /* renamed from: f */
    public final /* synthetic */ tb2.e f431572f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr(MMActivity mMActivity, tb2.e eVar, Continuation continuation) {
        super(2, continuation);
        this.f431571e = mMActivity;
        this.f431572f = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new qr(this.f431571e, this.f431572f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((qr) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431570d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m52.i iVar = m52.i.f302699a;
            this.f431570d = 1;
            if (iVar.a(this.f431571e, this.f431572f, false, this) == aVar) {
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
