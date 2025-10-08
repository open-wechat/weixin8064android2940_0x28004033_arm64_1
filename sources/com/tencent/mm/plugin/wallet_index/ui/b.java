package com.tencent.mm.plugin.wallet_index.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONException;

/* loaded from: classes10.dex */
public class b extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ c f171099a;

    public b(c cVar) {
        this.f171099a = cVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        boolean zEquals = "com.tencent.mm.gwallet.ACTION_PAY_RESPONSE".equals(action);
        dg4.d dVar = null;
        c cVar = this.f171099a;
        if (zEquals) {
            dg4.c cVar2 = cVar.f171107e;
            f fVar = cVar.f171103a;
            cVar2.getClass();
            int intExtra = intent.getIntExtra("RESPONSE_CODE", 0);
            String stringExtra = intent.getStringExtra("INAPP_PURCHASE_DATA");
            String stringExtra2 = intent.getStringExtra("INAPP_DATA_SIGNATURE");
            if (intExtra == 0) {
                Objects.toString(intent.getExtras());
                if (stringExtra == null || stringExtra2 == null) {
                    cVar2.b("BUG: either purchaseData or dataSignature is null.");
                    eg4.f fVarA = eg4.f.a(5);
                    if (fVar != null) {
                        fVar.a(fVarA, null);
                    }
                } else {
                    try {
                        dg4.e eVar = new dg4.e("inapp", stringExtra, stringExtra2);
                        String str = eVar.f211211c;
                        if (fVar != null) {
                            fVar.a(eg4.f.a(0), eVar);
                        }
                        dVar = new dg4.d(str, eVar);
                    } catch (JSONException e16) {
                        cVar2.b("Failed to parse purchase data.");
                        m2.n("MicroMsg.IabResolver", e16, "", new Object[0]);
                        eg4.f fVarA2 = eg4.f.a(5);
                        if (fVar != null) {
                            fVar.a(fVarA2, null);
                        }
                    }
                }
            } else {
                cVar2.b("Purchase failed. Response: " + intExtra);
                eg4.f fVarA3 = eg4.f.a(intExtra);
                if (fVar != null) {
                    fVar.a(fVarA3, null);
                }
            }
            cVar.f171108f = dVar;
            return;
        }
        if ("com.tencent.mm.gwallet.ACTION_QUERY_RESPONSE".equals(action)) {
            boolean booleanExtra = intent.getBooleanExtra("is_direct", true);
            dg4.c cVar3 = cVar.f171107e;
            a aVar = new a(this, booleanExtra);
            cVar3.getClass();
            dg4.d dVar2 = new dg4.d();
            int iA = cVar3.a(intent);
            String.valueOf(iA);
            if (iA != 0) {
                aVar.a(eg4.f.a(iA), null);
                return;
            }
            if (!intent.hasExtra("INAPP_PURCHASE_ITEM_LIST") || !intent.hasExtra("INAPP_PURCHASE_DATA_LIST") || !intent.hasExtra("INAPP_DATA_SIGNATURE_LIST")) {
                cVar3.b("Bundle returned from getPurchases() doesn't contain required fields.");
                aVar.a(eg4.f.a(5), null);
                return;
            }
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("INAPP_PURCHASE_ITEM_LIST");
            ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("INAPP_PURCHASE_DATA_LIST");
            ArrayList<String> stringArrayListExtra3 = intent.getStringArrayListExtra("INAPP_DATA_SIGNATURE_LIST");
            for (int i16 = 0; i16 < stringArrayListExtra2.size(); i16++) {
                try {
                    String str2 = stringArrayListExtra2.get(i16);
                    String str3 = stringArrayListExtra3.get(i16);
                    stringArrayListExtra.get(i16);
                    dg4.e eVar2 = new dg4.e("inapp", str2, str3);
                    if (TextUtils.isEmpty(eVar2.f211213e)) {
                        m2.s("MicroMsg.IabResolver", "In-app billing warning: BUG: empty/null token!", null);
                    }
                    ((HashMap) dVar2.f211208a).put(eVar2.f211211c, eVar2);
                } catch (JSONException e17) {
                    m2.n("MicroMsg.IabResolver", e17, "", new Object[0]);
                    aVar.a(eg4.f.a(5), dVar2);
                    return;
                }
            }
            aVar.a(eg4.f.a(0), dVar2);
        }
    }
}
