package n62;

import com.tencent.mm.plugin.finder.live.cheer.CheerCountDownView;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes3.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public float f309141d;

    /* renamed from: e, reason: collision with root package name */
    public int f309142e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f309143f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CheerCountDownView f309144g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f309145h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(long j16, CheerCountDownView cheerCountDownView, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f309143f = j16;
        this.f309144g = cheerCountDownView;
        this.f309145h = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f309143f, this.f309144g, this.f309145h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        float f16;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f309142e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f16 = 360.0f / (this.f309143f / 60.0f);
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f16 = this.f309141d;
            ResultKt.throwOnFailure(obj);
        }
        while (true) {
            CheerCountDownView cheerCountDownView = this.f309144g;
            float f17 = cheerCountDownView.f105686m;
            if (f17 <= 0.0f) {
                m2.e("CheerCountDownView", "endCountDown", null);
                this.f309145h.invoke();
                return f0.f319900a;
            }
            float f18 = f17 - f16;
            cheerCountDownView.f105686m = f18;
            if (f18 < 0.0f) {
                cheerCountDownView.f105686m = 0.0f;
            }
            cheerCountDownView.invalidate();
            if (cheerCountDownView.f105686m > 0.0f) {
                this.f309141d = f16;
                this.f309142e = 1;
                if (j1.b(60L, this) == aVar) {
                    return aVar;
                }
            }
        }
    }
}
