package qz0;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;
import com.tencent.mm.sdk.platformtools.d9;

/* loaded from: classes6.dex */
public class t0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindMContactIntroUI f341134d;

    public t0(BindMContactIntroUI bindMContactIntroUI) {
        this.f341134d = bindMContactIntroUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        String str = d9.f182035a;
        boolean zA = ga5.a.f236988a.a();
        BindMContactIntroUI bindMContactIntroUI = this.f341134d;
        if (zA) {
            intent.putExtra("kintent_hint", bindMContactIntroUI.getString(R.string.j0c));
        } else {
            intent.putExtra("kintent_hint", bindMContactIntroUI.getString(R.string.j0d));
        }
        intent.putExtra("from_unbind", true);
        oq4.l.n(bindMContactIntroUI, "account", "com.tencent.mm.plugin.account.ui.RegByMobileSetPwdUI", intent, 1);
    }
}
