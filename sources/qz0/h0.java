package qz0;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;
import com.tencent.mm.plugin.account.bind.ui.BindMContactStatusUI;
import com.tencent.mm.ui.MMWizardActivity;

/* loaded from: classes7.dex */
public class h0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindMContactIntroUI f341035d;

    public h0(BindMContactIntroUI bindMContactIntroUI) {
        this.f341035d = bindMContactIntroUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        BindMContactIntroUI bindMContactIntroUI = this.f341035d;
        MMWizardActivity.O6(bindMContactIntroUI, new Intent(bindMContactIntroUI, (Class<?>) BindMContactStatusUI.class));
    }
}
