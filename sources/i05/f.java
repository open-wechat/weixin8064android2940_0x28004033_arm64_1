package i05;

import android.content.DialogInterface;
import com.tencent.mm.ui.contact.privacy.ContactMgrOnlyChatUI;
import rg0.j1;

/* loaded from: classes.dex */
public class f implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ dv0.j0 f266024d;

    public f(ContactMgrOnlyChatUI contactMgrOnlyChatUI, dv0.j0 j0Var) {
        this.f266024d = j0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        j1.n().f345592b.d(this.f266024d);
    }
}
