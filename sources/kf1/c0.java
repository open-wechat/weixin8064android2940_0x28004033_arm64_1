package kf1;

import android.content.Context;
import android.content.Intent;
import b32.a1;
import com.tencent.mm.plugin.audio.BizAudioFlutterActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import pp2.f5;
import pp2.m9;

/* loaded from: classes7.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f289013d;

    /* renamed from: e */
    public final /* synthetic */ Context f289014e;

    /* renamed from: f */
    public final /* synthetic */ String f289015f;

    /* renamed from: g */
    public final /* synthetic */ String f289016g;

    /* renamed from: h */
    public final /* synthetic */ boolean f289017h;

    /* renamed from: i */
    public final /* synthetic */ String f289018i;

    /* renamed from: m */
    public final /* synthetic */ long f289019m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(Context context, String str, String str2, boolean z16, String str3, long j16, Continuation continuation) {
        super(2, continuation);
        this.f289014e = context;
        this.f289015f = str;
        this.f289016g = str2;
        this.f289017h = z16;
        this.f289018i = str3;
        this.f289019m = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f289014e, this.f289015f, this.f289016g, this.f289017h, this.f289018i, this.f289019m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f289013d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            jf1.a aVar2 = cf1.a0.f23297i;
            jf1.a aVar3 = cf1.a0.f23297i;
            if (aVar3 != null) {
                this.f289013d = 1;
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
        Context context = this.f289014e;
        Intent intent = new Intent();
        intent.putExtra("feed_object_id", ah0.v.Y(this.f289015f));
        intent.putExtra("feed_object_nonceId", ah0.v.Y(this.f289016g));
        boolean z16 = this.f289017h;
        intent.putExtra("key_need_related_list", z16);
        if (z16) {
            intent.putExtra("key_reuqest_scene", 35);
        }
        String str = this.f289018i;
        intent.putExtra("key_session_id", str);
        if (str.length() > 0) {
            intent.putExtra("allow_pull_top", true);
        }
        m9.c(a1Var, context, intent.putExtra("KEY_VIDEO_START_PLAY_TIME_MS", this.f289019m), false, 4, null);
        return f0Var;
    }
}
