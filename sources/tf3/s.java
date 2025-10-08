package tf3;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class s implements DialogInterface.OnClickListener {
    public s(t tVar) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("Micromsg.ContactOpLogResult", "moveOutBlackList click i know", null);
    }
}
