package cc2;

import android.content.res.Resources;
import android.os.Bundle;
import com.tencent.mm.R;
import pp2.qa;

/* loaded from: classes.dex */
public final class i5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22316d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p8 f22317e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ us4.n f22318f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(boolean z16, p8 p8Var, us4.n nVar) {
        super(2);
        this.f22316d = z16;
        this.f22317e = p8Var;
        this.f22318f = nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        Resources resources;
        int i16;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean z16 = this.f22316d;
        p8 p8Var = this.f22317e;
        if (zBooleanValue) {
            String string = z16 ? p8Var.f22521d.getResources().getString(R.string.dwn) : p8Var.f22521d.getResources().getString(R.string.dww);
            kotlin.jvm.internal.o.d(string);
            if (!z16) {
                tw4.u7.h(p8Var.f22521d, string);
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_LIKE_ENABLE", z16);
            p8Var.j(aj0.b.f3769i4, bundle);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.j5((qa) mVarC, z16 ? yc2.q1.f434273J : yc2.q1.K, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
            if (z16) {
                bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                yc2.p0.hb((yc2.p0) mVarC2, 10, null, 2, null);
            } else {
                bv4.m mVarC3 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                yc2.p0.hb((yc2.p0) mVarC3, 9, null, 2, null);
            }
        } else {
            if (z16) {
                resources = p8Var.f22521d.getResources();
                i16 = R.string.dwm;
            } else {
                resources = p8Var.f22521d.getResources();
                i16 = R.string.dwv;
            }
            String string2 = resources.getString(i16);
            kotlin.jvm.internal.o.d(string2);
            tw4.u7.b(p8Var.f22521d, string2 + com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.cud));
        }
        this.f22318f.a(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}
