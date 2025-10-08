package xx0;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* loaded from: classes7.dex */
public final class j implements DialogInterface.OnKeyListener {

    /* renamed from: d */
    public final /* synthetic */ m f428185d;

    public j(m mVar) {
        this.f428185d = mVar;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return false;
        }
        m mVar = this.f428185d;
        mVar.j(new i(mVar));
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        return true;
    }
}
