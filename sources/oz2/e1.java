package oz2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.label.ui.ContactLabelEditUI;

/* loaded from: classes7.dex */
public class e1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactLabelEditUI f323298d;

    public e1(ContactLabelEditUI contactLabelEditUI) {
        this.f323298d = contactLabelEditUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ContactLabelEditUI.M6(this.f323298d);
    }
}
