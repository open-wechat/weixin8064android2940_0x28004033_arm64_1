package com.tencent.mm.plugin.wallet_core.utils;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class f implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f170850a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f170851b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f170852c;

    public f(m mVar, List list, Map map, i iVar) {
        this.f170850a = list;
        this.f170851b = map;
        this.f170852c = iVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        Map map;
        Iterator it = this.f170850a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = this.f170851b;
            rf4.k kVar = null;
            if (!zHasNext) {
                break;
            }
            Bankcard bankcard = (Bankcard) it.next();
            String str = bankcard.field_bankcardType;
            if (uf4.b.f372635b == null) {
                uf4.b.d();
            }
            boolean z16 = true;
            if (!x8.K0((String) ((HashMap) uf4.b.f372635b).get(str))) {
                String str2 = (String) ((HashMap) uf4.b.f372635b).get(str);
                if (!x8.K0(str2)) {
                    rf4.k kVar2 = new rf4.k();
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        long jOptLong = jSONObject.optLong(AppMeasurement.Param.TIMESTAMP, 0L);
                        kVar2.f345049a = jSONObject.getString("logo2x_url");
                        kVar2.f345050b = jSONObject.getString("bg2x_url");
                        kVar2.f345051c = jSONObject.getString("wl2x_url");
                        if ((System.currentTimeMillis() / 1000) - jOptLong <= 7200) {
                            z16 = false;
                        }
                        kVar2.f345055g = z16;
                        kVar2.f345052d = uf4.b.a(kVar2.f345049a);
                        kVar2.f345056h = jSONObject.optString("bank_name_pinyin", "");
                        kVar = kVar2;
                    } catch (JSONException e16) {
                        m2.n("MicroMsg.WalletBankLogoStorage", e16, "", new Object[0]);
                    }
                }
            }
            map.put(bankcard.field_bankcardType, kVar);
        }
        i iVar = this.f170852c;
        if (iVar != null) {
            m2.j("WalletBankCardSelectUI", "get logo callback: %s", Integer.valueOf(map.size()));
            ((com.tencent.mm.plugin.wallet_core.ui.t0) iVar).f170587a.M6(map);
        }
        return null;
    }
}
