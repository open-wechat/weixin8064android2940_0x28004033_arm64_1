package kf1;

import android.content.Context;
import android.content.Intent;
import b32.a1;
import com.tencent.mm.plugin.audio.BizAudioFlutterActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import pp2.f5;

/* loaded from: classes7.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f289021d;

    /* renamed from: e */
    public final /* synthetic */ String f289022e;

    /* renamed from: f */
    public final /* synthetic */ String f289023f;

    /* renamed from: g */
    public final /* synthetic */ Context f289024g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(String str, String str2, Context context, Continuation continuation) {
        super(2, continuation);
        this.f289022e = str;
        this.f289023f = str2;
        this.f289024g = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f289022e, this.f289023f, this.f289024g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f289021d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            jf1.a aVar2 = cf1.a0.f23297i;
            jf1.a aVar3 = cf1.a0.f23297i;
            if (aVar3 != null) {
                this.f289021d = 1;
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
        Intent intent = new Intent();
        intent.putExtra("feed_object_id", ah0.v.Y(this.f289022e));
        intent.putExtra("feed_object_nonceId", ah0.v.Y(this.f289023f));
        intent.putExtra("key_reuqest_scene", 35);
        ((f5) bv4.n0.c(f5.class)).getClass();
        a1.f11528a.I(this.f289024g, intent, true);
        return f0Var;
    }
}
