package i74;

import android.content.Intent;
import com.tencent.mm.plugin.ting.audiopush.TingAudioPushConfigLogic;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.n0;

/* loaded from: classes9.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f268093d;

    /* renamed from: e, reason: collision with root package name */
    public Object f268094e;

    /* renamed from: f, reason: collision with root package name */
    public Object f268095f;

    /* renamed from: g, reason: collision with root package name */
    public int f268096g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TingAudioPushConfigLogic f268097h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Intent f268098i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(TingAudioPushConfigLogic tingAudioPushConfigLogic, Intent intent, Continuation continuation) {
        super(2, continuation);
        this.f268097h = tingAudioPushConfigLogic;
        this.f268098i = intent;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f268097h, this.f268098i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        TingAudioPushConfigLogic tingAudioPushConfigLogic;
        Intent intent;
        Object obj2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f268096g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            TingAudioPushConfigLogic tingAudioPushConfigLogic2 = this.f268097h;
            kotlinx.coroutines.sync.d dVar = tingAudioPushConfigLogic2.f164642J;
            this.f268093d = dVar;
            Intent intent2 = this.f268098i;
            this.f268094e = intent2;
            this.f268095f = tingAudioPushConfigLogic2;
            this.f268096g = 1;
            kotlinx.coroutines.sync.k kVar = (kotlinx.coroutines.sync.k) dVar;
            if (kVar.b(null, this) == aVar) {
                return aVar;
            }
            tingAudioPushConfigLogic = tingAudioPushConfigLogic2;
            intent = intent2;
            obj2 = kVar;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tingAudioPushConfigLogic = (TingAudioPushConfigLogic) this.f268095f;
            intent = (Intent) this.f268094e;
            Object obj3 = (kotlinx.coroutines.sync.d) this.f268093d;
            ResultKt.throwOnFailure(obj);
            obj2 = obj3;
        }
        try {
            String action = intent.getAction();
            if (n0.M(tingAudioPushConfigLogic.L, action)) {
                String strC = w4.c(a3.f181960a);
                m2.j(tingAudioPushConfigLogic.f164643a, "audioPushStatusChange on network changed: " + strC, null);
                String str = tingAudioPushConfigLogic.E;
                if (str != null && !kotlin.jvm.internal.o.b(strC, str) && !kotlin.jvm.internal.o.b(strC, "NON_NETWORK")) {
                    tingAudioPushConfigLogic.f(null);
                }
                tingAudioPushConfigLogic.E = strC;
            } else if (n0.M(tingAudioPushConfigLogic.M, action)) {
                tingAudioPushConfigLogic.e(null);
            }
            ((kotlinx.coroutines.sync.k) obj2).d(null);
            return f0.f319900a;
        } catch (Throwable th6) {
            ((kotlinx.coroutines.sync.k) obj2).d(null);
            throw th6;
        }
    }
}
