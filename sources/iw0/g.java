package iw0;

import com.tencent.mm.pluginsdk.ui.SpeechInputLayout;
import gw0.v;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f273148d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f273149e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, Continuation continuation) {
        super(2, continuation);
        this.f273149e = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f273149e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f273148d;
        if (i16 != 0 && i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        do {
            i iVar = this.f273149e;
            v vVar = iVar.f273166m;
            int maxAmplitudeRate = vVar != null ? vVar.getMaxAmplitudeRate() : 0;
            SpeechInputLayout speechInputLayout = iVar.f273156c;
            if (speechInputLayout != null) {
                speechInputLayout.c(maxAmplitudeRate);
            }
            this.f273148d = 1;
        } while (j1.b(50L, this) != aVar);
        return aVar;
    }
}
