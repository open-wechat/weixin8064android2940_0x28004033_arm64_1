package hp1;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class l3 implements DialogInterface.OnClickListener {
    public l3(m3 m3Var) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "RealnameVerifyUtil cancel", null);
    }
}
