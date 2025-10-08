package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426805d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426806e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hi3.o f426807f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f426808g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f426809h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f426810i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(ShootComposingPluginLayout shootComposingPluginLayout, hi3.o oVar, int i16, long j16, List list, Continuation continuation) {
        super(2, continuation);
        this.f426806e = shootComposingPluginLayout;
        this.f426807f = oVar;
        this.f426808g = i16;
        this.f426809h = j16;
        this.f426810i = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w8(this.f426806e, this.f426807f, this.f426808g, this.f426809h, this.f426810i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426805d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ShootComposingPluginLayout shootComposingPluginLayout = this.f426806e;
            hi3.o oVar = this.f426807f;
            int i17 = this.f426808g;
            long j16 = this.f426809h;
            List list = this.f426810i;
            this.f426805d = 1;
            if (ShootComposingPluginLayout.C(shootComposingPluginLayout, oVar, i17, j16, list, this) == aVar) {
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
