package qz0;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.VerifyQQUI;

/* loaded from: classes13.dex */
public class o5 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ VerifyQQUI f341097d;

    public o5(VerifyQQUI verifyQQUI) {
        this.f341097d = verifyQQUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        VerifyQQUI verifyQQUI = this.f341097d;
        oz0.b bVar = new oz0.b(verifyQQUI.f68867g, verifyQQUI.f68868h, verifyQQUI.f68871n.getSecImgSid(), verifyQQUI.f68871n.getSecImgCode(), verifyQQUI.f68871n.getSecImgEncryptKey(), 1, verifyQQUI.f68872o, verifyQQUI.f68873p, true);
        rg0.j1.d().g(bVar);
        verifyQQUI.f68866f = tw4.e1.P(verifyQQUI.getContext(), verifyQQUI.getString(R.string.aig), verifyQQUI.getString(R.string.ai8), true, true, new n5(this, bVar));
    }
}
