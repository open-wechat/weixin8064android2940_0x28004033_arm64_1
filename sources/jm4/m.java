package jm4;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import rf4.y0;

/* loaded from: classes10.dex */
public class m implements DialogInterface.OnClickListener {
    public m(n nVar) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.OpenWXCreditProcess", "NetSceneTenpayBindBankcard dialog lCancel", null);
        y0.a(0);
    }
}
