package r83;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class b implements DialogInterface.OnClickListener {
    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        d.c(c.i(), 0, 0, 1, 0, 0, 0, 0, 0, null, 0);
        dialogInterface.cancel();
    }
}
