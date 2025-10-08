package com.tencent.mm.plugin.nfc_open.model;

import android.content.Context;
import android.nfc.tech.IsoDep;
import android.nfc.tech.NfcA;
import android.os.Bundle;
import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ApduEngineFuncEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.o;
import gl.d4;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import qc3.a;
import qc3.c;

/* loaded from: classes9.dex */
public class ApduEngineFuncListener extends IListener<ApduEngineFuncEvent> {
    public ApduEngineFuncListener() {
        super(b0.f50648d);
        this.__eventId = 1620532420;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) throws JSONException {
        o oVar;
        String string;
        JSONObject jSONObject;
        ?? r26;
        String str;
        boolean z16;
        boolean z17;
        boolean zB;
        String[] strArr;
        ApduEngineFuncEvent apduEngineFuncEvent = (ApduEngineFuncEvent) iEvent;
        int i16 = 0;
        if (!(apduEngineFuncEvent instanceof ApduEngineFuncEvent) || (oVar = apduEngineFuncEvent.f51321g) == null) {
            return false;
        }
        int i17 = oVar.f213724a;
        Context context = oVar.f213725b;
        if (context == null) {
            context = a3.f181960a;
        }
        Bundle bundle = new Bundle();
        Object[] objArr = null;
        if (i17 != 4008) {
            o oVar2 = apduEngineFuncEvent.f51321g;
            switch (i17) {
                case 4001:
                    bundle.putInt("status", a.c().d(context));
                    break;
                case 4002:
                    int iA = a.c().a(context);
                    m2.j("MicroMsg.ApduEngineFuncListener", "NFC connect status: %d", Integer.valueOf(iA));
                    bundle.putInt("status", iA);
                    break;
                case WearableStatusCodes.DATA_ITEM_TOO_LARGE /* 4003 */:
                    String str2 = oVar2.f213726c;
                    if (!x8.K0(str2)) {
                        try {
                            oc3.a aVar = new oc3.a(str2);
                            a aVarC = a.c();
                            aVarC.getClass();
                            pc3.a aVar2 = new pc3.a(1, "def", aVar);
                            aVarC.b(aVar2);
                            bundle.putString("result", aVar2.f326537g.toString());
                            break;
                        } catch (Exception e16) {
                            m2.e("MicroMsg.ApduEngineFuncListener", "alex: execute nfc command exception", null);
                            m2.n("MicroMsg.ApduEngineFuncListener", e16, "", new Object[0]);
                            bundle.putString("result", null);
                            break;
                        }
                    } else {
                        m2.e("MicroMsg.ApduEngineFuncListener", "[NFC] transceive apdu is null", null);
                        break;
                    }
                case WearableStatusCodes.INVALID_TARGET_NODE /* 4004 */:
                    try {
                        str = oVar2.f213726c;
                        z16 = oVar2.f213727d;
                        z17 = oVar2.f213728e;
                    } catch (Exception e17) {
                        e = e17;
                        r26 = 0;
                    }
                    try {
                        if (x8.K0(str)) {
                            m2.e("MicroMsg.ApduEngineFuncListener", "[NFC] transceive apdu is null", null);
                        } else {
                            String[] strArrSplit = str.split("\\|");
                            ArrayList arrayList = new ArrayList();
                            int length = strArrSplit.length;
                            int i18 = 0;
                            while (i18 < length) {
                                String str3 = strArrSplit[i18];
                                if (x8.K0(str3)) {
                                    m2.s("MicroMsg.ApduEngineFuncListener", "[NFC] batch transceive apduStr is null", objArr);
                                    strArr = strArrSplit;
                                } else {
                                    String[] strArrSplit2 = str3.split(":");
                                    if (strArrSplit2 == null || strArrSplit2.length < 2) {
                                        strArr = strArrSplit;
                                        m2.s("MicroMsg.ApduEngineFuncListener", "[NFC] transceive apdu's size is wrong", null);
                                    } else {
                                        int iO = x8.O(strArrSplit2[i16], i16);
                                        strArr = strArrSplit;
                                        arrayList.add(new pc3.a(iO, String.valueOf(iO), new oc3.a(strArrSplit2[1])));
                                    }
                                }
                                i18++;
                                strArrSplit = strArr;
                                i16 = 0;
                                objArr = null;
                            }
                            a aVarC2 = a.c();
                            aVarC2.getClass();
                            Iterator it = arrayList.iterator();
                            while (it.hasNext() && (((zB = aVarC2.b((pc3.a) it.next())) || !z16) && (!zB || !z17))) {
                            }
                            StringBuilder sb6 = new StringBuilder();
                            Iterator it5 = arrayList.iterator();
                            while (it5.hasNext()) {
                                pc3.a aVar3 = (pc3.a) it5.next();
                                if (aVar3.f326537g == null) {
                                    bundle.putString("result", sb6.toString());
                                } else {
                                    sb6.append(aVar3.f326534d);
                                    sb6.append(":");
                                    sb6.append(aVar3.f326537g.toString());
                                    sb6.append("|");
                                }
                            }
                            bundle.putString("result", sb6.toString());
                        }
                    } catch (Exception e18) {
                        e = e18;
                        r26 = 0;
                        m2.e("MicroMsg.ApduEngineFuncListener", "alex: execute nfc command exception", r26);
                        m2.n("MicroMsg.ApduEngineFuncListener", e, "", new Object[0]);
                        bundle.putString("result", r26);
                        apduEngineFuncEvent.f51322h.f213799a = bundle;
                        return false;
                    }
                    break;
                case WearableStatusCodes.ASSET_UNAVAILABLE /* 4005 */:
                    bundle.putString(d4.COL_ID, rc3.a.a(a.c().f326539b));
                    break;
            }
        } else {
            a aVarC3 = a.c();
            if (aVarC3.f326538a == null) {
                m2.s("MicroMsg.ApduEngine", "lo-nfc-getInfo: tag null", null);
                string = null;
            } else {
                boolean z18 = x8.f182599a;
                System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                ((HashSet) aVarC3.f335526c).size();
                Iterator it6 = ((HashSet) aVarC3.f335526c).iterator();
                while (it6.hasNext()) {
                    String str4 = (String) it6.next();
                    try {
                        if (str4.equals(NfcA.class.getName())) {
                            jSONObject2.put(NfcA.class.getSimpleName(), c.c(aVarC3.f326538a));
                        } else if (str4.equals(IsoDep.class.getName())) {
                            IsoDep isoDep = IsoDep.get(aVarC3.f326538a);
                            if (isoDep == null) {
                                m2.s("MicroMsg.ApduEngineIsoDep", "lo-nfc-getInfoJsonObject: get IsoDep null", null);
                                jSONObject = null;
                            } else {
                                jSONObject = new JSONObject();
                                jSONObject.put("hiLayerResponse", rc3.a.a(isoDep.getHiLayerResponse()));
                                jSONObject.put("historicalBytes", rc3.a.a(isoDep.getHistoricalBytes()));
                            }
                            jSONObject2.put(IsoDep.class.getSimpleName(), jSONObject);
                        }
                    } catch (JSONException e19) {
                        m2.s("MicroMsg.ApduEngine", "lo-nfc-getInfo: exp:+" + e19.getLocalizedMessage(), null);
                        string = jSONObject2.toString();
                    }
                }
                System.currentTimeMillis();
                jSONObject2.toString();
                string = jSONObject2.toString();
            }
            bundle.putString("info", string);
        }
        apduEngineFuncEvent.f51322h.f213799a = bundle;
        return false;
    }
}
