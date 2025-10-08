package qz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.bind.ui.BindLinkedInUI;

/* loaded from: classes9.dex */
public class v implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x f341148d;

    public v(x xVar) {
        this.f341148d = xVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        BindLinkedInUI bindLinkedInUI = this.f341148d.f341164d;
        int i17 = BindLinkedInUI.F;
        bindLinkedInUI.K6(false);
    }
}
