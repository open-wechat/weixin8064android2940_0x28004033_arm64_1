package a61;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.nfc.NfcAdapter;
import android.nfc.cardemulation.CardEmulation;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.hce.HCEService;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class g implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f1389a;

    public g(h hVar) {
        this.f1389a = hVar;
    }

    @Override // a61.i
    public final void onResult(int i16, String str) throws JSONException {
        new HashMap().put("errCode", Integer.valueOf(i16));
        h hVar = this.f1389a;
        if (i16 == 0) {
            Context context = hVar.f1391c;
            if (context instanceof Activity) {
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                hVar.f1390b = (Activity) context;
                ArrayList<String> arrayList = new ArrayList<>();
                try {
                    JSONObject jSONObject = hVar.f1393e;
                    kotlin.jvm.internal.o.d(jSONObject);
                    JSONArray jSONArray = jSONObject.getJSONArray("aidList");
                    int length = jSONArray.length();
                    m2.j("HceRegisterService", "mData: %s, aidList: %s, length: %d", String.valueOf(hVar.f1393e), jSONArray.toString(), Integer.valueOf(length));
                    for (int i17 = 0; i17 < length; i17++) {
                        String upperCase = jSONArray.get(i17).toString().toUpperCase(Locale.ROOT);
                        kotlin.jvm.internal.o.f(upperCase, "toUpperCase(...)");
                        arrayList.add(upperCase);
                    }
                    Activity activity = hVar.f1390b;
                    kotlin.jvm.internal.o.d(activity);
                    z51.a aVar = hVar.f1392d;
                    kotlin.jvm.internal.o.d(aVar);
                    List listA = hVar.a(activity, aVar);
                    m2.j("HceRegisterService", "checkAidCanRegister registeredAidList: " + listA + ", deltaAidList=" + arrayList, null);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listA) {
                        if (arrayList.contains((String) obj)) {
                            arrayList2.add(obj);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        m2.e("HceRegisterService", "aid register conflict, but liteapp use for payment first", null);
                    }
                    Intent intent = new Intent(hVar.f1390b, (Class<?>) HCEService.class);
                    JSONObject jSONObject2 = hVar.f1393e;
                    String strOptString = "";
                    if (jSONObject2 != null) {
                        strOptString = jSONObject2.optString("liteAppId", "");
                        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
                    }
                    intent.putExtra("key_appid", strOptString);
                    intent.putStringArrayListExtra("key_aid_list", arrayList);
                    intent.putExtra(WxaLiteAppInfo.KEY_LITE_APP, 1);
                    Activity activity2 = hVar.f1390b;
                    kotlin.jvm.internal.o.d(activity2);
                    activity2.startService(intent);
                    arrayList.addAll(listA);
                    NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(hVar.f1390b);
                    if (defaultAdapter == null) {
                        m2.e("HceRegisterService", "NfcAdapter is null when register aids", null);
                        z51.a aVar2 = hVar.f1392d;
                        if (aVar2 != null) {
                            aVar2.b(hVar.b("NfcAdapter is null when register aids"));
                        }
                    } else {
                        CardEmulation cardEmulation = CardEmulation.getInstance(defaultAdapter);
                        if (cardEmulation != null) {
                            try {
                                Activity activity3 = hVar.f1390b;
                                kotlin.jvm.internal.o.d(activity3);
                                ComponentName componentName = new ComponentName(activity3, (Class<?>) HCEService.class);
                                boolean zRegisterAidsForService = cardEmulation.registerAidsForService(componentName, "payment", arrayList);
                                m2.j("HceRegisterService", "register aids result: %b", Boolean.valueOf(zRegisterAidsForService));
                                if (zRegisterAidsForService) {
                                    List<String> aidsForService = cardEmulation.getAidsForService(componentName, "payment");
                                    if (aidsForService != null && aidsForService.size() > 0) {
                                        int size = aidsForService.size();
                                        for (int i18 = 0; i18 < size; i18++) {
                                            m2.e("HceRegisterService", "dynamicAIDList aid=" + aidsForService.get(i18), null);
                                        }
                                    }
                                    z51.a aVar3 = hVar.f1392d;
                                    if (aVar3 != null) {
                                        aVar3.b(k.e(hVar, null, 1, null));
                                    }
                                } else {
                                    z51.a aVar4 = hVar.f1392d;
                                    if (aVar4 != null) {
                                        aVar4.b(hVar.b("registerAidsForService result failed"));
                                    }
                                }
                            } catch (Exception e16) {
                                m2.n("HceRegisterService", e16, "HceRegisterService aid exception", new Object[0]);
                                z51.a aVar5 = hVar.f1392d;
                                if (aVar5 != null) {
                                    aVar5.b(hVar.b("registerAidsForService exception"));
                                }
                            }
                        }
                    }
                } catch (Exception unused) {
                    z51.a aVar6 = hVar.f1392d;
                    if (aVar6 != null) {
                        aVar6.b(hVar.c(13003, "failed: aid_list invalid"));
                    }
                }
            } else {
                z51.a aVar7 = hVar.f1392d;
                if (aVar7 != null) {
                    aVar7.b(hVar.b("fail: unknown error"));
                }
            }
        } else {
            z51.a aVar8 = hVar.f1392d;
            if (aVar8 != null) {
                aVar8.b(hVar.c(i16, "checkIsSupportHCE fail: " + str));
            }
        }
        hVar.f1392d = null;
        hVar.f1391c = null;
        hVar.f1390b = null;
        hVar.f1393e = null;
    }
}
