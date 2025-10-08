package qp3;

import android.content.DialogInterface;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.setting.ui.qrcode.ShowQRCodeStep1UI;
import rg0.j1;
import w80.a2;

/* loaded from: classes6.dex */
public class s implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ a2 f338796d;

    public s(ShowQRCodeStep1UI showQRCodeStep1UI, a2 a2Var) {
        this.f338796d = a2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        j1.d().d((n1) this.f338796d);
    }
}
