package cc2;

import android.content.res.Resources;
import com.tencent.mm.R;
import pp2.qa;

/* loaded from: classes.dex */
public final class g implements i62.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p8 f22254a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ us4.n f22255b;

    public g(p8 p8Var, us4.n nVar) {
        this.f22254a = p8Var;
        this.f22255b = nVar;
    }

    @Override // i62.f
    public void b(int i16, long j16) throws Resources.NotFoundException {
        String string;
        p8 p8Var = this.f22254a;
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "switchVisitorAnonymous-callBack-onSuccess anchorStatus" + i16, null);
        if (ah0.v.y(i16, 8192)) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.j5((qa) mVarC, yc2.q1.f434307p0, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
            string = p8Var.f22521d.getResources().getString(R.string.dws);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa.j5((qa) mVarC2, yc2.q1.f434332x0, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
            string = p8Var.f22521d.getResources().getString(R.string.dwk);
        }
        kotlin.jvm.internal.o.d(string);
        this.f22255b.a(Boolean.TRUE);
    }

    @Override // i62.f
    public void d(int i16, int i17, String str, int i18) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f22254a.f22515a, "switchVisitorAnonymous-callBack-onFail anchorStatus" + i18 + ", errType=" + i16 + " errCode=" + i17 + " errMsg=" + str, null);
        this.f22255b.a(Boolean.FALSE);
    }
}
