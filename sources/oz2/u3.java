package oz2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.label.ui.ContactLabelUI;

/* loaded from: classes10.dex */
public class u3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelUI f323449d;

    public u3(ContactLabelUI contactLabelUI) {
        this.f323449d = contactLabelUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws Throwable {
        ContactLabelUI.O6(this.f323449d);
    }
}
