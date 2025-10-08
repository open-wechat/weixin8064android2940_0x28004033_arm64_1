package cc2;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import pp2.qa;

/* loaded from: classes.dex */
public final class n4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22455d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p8 f22456e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ us4.n f22457f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(boolean z16, p8 p8Var, us4.n nVar) {
        super(2);
        this.f22455d = z16;
        this.f22456e = p8Var;
        this.f22457f = nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            boolean z16 = this.f22455d;
            if (!z16) {
                MMActivity mMActivity = this.f22456e.f22521d;
                tw4.u7.h(mMActivity, mMActivity.getResources().getString(R.string.dwt));
            }
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.j5((qa) mVarC, z16 ? yc2.q1.B : yc2.q1.C, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
            if (z16) {
                bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                yc2.p0.hb((yc2.p0) mVarC2, 4, null, 2, null);
            } else {
                bv4.m mVarC3 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                yc2.p0.hb((yc2.p0) mVarC3, 3, null, 2, null);
            }
        }
        this.f22457f.a(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}
