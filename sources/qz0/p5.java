package qz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.bind.ui.VerifyQQUI;

/* loaded from: classes13.dex */
public class p5 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ VerifyQQUI f341106d;

    public p5(VerifyQQUI verifyQQUI) {
        this.f341106d = verifyQQUI;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f341106d.f68871n = null;
    }
}
