package jx2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.gwallet.GWalletUI;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import kx2.i;

/* loaded from: classes11.dex */
public class g extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ GWalletUI f284483a;

    public g(GWalletUI gWalletUI) {
        this.f284483a = gWalletUI;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("com.tencent.mm.gwallet.ACTION_CONSUME_REQUEST".equals(intent.getAction())) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("tokens");
            boolean booleanExtra = intent.getBooleanExtra("IS_FAILED_CONSUME", false);
            GWalletUI gWalletUI = this.f284483a;
            if (stringArrayListExtra == null || stringArrayListExtra.size() == 0) {
                int i16 = GWalletUI.f133779f;
                gWalletUI.setResult(0, null);
                gWalletUI.finish();
            } else {
                i iVar = gWalletUI.f133780d;
                f fVar = new f(this, booleanExtra);
                iVar.getClass();
                ot4.d.b(new kx2.d(iVar, stringArrayListExtra, fVar, new q3()), "IabHelper_consumeAsync");
            }
        }
    }
}
