package j74;

import android.content.DialogInterface;
import com.tencent.mm.plugin.ting.base.view.TingBaseHalfDialog;

/* loaded from: classes6.dex */
public final class g implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ TingBaseHalfDialog f278460d;

    public g(TingBaseHalfDialog tingBaseHalfDialog) {
        this.f278460d = tingBaseHalfDialog;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i16 = TingBaseHalfDialog.f164669r;
        this.f278460d.B();
    }
}
