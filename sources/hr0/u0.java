package hr0;

import android.widget.RadioGroup;
import com.tencent.mm.R;
import jr0.i5;
import jr0.z7;
import js0.m7;
import js0.w6;

/* loaded from: classes6.dex */
public final class u0 implements RadioGroup.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f264509a;

    public u0(v0 v0Var) {
        this.f264509a = v0Var;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public final void onCheckedChanged(RadioGroup radioGroup, int i16) {
        kotlin.jvm.internal.o.g(radioGroup, "radioGroup");
        radioGroup.performHapticFeedback(6);
        qf.d dVar = qf.d.Auto;
        if (i16 != R.id.rpa) {
            if (i16 == R.id.s46) {
                dVar = qf.d.Woman;
            } else if (i16 == R.id.s8e) {
                dVar = qf.d.Man;
            }
        }
        z7 z7Var = this.f264509a.f264511g;
        z7Var.getClass();
        kotlinx.coroutines.l.d(z7Var.f283093J, null, null, new i5(z7Var, dVar, null), 3, null);
        int iOrdinal = dVar.ordinal();
        String str = "Auto";
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                str = "Man";
            } else if (iOrdinal == 2) {
                str = "Woman";
            }
        }
        m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        m7Var.getClass();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new w6(m7Var, str, null), 3, null);
    }
}
