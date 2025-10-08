package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426801d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426802e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f426803f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6(ShootComposingPluginLayout shootComposingPluginLayout, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f426802e = shootComposingPluginLayout;
        this.f426803f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w6(this.f426802e, this.f426803f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426801d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r1 micMutePlugin = this.f426802e.getMicMutePlugin();
            this.f426801d = 1;
            micMutePlugin.getClass();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new q1(micMutePlugin, this.f426803f, null), this);
            if (objG != aVar) {
                objG = f0Var;
            }
            if (objG == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
