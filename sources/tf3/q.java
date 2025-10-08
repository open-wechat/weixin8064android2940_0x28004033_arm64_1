package tf3;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class q implements DialogInterface.OnClickListener {
    public q(r rVar) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("Micromsg.ContactOpLogResult", "moveInBlackList click i know", null);
    }
}
