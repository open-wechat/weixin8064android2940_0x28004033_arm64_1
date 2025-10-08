package qp3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.setting.ui.qrcode.GetQRCodeInfoUI;

/* loaded from: classes9.dex */
public class b implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ GetQRCodeInfoUI f338780d;

    public b(GetQRCodeInfoUI getQRCodeInfoUI) {
        this.f338780d = getQRCodeInfoUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f338780d.finish();
    }
}
