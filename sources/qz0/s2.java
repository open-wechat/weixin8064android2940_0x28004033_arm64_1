package qz0;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class s2 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ rz0.d1 f341127d;

    public s2(t2 t2Var, rz0.d1 d1Var) {
        this.f341127d = d1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f341127d);
    }
}
