package qz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.bind.ui.BindLinkedInUI;

/* loaded from: classes9.dex */
public class t implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindLinkedInUI f341133d;

    public t(BindLinkedInUI bindLinkedInUI) {
        this.f341133d = bindLinkedInUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = BindLinkedInUI.F;
        this.f341133d.L6();
    }
}
