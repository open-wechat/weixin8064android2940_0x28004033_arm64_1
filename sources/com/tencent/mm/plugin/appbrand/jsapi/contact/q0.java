package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class q0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 414;
    public static final String NAME = "searchContacts";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        C(lVar, jSONObject, i16, false);
    }

    public final void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16, boolean z16) {
        Cursor cursorQuery;
        String strReplaceAll;
        Iterator it;
        boolean z17;
        int i17;
        int i18;
        boolean z18;
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiSearchContacts", "data is null, err", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiSearchContacts", "JsApiSearchContacts invoke", null);
        if (!z16) {
            if (u3.j.a(a3.f181960a, "android.permission.READ_CONTACTS") == 0) {
                z18 = true;
            } else {
                lVar.p(new p0(this, lVar, jSONObject, i16));
                z18 = false;
            }
            if (!z18) {
                m2.j("MicroMsg.JsApiSearchContacts", "check permission", null);
                return;
            }
        }
        String strOptString = jSONObject.optString("phoneNumber");
        if (strOptString.length() < 8) {
            m2.e("MicroMsg.JsApiSearchContacts", "phoneNumber is short", null);
            HashMap map = new HashMap();
            map.put("result", "");
            lVar.a(i16, r("ok", map));
            return;
        }
        Context context = a3.f181960a;
        LinkedList linkedList = new LinkedList();
        ContentResolver contentResolver = context.getContentResolver();
        try {
            cursorQuery = contentResolver.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, null, null, "sort_key_alt");
        } catch (Exception e16) {
            m2.n("MicroMsg.JsApiSearchContacts", e16, "", new Object[0]);
            m2.e("MicroMsg.JsApiSearchContacts", "exception in getMoblieOrderInfo(), [%s]", e16.getMessage());
            cursorQuery = contentResolver.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, null, null, null);
        }
        Cursor cursor = cursorQuery;
        try {
            if (cursor == null) {
                m2.e("MicroMsg.JsApiSearchContacts", "getMobileInfo: mobile is null", null);
            } else {
                try {
                    if (cursor.getCount() > 0 && cursor.moveToFirst()) {
                        do {
                            linkedList.add(new String[]{cursor.getString(cursor.getColumnIndex("contact_id")), cursor.getString(cursor.getColumnIndex("display_name")), cursor.getString(cursor.getColumnIndex("data1")), cursor.getString(cursor.getColumnIndex("raw_contact_id"))});
                        } while (cursor.moveToNext());
                    }
                } catch (Exception e17) {
                    m2.n("MicroMsg.JsApiSearchContacts", e17, "", new Object[0]);
                    m2.e("MicroMsg.JsApiSearchContacts", "exception in getMoblieOrderInfo()2, [%s]", e17.getMessage());
                }
            }
            JSONArray jSONArray = new JSONArray();
            if (!linkedList.isEmpty()) {
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    String[] strArr = (String[]) it5.next();
                    String str = strArr[2];
                    if (str == null) {
                        strReplaceAll = null;
                    } else {
                        strReplaceAll = str.replaceAll("\\D", "");
                        if (strReplaceAll.startsWith("86")) {
                            strReplaceAll = strReplaceAll.substring(2);
                        }
                    }
                    String str2 = strArr[1];
                    boolean z19 = x8.f182599a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (x8.K0(strReplaceAll)) {
                        it = it5;
                    } else {
                        if (x8.K0(strOptString) || x8.K0(strReplaceAll)) {
                            it = it5;
                            m2.e("MicroMsg.JsApiSearchContacts", "phoneNumber or targetPhoneNumber is null, return false", null);
                            z17 = false;
                        } else {
                            int length = strOptString.length();
                            int length2 = strReplaceAll.length();
                            if (length >= 8 && length <= length2) {
                                int i19 = 0;
                                int i26 = 0;
                                while (true) {
                                    if (i19 >= length) {
                                        it = it5;
                                        i17 = 3;
                                        i18 = i26;
                                        break;
                                    }
                                    it = it5;
                                    if (strOptString.charAt(i19) != strReplaceAll.charAt(i19)) {
                                        i18 = i26 + 1;
                                        i17 = 3;
                                        if (i18 > 3) {
                                            break;
                                        } else {
                                            i26 = i18;
                                        }
                                    }
                                    i19++;
                                    it5 = it;
                                }
                                z17 = i18 <= i17;
                            } else {
                                it = it5;
                                z17 = false;
                            }
                        }
                        if (z17) {
                            try {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("phoneNumber", strReplaceAll);
                                jSONObject2.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str2);
                                jSONArray.put(jSONObject2);
                            } catch (JSONException e18) {
                                m2.n("MicroMsg.JsApiSearchContacts", e18, "", new Object[0]);
                            }
                        }
                    }
                    it5 = it;
                }
            }
            jSONArray.toString();
            HashMap map2 = new HashMap();
            map2.put("result", jSONArray);
            lVar.a(i16, r("ok", map2));
        } finally {
            cursor.close();
        }
    }
}
