package ox0;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.util.Locale;
import nt0.kc;
import r53.i3;

/* loaded from: classes4.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ di5.l f322865d;

    /* renamed from: e */
    public final /* synthetic */ nx0.g0 f322866e;

    /* renamed from: f */
    public final /* synthetic */ Context f322867f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(di5.l lVar, nx0.g0 g0Var, Context context) {
        super(1);
        this.f322865d = lVar;
        this.f322866e = g0Var;
        this.f322867f = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.f322865d.invoke(Boolean.valueOf(zBooleanValue));
        m2.j("MicroMsg.OpenIMKefuLocationReqController", "reportLocation success:%s", Boolean.valueOf(zBooleanValue));
        if (zBooleanValue) {
            nx0.g0 g0Var = this.f322866e;
            String str = g0Var.field_username;
            if (str == null) {
                str = "";
            }
            String string = this.f322867f.getString(R.string.g0o, g0Var.field_nickname);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            k8 k8VarKa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka();
            i8 i8Var = new i8();
            i8Var.h1(kc.a());
            i8Var.G1(str);
            i8Var.g1(string);
            i8Var.setType(10000);
            k8VarKa.Ka(i8Var);
            g0Var.field_needReport = true;
            g0Var.field_hasSetReport = true;
            nx0.n0.c(g0Var);
            String str2 = g0Var.field_username;
            String str3 = str2 != null ? str2 : "";
            String field_locationType = g0Var.field_locationType;
            kotlin.jvm.internal.o.f(field_locationType, "field_locationType");
            d1 d1Var = d1.f322858d;
            String lowerCase = field_locationType.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
            boolean zB = kotlin.jvm.internal.o.b(lowerCase, "wgs84");
            if (j1.f322902b == null) {
                j1.f322902b = new i1(str3, zB, 2, d1Var);
            }
            if (zB) {
                ru0.p.d().i(j1.f322902b, false);
            } else {
                ru0.p.d().h(j1.f322902b, false);
            }
        }
        return oh5.f0.f319900a;
    }
}
