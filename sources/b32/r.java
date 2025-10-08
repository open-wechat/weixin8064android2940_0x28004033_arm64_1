package b32;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import java.util.LinkedList;
import pp2.g8;
import pp2.xa;
import wq4.lf2;
import wq4.na2;

/* loaded from: classes.dex */
public final class r implements g8 {

    /* renamed from: a */
    public static final r f11603a = new r();

    /* JADX WARN: Multi-variable type inference failed */
    public void c(Context context, int i16, long j16, String finderUsername, di5.l callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(callback, "callback");
        k32.h0 h0Var = k32.h0.f286013e;
        h0Var.getClass();
        androidx.lifecycle.y yVar = context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null;
        if (yVar == null) {
            return;
        }
        k32.g0 g0Var = new k32.g0(callback, i16, context);
        if (i16 != 1) {
            h0Var.s(yVar, i16, j16, finderUsername, g0Var);
            return;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
        View viewInflate = ad.b(context).inflate(R.layout.ag3, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.ob5)).setText(context.getResources().getString(R.string.mqt));
        i1Var.r(viewInflate, false);
        i1Var.f198461i = new k32.e0(context);
        i1Var.f198469q = new k32.f0(yVar, i16, j16, finderUsername, g0Var);
        i1Var.u();
    }

    public void d(int i16, LinkedList objIds, LinkedList collectionIds, xa xaVar) {
        kotlin.jvm.internal.o.g(objIds, "objIds");
        kotlin.jvm.internal.o.g(collectionIds, "collectionIds");
        k32.r rVar = k32.r.f286044e;
        rVar.getClass();
        na2 na2Var = new na2();
        na2Var.set(0, Integer.valueOf(i16));
        na2Var.set(1, objIds);
        na2Var.set(2, collectionIds);
        m2.j(k32.r.f286045f, "modifyPlayHistorySet op_type:" + na2Var.getInteger(0), null);
        k32.u0.r(rVar, na2Var, xaVar, false, false, null, null, 60, null);
    }

    public void e(int i16, int i17, long j16) {
        k32.u uVar = k32.u.f286060e;
        uVar.getClass();
        StringBuilder sb6 = new StringBuilder("modifyTeenModeSetting: flag=");
        wk5.a.a(2);
        String string = Long.toString(j16, 2);
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        sb6.append(", birthYear=");
        sb6.append(i16);
        sb6.append(", birthMonth=");
        sb6.append(i17);
        m2.j(k32.u.f286061f, sb6.toString(), null);
        lf2 lf2Var = new lf2();
        lf2Var.set(0, Integer.valueOf(i16));
        lf2Var.set(1, Integer.valueOf(i17));
        lf2Var.set(2, Long.valueOf(j16));
        k32.u0.r(uVar, lf2Var, null, false, false, null, null, 60, null);
    }
}
