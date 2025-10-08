package r54;

import android.content.DialogInterface;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes7.dex */
public final class t0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t54.a f342592d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f342593e;

    public t0(t54.a aVar, e1 e1Var) {
        this.f342592d = aVar;
        this.f342593e = e1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f342592d);
        r3 r3Var = this.f342593e.R;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }
}
