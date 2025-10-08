package te2;

import android.content.Context;
import wq4.du0;
import wq4.oy3;

/* loaded from: classes3.dex */
public final class d implements i62.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ oy3 f363889a;

    public d(oy3 oy3Var) {
        this.f363889a = oy3Var;
    }

    @Override // i62.f
    public void b(int i16, long j16) {
        k12.b bVar = k12.b.f285577e;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        q12.c cVar = new q12.c(np2.c.e(context));
        du0 du0Var = cVar.field_liveInfo;
        oy3 oy3Var = this.f363889a;
        if (du0Var != null) {
            du0Var.set(4, oy3Var);
        }
        bVar.P2(cVar, q12.j.f332238t);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryCreateConfig", "setLiveLotterySetting success:" + oy3Var.f406885d + ", " + oy3Var.f406886e + '!', null);
    }

    @Override // i62.f
    public void d(int i16, int i17, String str, int i18) {
        com.tencent.mm.sdk.platformtools.m2.e("FinderLiveLotteryCreateConfig", "setLiveLotterySetting fail!", null);
    }
}
