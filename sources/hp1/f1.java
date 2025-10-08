package hp1;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class f1 implements DialogInterface.OnClickListener {
    public f1(g1 g1Var) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CollectMainUI", "RealnameVerifyUtil cancel", null);
    }
}
