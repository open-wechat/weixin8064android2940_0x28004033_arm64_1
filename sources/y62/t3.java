package y62;

import com.tencent.mm.R;
import wq4.ng1;

/* loaded from: classes.dex */
public final class t3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u3 f431753d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f431754e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ng1 f431755f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f431756g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(u3 u3Var, kotlin.jvm.internal.c0 c0Var, ng1 ng1Var, String str) {
        super(0);
        this.f431753d = u3Var;
        this.f431754e = c0Var;
        this.f431755f = ng1Var;
        this.f431756g = str;
    }

    @Override // di5.a
    public Object invoke() {
        u3 u3Var = this.f431753d;
        kotlinx.coroutines.q2 q2Var = u3Var.f431879q;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        ng1 ng1Var = this.f431755f;
        String str = this.f431756g;
        kotlin.jvm.internal.c0 c0Var = this.f431754e;
        int i16 = c0Var.f292771d ? 2 : 1;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSubscribeNextLiveGuideController", "CgiFinderAudienceReserveLiveNotification do op=" + i16, null);
        i62.b bVar = new i62.b(((zd2.v0) u3Var.business(zd2.v0.class)).f444185n, 2, i16, null, 1, ((zd2.x0) u3Var.business(zd2.x0.class)).f444313m, Long.valueOf(((zd2.x0) u3Var.business(zd2.x0.class)).f444317q.getLong(0)));
        bVar.q(u3Var.B3(), u3Var.B3().getResources().getString(R.string.f9y), 500L);
        bVar.j().K(new s3(i16, c0Var, u3Var, ng1Var, str));
        return oh5.f0.f319900a;
    }
}
