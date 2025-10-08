package qe;

import android.content.DialogInterface;
import ki5.v;
import ne.k0;
import ue.s;

/* loaded from: classes6.dex */
public final class b implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean[] f335809d;

    public b(boolean[] zArr) {
        this.f335809d = zArr;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        boolean[] zArr = this.f335809d;
        boolean z16 = zArr[0];
        v[] vVarArr = k0.f310600b;
        v vVar = vVarArr[1];
        Boolean boolValueOf = Boolean.valueOf(z16);
        s sVar = k0.f310602d;
        k0 k0Var = k0.f310599a;
        sVar.c(k0Var, vVar, boolValueOf);
        boolean z17 = zArr[1];
        k0.f310603e.c(k0Var, vVarArr[2], Boolean.valueOf(z17));
    }
}
