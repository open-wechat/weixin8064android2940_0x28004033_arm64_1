package ge3;

import android.content.DialogInterface;
import android.util.SparseArray;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import java.util.LinkedList;
import r53.i3;
import rg0.j1;
import wq4.ut4;

/* loaded from: classes7.dex */
public final class s implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ u f237805d;

    public s(u uVar) {
        this.f237805d = uVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        u.f237807s = null;
        u uVar = this.f237805d;
        uVar.f237817r.d();
        SparseArray sparseArray = ((lv0.f) ((u1) ((i3) j1.s(i3.class))).Fa()).f300831d;
        if (sparseArray.indexOfKey(222) >= 0) {
            ((LinkedList) sparseArray.get(222)).remove(uVar);
        }
        ut4 ut4Var = (ut4) ((y80.e) ((z80.e) n0.c(z80.e.class))).da(uVar.f237808f, 4, ut4.class);
        if (ut4Var == null) {
            return;
        }
        ut4Var.f411950d = 0;
    }
}
