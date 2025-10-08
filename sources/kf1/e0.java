package kf1;

import android.content.Context;
import android.content.Intent;
import b32.a1;
import com.tencent.mm.plugin.audio.BizAudioFlutterActivity;
import com.tencent.pigeon.ting.TingFinderContactInfo;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import pp2.f5;

/* loaded from: classes7.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f289026d;

    /* renamed from: e */
    public final /* synthetic */ Context f289027e;

    /* renamed from: f */
    public final /* synthetic */ TingFinderContactInfo f289028f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(Context context, TingFinderContactInfo tingFinderContactInfo, Continuation continuation) {
        super(2, continuation);
        this.f289027e = context;
        this.f289028f = tingFinderContactInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f289027e, this.f289028f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f289026d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            jf1.a aVar2 = cf1.a0.f23297i;
            jf1.a aVar3 = cf1.a0.f23297i;
            if (aVar3 != null) {
                this.f289026d = 1;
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
        ((f5) bv4.n0.c(f5.class)).getClass();
        a1 a1Var = a1.f11528a;
        Intent intent = new Intent();
        intent.putExtra("key_enter_profile_tab", 8);
        intent.putExtra("finder_username", this.f289028f.getUsername());
        intent.putExtra("KEY_FINDER_SELF_FLAG", true);
        a1Var.t(this.f289027e, intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true));
        return f0Var;
    }
}
