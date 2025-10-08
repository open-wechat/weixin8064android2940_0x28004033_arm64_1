package jx2;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.RemoteException;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.plugin.gwallet.GWalletUI;
import com.tencent.mm.sdk.platformtools.m2;
import kx2.i;
import kx2.j;

/* loaded from: classes11.dex */
public class d implements kx2.g {

    /* renamed from: a */
    public final /* synthetic */ GWalletUI f284479a;

    public d(GWalletUI gWalletUI) {
        this.f284479a = gWalletUI;
    }

    @Override // kx2.g
    public void a(j jVar) throws IntentSender.SendIntentException {
        boolean z16 = jVar.f294489a == 0;
        GWalletUI gWalletUI = this.f284479a;
        if (!z16) {
            m2.e("MicroMsg.GWalletUI", "Problem setting up in-app billing: " + jVar, null);
            Intent intent = new Intent();
            intent.putExtra("RESPONSE_CODE", jVar.a());
            int i16 = GWalletUI.f133779f;
            gWalletUI.setResult(-1, intent);
            gWalletUI.finish();
            return;
        }
        if (!"com.tencent.mm.gwallet.ACTION_PAY_REQUEST".equals(gWalletUI.getIntent().getAction())) {
            gWalletUI.B6(gWalletUI.getIntent().getBooleanExtra("is_direct", true));
            return;
        }
        int i17 = GWalletUI.f133779f;
        Intent intent2 = gWalletUI.getIntent();
        String stringExtra = intent2.getStringExtra("product_id");
        String stringExtra2 = intent2.getStringExtra("developer_pay_load");
        i iVar = gWalletUI.f133780d;
        e eVar = new e(gWalletUI);
        iVar.c("launchPurchaseFlow");
        try {
            Bundle bundleD = ((b7.a) iVar.f294484b).d(3, iVar.f294483a.getPackageName(), stringExtra, "inapp", stringExtra2);
            int iE = iVar.e(bundleD);
            if (iE != 0) {
                eVar.a(new j(iE, "Unable to buy item"), null);
            } else {
                PendingIntent pendingIntent = (PendingIntent) bundleD.getParcelable("BUY_INTENT");
                iVar.f294487e = 10001;
                iVar.f294488f = eVar;
                IntentSender intentSender = pendingIntent.getIntentSender();
                Intent intent3 = new Intent();
                Integer num = 0;
                int iIntValue = num.intValue();
                Integer num2 = 0;
                int iIntValue2 = num2.intValue();
                Integer num3 = 0;
                gWalletUI.startIntentSenderForResult(intentSender, 10001, intent3, iIntValue, iIntValue2, num3.intValue());
            }
        } catch (IntentSender.SendIntentException e16) {
            iVar.g("SendIntentException while launching purchase flow for sku " + stringExtra);
            m2.n("MicroMsg.IabHelper", e16, "", new Object[0]);
            eVar.a(new j(TXLivePluginDef.ErrorCode.CODE_VALUEISNULL, "Failed to send intent."), null);
        } catch (RemoteException e17) {
            iVar.g("RemoteException while launching purchase flow for sku " + stringExtra);
            m2.n("MicroMsg.IabHelper", e17, "", new Object[0]);
            eVar.a(new j(TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND, "Remote exception while starting purchase flow"), null);
        }
    }
}
