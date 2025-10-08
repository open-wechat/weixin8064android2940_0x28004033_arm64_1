package r62;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import qb2.nc;
import wq4.g21;
import wq4.jp1;
import wq4.t02;
import zd2.v6;

/* loaded from: classes3.dex */
public final class w extends q {
    public w(tb2.e liveContext) {
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    @Override // r62.q
    public boolean b(b respWrapper) {
        t02 t02Var;
        kotlin.jvm.internal.o.g(respWrapper, "respWrapper");
        boolean z16 = false;
        g21 g21Var = respWrapper.f342815a;
        if (g21Var == null) {
            return false;
        }
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        f0 f0Var = null;
        if (eVar == null) {
            m2.s("WishBannerInterceptor", "checkLiveClose return by curLiveData == null", null);
        } else {
            jp1 jp1Var = (jp1) g21Var.getCustom(3);
            if (jp1Var != null && (t02Var = (t02) jp1Var.getCustom(48)) != null) {
                m2.j("WishBannerInterceptor", "checkWishBanner enable_flag: " + t02Var.getBoolean(0) + ", cur: " + t02Var.getLong(2) + " target: " + t02Var.getLong(1) + " size " + t02Var.getList(5).size() + "} wishId: " + t02Var.getString(6), null);
                ((v6) eVar.a(v6.class)).f444273f.postValue(t02Var);
                f0Var = f0.f319900a;
            }
            if (f0Var == null) {
                ((v6) eVar.a(v6.class)).f444273f.postValue(new t02());
            }
            z16 = true;
        }
        return !z16;
    }
}
