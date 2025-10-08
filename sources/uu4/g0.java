package uu4;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.k56;

/* loaded from: classes.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f376126d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f376127e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f376127e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f376127e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        boolean z16 = this.f376127e;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f376126d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                m2.j("MicroMsg.SwitchLocalEmojiRecommendCgi", "sending request: enabled=" + z16, null);
                h0 h0Var = new h0(z16);
                this.f376126d = 1;
                objA = ch0.h.a(h0Var, 0L, null, this, 3, null);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objA = obj;
            }
            m2.j("MicroMsg.SwitchLocalEmojiRecommendCgi", "received response: " + ((k56) objA), null);
        } catch (ch0.j e16) {
            m2.e("MicroMsg.SwitchLocalEmojiRecommendCgi", "SwitchLocalEmojiRecommendRequest: " + e16.getLocalizedMessage(), null);
        }
        return oh5.f0.f319900a;
    }
}
