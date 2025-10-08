package oz2;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelEditUI;
import nt0.n8;

/* loaded from: classes7.dex */
public class o1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactLabelEditUI f323389d;

    public o1(ContactLabelEditUI contactLabelEditUI) {
        this.f323389d = contactLabelEditUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ContactLabelEditUI contactLabelEditUI = this.f323389d;
        com.tencent.mm.storage.h3 h3Var = contactLabelEditUI.f134747h;
        if (h3Var.field_isTemporary) {
            contactLabelEditUI.N6(h3Var);
        } else {
            contactLabelEditUI.B = tw4.e1.P(contactLabelEditUI, contactLabelEditUI.getString(R.string.f46545yv), contactLabelEditUI.getString(R.string.g8w), true, true, new c1(contactLabelEditUI));
            n8.e().g(new nz2.c(h3Var.field_labelID + ""));
        }
        if (contactLabelEditUI.E) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16097, 1, 2, 2);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16097, 1, 2, 3);
        }
    }
}
