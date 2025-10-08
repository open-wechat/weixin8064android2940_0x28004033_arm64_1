package v25;

import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import ft4.f;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import mx0.b0;
import ox0.i2;
import p53.u0;
import s25.j;
import t25.d;
import t25.e;
import x25.l0;

/* loaded from: classes.dex */
public final class a {
    public a(i iVar) {
    }

    public final j a(AppCompatActivity activity, String id6, d3 contact, int i16, String managerHeadDisplay, b extension) {
        f stateCenter;
        l0 l0Var;
        o.g(activity, "activity");
        o.g(id6, "id");
        o.g(contact, "contact");
        o.g(managerHeadDisplay, "managerHeadDisplay");
        o.g(extension, "extension");
        e eVarA = t25.b.f360362a.a(activity, contact, extension.f377977b, extension.f377978c, extension.f377976a);
        String strH1 = contact.h1();
        o.f(strH1, "getUsername(...)");
        CharSequence charSequence = eVarA.f360366a;
        String str = "";
        j jVar = new j(id6, i16, strH1, charSequence == null ? "" : charSequence, extension, 0, 32, null);
        jVar.k(eVarA.f360367b);
        b0 b0Var = (b0) n0.c(b0.class);
        if (b0Var != null) {
            String strNa = ((i2) b0Var).Na(contact.V0(), contact.O0());
            if (strNa != null) {
                str = strNa;
            }
        }
        jVar.f351534m = str;
        if (!x8.J0(str) && o.b("3552365301", contact.V0())) {
            jVar.f351534m = "@" + ((Object) jVar.f351534m);
        }
        if ((activity instanceof BaseMvvmActivity) && (stateCenter = ((BaseMvvmActivity) activity).getStateCenter()) != null && (l0Var = (l0) stateCenter.getState()) != null) {
            jVar.f351545x = l0Var.e();
            String str2 = jVar.f351530f;
            jVar.f351544w = l0Var.f(str2);
            jVar.f351543v = l0Var.d(str2);
        }
        jVar.f351537p = managerHeadDisplay;
        jVar.f351538q = activity.getResources().getColor(R.color.c);
        return jVar;
    }

    public final j b(AppCompatActivity activity, String id6, d3 contact, int i16, b extension) {
        f stateCenter;
        l0 l0Var;
        o.g(activity, "activity");
        o.g(id6, "id");
        o.g(contact, "contact");
        o.g(extension, "extension");
        t25.a aVar = t25.b.f360362a;
        e eVarA = aVar.a(activity, contact, extension.f377977b, extension.f377978c, extension.f377976a);
        String strH1 = contact.h1();
        o.f(strH1, "getUsername(...)");
        CharSequence charSequence = eVarA.f360366a;
        String str = "";
        j jVar = new j(id6, i16, strH1, charSequence == null ? "" : charSequence, extension, 0, 32, null);
        jVar.k(eVarA.f360367b);
        b0 b0Var = (b0) n0.c(b0.class);
        if (b0Var != null) {
            String strNa = ((i2) b0Var).Na(contact.V0(), contact.O0());
            if (strNa != null) {
                str = strNa;
            }
        }
        jVar.f351534m = str;
        if (!x8.J0(str) && o.b("3552365301", contact.V0())) {
            jVar.f351534m = "@" + ((Object) jVar.f351534m);
        }
        if ((activity instanceof BaseMvvmActivity) && (stateCenter = ((BaseMvvmActivity) activity).getStateCenter()) != null && (l0Var = (l0) stateCenter.getState()) != null) {
            jVar.f351545x = l0Var.e();
            String str2 = jVar.f351530f;
            jVar.f351544w = l0Var.f(str2);
            jVar.f351543v = l0Var.d(str2);
        }
        d dVarC = aVar.c(extension.f377980e, contact, extension.f377976a);
        extension.f377980e = dVarC.f360363a;
        String str3 = dVarC.f360364b;
        o.g(str3, "<set-?>");
        extension.f377981f = str3;
        jVar.m(dVarC.f360365c);
        jVar.f351538q = activity.getResources().getColor(R.color.c);
        return jVar;
    }

    public final String c(d3 memberContact, e2 e2Var) {
        o.g(memberContact, "memberContact");
        String strI0 = e2Var != null ? e2Var.I0(memberContact.h1()) : null;
        if (strI0 == null) {
            strI0 = "";
        }
        if (!x8.K0(strI0)) {
            return strI0;
        }
        String strAa = ((o53.a) ((u0) n0.c(u0.class))).aa(memberContact);
        return strAa != null ? strAa : "";
    }
}
