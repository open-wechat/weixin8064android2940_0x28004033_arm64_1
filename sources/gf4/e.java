package gf4;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.plugin.finder.feed.ui.ec;
import vm4.k;

/* loaded from: classes9.dex */
public class e implements com.tencent.mm.wallet_core.g {

    /* renamed from: a */
    public final /* synthetic */ g f238058a;

    public e(g gVar) {
        this.f238058a = gVar;
    }

    @Override // com.tencent.mm.wallet_core.g
    public Intent onProcessEnd(int i16, Bundle bundle) {
        g gVar = this.f238058a;
        k kVar = gVar.f238060d;
        if (kVar != null) {
            ((ec) kVar).getClass();
            WalletRealNameResultNotifyEvent walletRealNameResultNotifyEvent = new WalletRealNameResultNotifyEvent();
            walletRealNameResultNotifyEvent.f52314g.f214693a = i16;
            walletRealNameResultNotifyEvent.e();
        }
        gVar.f238060d = null;
        return null;
    }
}
