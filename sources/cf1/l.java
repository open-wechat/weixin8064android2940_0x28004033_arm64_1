package cf1;

import com.tencent.mm.plugin.audio.BizAudioFlutterActivity;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f23336d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizAudioFlutterActivity f23337e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(BizAudioFlutterActivity bizAudioFlutterActivity, Continuation continuation) {
        super(2, continuation);
        this.f23337e = bizAudioFlutterActivity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f23337e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f23336d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            BizAudioFlutterActivity activity = this.f23337e;
            m2.j(activity.f86948v, "exitWithAnimation from pop", null);
            kotlin.jvm.internal.o.g(activity, "activity");
            of1.o oVar = (of1.o) d05.z.f207384a.a(activity).a(of1.o.class);
            this.f23336d = 1;
            if (oVar.d(true, true, this) == aVar) {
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
