package gw0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f256467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f256468e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f256469f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(y yVar, f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f256468e = yVar;
        this.f256469f = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f256468e, this.f256469f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f256467d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.VoiceInputController", "real doLastScene  voiceId:" + this.f256468e.f256601a + ", voiceFileMarkEnd:" + this.f256468e.f256604d, null);
            f0 f0Var = this.f256469f;
            this.f256467d = 1;
            if (f0Var.g(this) == aVar) {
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
