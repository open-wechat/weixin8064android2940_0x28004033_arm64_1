package oz2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.label.ui.ContactEditLabel;

/* loaded from: classes7.dex */
public final class o0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactEditLabel f323388d;

    public o0(ContactEditLabel contactEditLabel) {
        this.f323388d = contactEditLabel;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        ContactEditLabel.K6(this.f323388d);
    }
}
