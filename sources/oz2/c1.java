package oz2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.label.ui.ContactLabelEditUI;
import nt0.n8;

/* loaded from: classes7.dex */
public class c1 implements DialogInterface.OnCancelListener {
    public c1(ContactLabelEditUI contactLabelEditUI) {
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n8.e().c(g61.c.CTRL_INDEX);
        n8.e().c(637);
    }
}
