package qz0;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindGoogleContactIntroUI;

/* loaded from: classes3.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f340981d;

    public c(e eVar) {
        this.f340981d = eVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        BindGoogleContactIntroUI bindGoogleContactIntroUI = this.f340981d.f340993d;
        bindGoogleContactIntroUI.f68698o = new rz0.b1(rz0.a1.MM_BIND_GCONTACT_OPCODE_UNBIND, bindGoogleContactIntroUI.f68696m, 1);
        rg0.j1.d().g(bindGoogleContactIntroUI.f68698o);
        bindGoogleContactIntroUI.f68697n = tw4.e1.P(bindGoogleContactIntroUI, bindGoogleContactIntroUI.getString(R.string.yv), bindGoogleContactIntroUI.getString(R.string.zq), true, true, new g(bindGoogleContactIntroUI));
    }
}
