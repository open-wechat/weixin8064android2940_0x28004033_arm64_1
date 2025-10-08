package qp3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.setting.ui.qrcode.GetQRCodeInfoUI;

/* loaded from: classes9.dex */
public class d implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GetQRCodeInfoUI f338782d;

    public d(GetQRCodeInfoUI getQRCodeInfoUI) {
        this.f338782d = getQRCodeInfoUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f338782d.finish();
    }
}
