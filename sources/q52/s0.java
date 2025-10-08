package q52;

import android.content.DialogInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* loaded from: classes6.dex */
public final class s0 implements DialogInterface.OnShowListener {

    /* renamed from: d */
    public final /* synthetic */ u0 f333275d;

    public s0(u0 u0Var) {
        this.f333275d = u0Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        BottomSheetBehavior bottomSheetBehavior = this.f333275d.f333289h;
        if (bottomSheetBehavior == null) {
            return;
        }
        bottomSheetBehavior.B(3);
    }
}
