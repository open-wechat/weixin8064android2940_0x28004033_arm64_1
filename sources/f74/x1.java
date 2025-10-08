package f74;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.ting.TingFlutterActivity;
import com.tencent.pigeon.ting.FinderProfileTabType;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class x1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f227082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f227083e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f227084f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f227085g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f227086h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f227087i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f227088m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f227089n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(Context context, long j16, long j17, String str, String str2, boolean z16, long j18, Continuation continuation) {
        super(2, continuation);
        this.f227083e = context;
        this.f227084f = j16;
        this.f227085g = j17;
        this.f227086h = str;
        this.f227087i = str2;
        this.f227088m = z16;
        this.f227089n = j18;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x1(this.f227083e, this.f227084f, this.f227085g, this.f227086h, this.f227087i, this.f227088m, this.f227089n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String strSa;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f227082d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f6 f6Var = u7.f227023s;
            p74.a aVar2 = u7.f227025u;
            if (aVar2 != null) {
                this.f227082d = 1;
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
        Intent intent = new Intent();
        long jOrdinal = FinderProfileTabType.TYPE_CATEGORY.ordinal();
        long j16 = this.f227084f;
        if (j16 == jOrdinal) {
            intent.putExtra("key_enter_profile_tab", 7);
        } else if (j16 == FinderProfileTabType.TYPE_MUSIC.ordinal()) {
            intent.putExtra("key_enter_profile_tab", 6);
        } else if (j16 == FinderProfileTabType.TYPE_AUDIO.ordinal()) {
            intent.putExtra("key_enter_profile_tab", 8);
        }
        pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
        int i17 = (int) this.f227085g;
        ((dz0.w6) f5Var).Rb(37, 42, i17, intent);
        String str = this.f227086h;
        intent.putExtra("finder_username", str);
        intent.putExtra("key_enter_profile_type", 42);
        intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true);
        String str2 = this.f227087i;
        if (!(str2 == null || wk5.n0.K(str2))) {
            intent.putExtra("key_extra_info", str2);
        }
        boolean z16 = this.f227088m;
        if (z16) {
            intent.putExtra("key_half_screen_source", z16);
        }
        intent.putExtra("key_from_comment_scene", i17);
        intent.putExtra("key_from_follow_scene", x74.c.a(this.f227089n));
        l00.e eVar = (l00.e) bv4.n0.c(l00.e.class);
        Context context = this.f227083e;
        if (eVar == null || (strSa = ((k00.f) eVar).sa(context)) == null) {
            strSa = "";
        }
        a1Var.t(context, intent.putExtra("KEY_FINDER_SELF_FLAG", i17 == 338 && kotlin.jvm.internal.o.b(str, strSa)));
        return f0Var;
    }
}
