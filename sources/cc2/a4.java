package cc2;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public final class a4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22064d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f22065e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c4 f22066f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ us4.n f22067g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(p8 p8Var, boolean z16, c4 c4Var, us4.n nVar) {
        super(2);
        this.f22064d = p8Var;
        this.f22065e = z16;
        this.f22066f = c4Var;
        this.f22067g = nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        p8 p8Var = this.f22064d;
        zd2.d4 d4Var = (zd2.d4) p8Var.c(zd2.d4.class);
        boolean z16 = this.f22065e;
        d4Var.F = z16;
        MMActivity mMActivity = p8Var.f22521d;
        if (zBooleanValue) {
            String string = z16 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.jnq) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f49065jo0);
            kotlin.jvm.internal.o.d(string);
            if (this.f22066f.k()) {
                if (z16) {
                    i72.v3 v3Var = (i72.v3) p8Var.e(i72.v3.class);
                    if (v3Var != null) {
                        if (v3Var.f267978m == null) {
                            v3Var.f267978m = new com.tencent.mm.plugin.finder.live.widget.w7(v3Var.B3(), v3Var);
                        }
                        com.tencent.mm.plugin.finder.live.widget.w7 w7Var = v3Var.f267978m;
                        if (w7Var != null) {
                            w7Var.T(false);
                        }
                    }
                } else {
                    i72.v3 v3Var2 = (i72.v3) p8Var.e(i72.v3.class);
                    if (v3Var2 != null) {
                        v3Var2.P3("", "SwitchClose");
                    }
                }
            }
            tw4.u7.h(mMActivity, string);
        } else {
            tw4.u7.b(mMActivity, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d36));
        }
        this.f22067g.a(Boolean.valueOf(zBooleanValue));
        return oh5.f0.f319900a;
    }
}
