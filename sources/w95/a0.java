package w95;

import android.content.DialogInterface;
import com.tencent.mm.modelbase.n1;
import java.util.Iterator;
import rg0.j1;

/* loaded from: classes10.dex */
public class a0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f389991d;

    public a0(b0 b0Var) {
        this.f389991d = b0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        b0 b0Var = this.f389991d;
        if (b0Var.f390000h == null || !b0Var.f389998f.isEmpty()) {
            return;
        }
        b0Var.f390000h.dismiss();
        Iterator it = b0Var.f389999g.iterator();
        while (it.hasNext()) {
            n1 n1Var = (n1) it.next();
            j1.i();
            j1.n().f345592b.d(n1Var);
        }
        b0Var.f389999g.clear();
    }
}
