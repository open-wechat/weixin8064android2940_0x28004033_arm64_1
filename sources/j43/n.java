package j43;

import android.content.DialogInterface;
import com.tencent.mm.ui.widget.dialog.r3;
import nt0.n8;

/* loaded from: classes7.dex */
public class n implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h43.g0 f276731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f276732e;

    public n(o oVar, h43.g0 g0Var) {
        this.f276732e = oVar;
        this.f276731d = g0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n8.e().d(this.f276731d);
        o oVar = this.f276732e;
        r3 r3Var = oVar.f276737a.f276772f;
        if (r3Var != null) {
            r3Var.dismiss();
            oVar.f276737a.f276772f = null;
        }
    }
}
