package eg4;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.GetA8KeyRedirectEvent;
import com.tencent.mm.plugin.wallet_index.model.WalletGetA8KeyRedirectListener;

/* loaded from: classes9.dex */
public class s implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletGetA8KeyRedirectListener f221223d;

    public s(WalletGetA8KeyRedirectListener walletGetA8KeyRedirectListener) {
        this.f221223d = walletGetA8KeyRedirectListener;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        GetA8KeyRedirectEvent getA8KeyRedirectEvent = this.f221223d.f171022f;
        Runnable runnable = getA8KeyRedirectEvent.f181874d;
        if (runnable != null) {
            getA8KeyRedirectEvent.f51722h.f212600a = 1;
            runnable.run();
        }
    }
}
