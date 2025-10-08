package j43;

import android.content.DialogInterface;
import com.tencent.mm.ui.widget.dialog.r3;
import nt0.n8;

/* loaded from: classes7.dex */
public class s implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h43.g0 f276756d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f276757e;

    public s(u uVar, h43.g0 g0Var) {
        this.f276757e = uVar;
        this.f276756d = g0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n8.e().d(this.f276756d);
        u uVar = this.f276757e;
        r3 r3Var = uVar.f276772f;
        if (r3Var != null) {
            r3Var.dismiss();
            uVar.f276772f = null;
        }
    }
}
