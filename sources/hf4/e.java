package hf4;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import rf4.y0;

/* loaded from: classes10.dex */
public class e implements DialogInterface.OnClickListener {
    public e(f fVar) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BindCardProcess", "NetSceneTenpayBindBankcard dialog lCancel", null);
        y0.a(0);
    }
}
