package nc1;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class q implements DialogInterface.OnClickListener {
    public q(c0 c0Var) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.AppBrandIDCardUI", "[showVerifySmsAlert] btn click", null);
    }
}
