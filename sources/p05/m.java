package p05;

import android.content.DialogInterface;
import bu0.x2;
import cu0.g0;
import rg0.j1;

/* loaded from: classes7.dex */
public class m implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f323613d;

    public m(n nVar, g0 g0Var) {
        this.f323613d = g0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        x2.ma().getClass();
        j1.n().f345592b.d(this.f323613d);
    }
}
