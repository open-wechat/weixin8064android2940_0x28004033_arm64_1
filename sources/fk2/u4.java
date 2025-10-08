package fk2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.FinderVstStruct;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import nt0.kc;
import wq4.al2;

/* loaded from: classes2.dex */
public final class u4 {

    /* renamed from: a, reason: collision with root package name */
    public static final u4 f230661a = new u4();

    /* renamed from: b, reason: collision with root package name */
    public static long f230662b;

    public final void a(AppCompatActivity context, boolean z16) {
        String string;
        String string2;
        if (z16 || f230662b > 0) {
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            FinderVstStruct finderVstStruct = new FinderVstStruct();
            String str = "";
            if (al2VarJ3 == null || (string = al2VarJ3.getString(0)) == null) {
                string = "";
            }
            finderVstStruct.f55246d = finderVstStruct.b("sessionid", string, true);
            if (al2VarJ3 != null && (string2 = al2VarJ3.getString(1)) != null) {
                str = string2;
            }
            finderVstStruct.f55247e = finderVstStruct.b("contextid", str, true);
            finderVstStruct.f55248f = finderVstStruct.b("event_id", z16 ? "1" : "2", true);
            finderVstStruct.f55249g = kc.c();
            finderVstStruct.f55250h = finderVstStruct.b("vst_type", "3", true);
            finderVstStruct.f55251i = (z16 || f230662b <= 0) ? 0L : kc.c() - f230662b;
            finderVstStruct.k();
            ((f3) bv4.n0.c(f3.class)).Dg(finderVstStruct);
            if (z16) {
                return;
            }
            f230662b = 0L;
        }
    }
}
