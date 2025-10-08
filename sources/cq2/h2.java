package cq2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.soter.core.biometric.FingerprintManagerProxy;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class h2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.wallet_core.h f205313d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f205314e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f205315f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.h2 f205316g;

    public h2(j2 j2Var, com.tencent.mm.wallet_core.h hVar, Bundle bundle, Activity activity, com.tencent.mm.ui.widget.dialog.h2 h2Var) {
        this.f205313d = hVar;
        this.f205314e = bundle;
        this.f205315f = activity;
        this.f205316g = h2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fingerprint/mgr/WalletSoterServiceImpl$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.WalletSoterService", "click fingerprint btn", null);
        if (this.f205313d != null) {
            Bundle bundle = this.f205314e;
            bundle.putBoolean("key_show_guide", false);
            Intent intent = new Intent();
            intent.putExtras(bundle);
            oq4.l.j(this.f205315f, FingerprintManagerProxy.FINGERPRINT_SERVICE, ".ui.FingerPrintAuthTransparentUI", intent, null);
        }
        this.f205316g.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/fingerprint/mgr/WalletSoterServiceImpl$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
