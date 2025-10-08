package kf1;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.audio.BizAudioFlutterActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f289075d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f289076e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f289077f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f289078g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Intent f289079h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(Context context, String str, String str2, Intent intent, Continuation continuation) {
        super(2, continuation);
        this.f289076e = context;
        this.f289077f = str;
        this.f289078g = str2;
        this.f289079h = intent;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f289076e, this.f289077f, this.f289078g, this.f289079h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f289075d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            jf1.a aVar2 = cf1.a0.f23297i;
            jf1.a aVar3 = cf1.a0.f23297i;
            if (aVar3 != null) {
                this.f289075d = 1;
                ((BizAudioFlutterActivity) aVar3).Q6(this);
                if (f0Var == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        oq4.l.j(this.f289076e, this.f289077f, this.f289078g, this.f289079h, null);
        return f0Var;
    }
}
