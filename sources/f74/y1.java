package f74;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.ting.TingFlutterActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.m9;

/* loaded from: classes7.dex */
public final class y1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f227106d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f227107e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f227108f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f227109g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f227110h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f227111i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f227112m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(Context context, String str, String str2, boolean z16, String str3, long j16, Continuation continuation) {
        super(2, continuation);
        this.f227107e = context;
        this.f227108f = str;
        this.f227109g = str2;
        this.f227110h = z16;
        this.f227111i = str3;
        this.f227112m = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y1(this.f227107e, this.f227108f, this.f227109g, this.f227110h, this.f227111i, this.f227112m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f227106d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f6 f6Var = u7.f227023s;
            p74.a aVar2 = u7.f227025u;
            if (aVar2 != null) {
                this.f227106d = 1;
                ((TingFlutterActivity) aVar2).S6(this);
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
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.a1 a1Var = b32.a1.f11528a;
        Context context = this.f227107e;
        Intent intent = new Intent();
        intent.putExtra("feed_object_id", ah0.v.Y(this.f227108f));
        intent.putExtra("feed_object_nonceId", ah0.v.Y(this.f227109g));
        boolean z16 = this.f227110h;
        intent.putExtra("key_need_related_list", z16);
        if (z16) {
            intent.putExtra("key_reuqest_scene", 35);
        }
        String str = this.f227111i;
        intent.putExtra("key_session_id", str);
        if (str.length() > 0) {
            intent.putExtra("allow_pull_top", true);
        }
        m9.c(a1Var, context, intent.putExtra("KEY_VIDEO_START_PLAY_TIME_MS", this.f227112m), false, 4, null);
        return f0Var;
    }
}
