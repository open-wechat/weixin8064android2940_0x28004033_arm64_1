package sz0;

import android.content.DialogInterface;
import rz0.o1;

/* loaded from: classes13.dex */
public class x0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ o1 f359783d;

    /* renamed from: e */
    public final /* synthetic */ a1 f359784e;

    public x0(a1 a1Var, o1 o1Var) {
        this.f359784e = a1Var;
        this.f359783d = o1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f359783d);
        this.f359784e.f359701e.getClass();
    }
}
