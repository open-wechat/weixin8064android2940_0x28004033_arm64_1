package fk2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import wq4.al2;

/* loaded from: classes2.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f230635d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(AppCompatActivity appCompatActivity) {
        super(0);
        this.f230635d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        AppCompatActivity activity = this.f230635d;
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        ((jz) zVar.a(activity).a(jz.class)).f126833p = strYa;
        jz jzVar = activity instanceof MMFragmentActivity ? (jz) zVar.a(activity).a(jz.class) : null;
        if (jzVar != null) {
            o0 o0Var = jzVar.R;
            a4 a4Var = o0Var instanceof a4 ? (a4) o0Var : null;
            al2 al2Var = a4Var != null ? a4Var.f230518h : null;
            if (al2Var != null) {
                al2Var.set(0, strYa);
            }
            f1 f1Var = jzVar.Z;
            if (!(f1Var instanceof a4)) {
                f1Var = null;
            }
            al2 al2Var2 = f1Var != null ? f1Var.f230518h : null;
            if (al2Var2 != null) {
                al2Var2.set(0, strYa);
            }
            a4 a4Var2 = jzVar.V;
            if (!(a4Var2 instanceof a4)) {
                a4Var2 = null;
            }
            al2 al2Var3 = a4Var2 != null ? a4Var2.f230518h : null;
            if (al2Var3 != null) {
                al2Var3.set(0, strYa);
            }
            f1 f1Var2 = jzVar.f126829l1;
            if (!(f1Var2 instanceof a4)) {
                f1Var2 = null;
            }
            al2 al2Var4 = f1Var2 != null ? f1Var2.f230518h : null;
            if (al2Var4 != null) {
                al2Var4.set(0, strYa);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskReporter", "switch multi task sessionId update: " + ((jz) zVar.a(activity).a(jz.class)).f126833p, null);
        return oh5.f0.f319900a;
    }
}
