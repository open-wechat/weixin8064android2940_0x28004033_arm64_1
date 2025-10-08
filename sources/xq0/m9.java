package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426554d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426555e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f426556f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m9(ShootComposingPluginLayout shootComposingPluginLayout, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f426555e = shootComposingPluginLayout;
        this.f426556f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m9(this.f426555e, this.f426556f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426554d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            em0.j jVar = this.f426555e.f65462q;
            if (jVar != null) {
                boolean z16 = !this.f426556f;
                this.f426554d = 1;
                if (jVar.a0(z16, this) == aVar) {
                    return aVar;
                }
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
