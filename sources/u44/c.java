package u44;

import androidx.lifecycle.j0;
import com.tencent.mm.repairer.config.textstatus.RepairerConfigTextStatusCgiOpt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import oh5.g;
import oh5.h;
import oh5.n;
import r44.u;

/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f369894a;

    /* renamed from: b, reason: collision with root package name */
    public static final j0 f369895b;

    /* renamed from: c, reason: collision with root package name */
    public static final g f369896c;

    /* renamed from: d, reason: collision with root package name */
    public static final g f369897d;

    static {
        c cVar = new c();
        f369894a = cVar;
        j0 j0Var = new j0(Boolean.FALSE);
        f369895b = j0Var;
        f369896c = h.a(b.f369893d);
        f369897d = h.a(a.f369892d);
        boolean zI = r4.H("status.kv_name").i("status.btn_more_red", true);
        m2.j("MicroMsg.TextStatus.StatusLogicConfig", "BtnMoreRedDot publish:" + cVar.b() + " kv:" + zI, null);
        Boolean boolValueOf = Boolean.valueOf(cVar.b() && zI);
        if (boolValueOf != null) {
            boolValueOf.booleanValue();
            j0Var.postValue(boolValueOf);
        }
    }

    public final boolean a() {
        if (u.f342024d) {
            return ((Boolean) ((n) f369897d).getValue()).booleanValue() || b();
        }
        return false;
    }

    public final boolean b() {
        return u.f342024d && ((Boolean) ((n) f369897d).getValue()).booleanValue() && ((Boolean) ((n) f369896c).getValue()).booleanValue();
    }

    public final boolean c() {
        boolean zI = r4.H("status.kv_name").i("status.dialog_red", true);
        m2.j("MicroMsg.TextStatus.StatusLogicConfig", "DialogRedDot publish:" + b() + " kv:" + zI, null);
        return b() && zI;
    }

    public final boolean d() {
        boolean z16 = qy1.d.g().c(new RepairerConfigTextStatusCgiOpt()) == 1 && u.f342024d;
        m2.j("MicroMsg.TextStatus.StatusLogicConfig", "isUseCgiOptConfig %b", Boolean.valueOf(z16));
        return z16;
    }

    public final void e(boolean z16) {
        m2.j("MicroMsg.TextStatus.StatusLogicConfig", "updateDialogRedDot:" + z16, null);
        r4.H("status.kv_name").C("status.dialog_red", z16);
    }

    public final void f(boolean z16) {
        m2.j("MicroMsg.TextStatus.StatusLogicConfig", "updateProfileBtnMoreRedDot:" + z16, null);
        r4.H("status.kv_name").C("status.btn_more_red", z16);
        Boolean boolValueOf = Boolean.valueOf(z16);
        if (boolValueOf != null) {
            boolValueOf.booleanValue();
            f369895b.postValue(boolValueOf);
        }
    }
}
