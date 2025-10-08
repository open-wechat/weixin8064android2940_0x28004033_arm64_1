package oz2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.label.ui.ContactLabelUI;

/* loaded from: classes10.dex */
public class v3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactLabelUI f323454d;

    public v3(ContactLabelUI contactLabelUI) {
        this.f323454d = contactLabelUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ContactLabelUI.N6(this.f323454d);
    }
}
