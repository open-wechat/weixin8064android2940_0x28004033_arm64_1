package ox0;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import nt0.kc;
import r53.i3;

/* loaded from: classes4.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f322872d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx0.g0 f322873e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f322874f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(di5.l lVar, nx0.g0 g0Var, Context context) {
        super(1);
        this.f322872d = lVar;
        this.f322873e = g0Var;
        this.f322874f = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.f322872d.invoke(Boolean.valueOf(zBooleanValue));
        if (zBooleanValue) {
            nx0.g0 g0Var = this.f322873e;
            String str = g0Var.field_username;
            if (str == null) {
                str = "";
            }
            String string = this.f322874f.getString(R.string.g0p, g0Var.field_nickname);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            k8 k8VarKa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka();
            i8 i8Var = new i8();
            i8Var.h1(kc.a());
            i8Var.G1(str);
            i8Var.g1(string);
            i8Var.setType(10000);
            k8VarKa.Ka(i8Var);
            g0Var.field_needReport = false;
            nx0.n0.c(g0Var);
        }
        return oh5.f0.f319900a;
    }
}
