package com.tencent.mm.plugin.gwallet;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Objects;
import jx2.g;
import jx2.h;
import kx2.f;
import kx2.i;
import kx2.j;
import ot4.d;

/* loaded from: classes11.dex */
public class GWalletUI extends HellActivity {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f133779f = 0;

    /* renamed from: d, reason: collision with root package name */
    public i f133780d = null;

    /* renamed from: e, reason: collision with root package name */
    public final BroadcastReceiver f133781e = new g(this);

    public void B6(boolean z16) {
        i iVar = this.f133780d;
        h hVar = new h(this, z16);
        iVar.getClass();
        q3 q3Var = new q3();
        iVar.c("queryInventory");
        d.b(new f(iVar, "inapp", q3Var, hVar), "IabHelper_queryInventoryAsync");
    }

    @Override // android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        int iLongValue;
        i iVar = this.f133780d;
        if (i16 != iVar.f294487e) {
            return;
        }
        iVar.c("handleActivityResult");
        if (intent == null) {
            iVar.g("Null data in IAB activity result.");
            j jVar = new j(TXLivePluginDef.ErrorCode.CODE_PARAMTYPEERROR, "Null data in IAB result");
            kx2.h hVar = iVar.f294488f;
            if (hVar != null) {
                hVar.a(jVar, null);
                return;
            }
            return;
        }
        Object obj = intent.getExtras().get("RESPONSE_CODE");
        if (obj == null) {
            iVar.g("Intent with no response code, assuming OK (known issue)");
            iLongValue = 0;
        } else if (obj instanceof Integer) {
            iLongValue = ((Integer) obj).intValue();
        } else {
            if (!(obj instanceof Long)) {
                iVar.g("Unexpected type for intent response code.");
                iVar.g(obj.getClass().getName());
                throw new RuntimeException("Unexpected type for intent response code: ".concat(obj.getClass().getName()));
            }
            iLongValue = (int) ((Long) obj).longValue();
        }
        intent.getStringExtra("INAPP_PURCHASE_DATA");
        intent.getStringExtra("INAPP_DATA_SIGNATURE");
        Objects.toString(intent.getExtras());
        j jVar2 = new j(iLongValue, "Null data in IAB result");
        kx2.h hVar2 = iVar.f294488f;
        if (hVar2 != null) {
            hVar2.a(jVar2, intent);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        i iVar = new i(this);
        this.f133780d = iVar;
        iVar.h(new jx2.d(this));
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        i iVar = this.f133780d;
        if (iVar != null) {
            iVar.d();
        }
        this.f133780d = null;
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        if ("com.tencent.mm.gwallet.ACTION_QUERY_REQUEST".equals(intent.getAction())) {
            B6(intent.getBooleanExtra("is_direct", true));
        }
        super.onNewIntent(intent);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.tencent.mm.gwallet.ACTION_CONSUME_REQUEST");
        boolean zA = eo.h.a(33);
        BroadcastReceiver broadcastReceiver = this.f133781e;
        if (zA) {
            registerReceiver(broadcastReceiver, intentFilter);
        } else {
            registerReceiver(broadcastReceiver, intentFilter, 2);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        unregisterReceiver(this.f133781e);
    }
}
