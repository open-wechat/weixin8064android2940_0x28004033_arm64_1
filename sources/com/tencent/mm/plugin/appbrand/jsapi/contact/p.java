package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.content.ContentResolver;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.telephony.PhoneNumberUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class p implements ue.k {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75876a;

    /* renamed from: b */
    public final /* synthetic */ int f75877b;

    /* renamed from: c */
    public final /* synthetic */ q f75878c;

    public p(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, q qVar) {
        this.f75876a = lVar;
        this.f75877b = i16;
        this.f75878c = qVar;
    }

    @Override // ue.k
    public final void onResult(int i16, Intent intent) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String strReplaceAll;
        StringBuilder sb6 = new StringBuilder("onActivityResult appId[");
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75876a;
        sb6.append(lVar.getAppId());
        sb6.append("], resultCode[");
        sb6.append(i16);
        sb6.append(']');
        String str = null;
        m2.j("Luggage.Common.JsApiChooseContactNew", sb6.toString(), null);
        boolean z16 = true;
        q qVar = this.f75878c;
        int i17 = this.f75877b;
        if (i16 != -1) {
            if (i16 == 0 || i16 == 1) {
                lVar.a(i17, qVar.o("fail cancel"));
                return;
            } else {
                lVar.a(i17, qVar.o("fail:system error"));
                return;
            }
        }
        Uri data = intent != null ? intent.getData() : null;
        if (data == null) {
            m2.e("Luggage.Common.JsApiChooseContactNew", "onActivityResult appId[" + lVar.getAppId() + "] NULL contactUri", null);
            return;
        }
        ContentResolver contentResolver = lVar.getF139119d().getContentResolver();
        if (contentResolver == null) {
            m2.e("Luggage.Common.JsApiChooseContactNew", "onActivityResult appId[" + lVar.getAppId() + "] NULL ContentResolver", null);
            lVar.a(i17, qVar.o("fail:internal error invalid android context"));
            return;
        }
        Cursor cursorQuery = contentResolver.query(data, new String[]{"data1"}, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(0);
                        if (string == null) {
                            strReplaceAll = null;
                        } else {
                            strReplaceAll = string.replaceAll("\\D", "");
                            if (strReplaceAll.startsWith("86")) {
                                strReplaceAll = strReplaceAll.substring(2);
                            }
                        }
                        if (!(strReplaceAll == null || strReplaceAll.length() == 0) && PhoneNumberUtils.isGlobalPhoneNumber(strReplaceAll)) {
                            break;
                        }
                    } while (cursorQuery.moveToNext());
                } else {
                    m2.e("Luggage.Common.JsApiChooseContactNew", "onActivityResult appId[" + lVar.getAppId() + "] cursor empty", null);
                }
                strReplaceAll = null;
                ai5.b.a(cursorQuery, null);
            } finally {
            }
        } else {
            strReplaceAll = null;
        }
        cursorQuery = contentResolver.query(data, new String[]{"display_name"}, null, null, null);
        if (cursorQuery != null) {
            try {
                String string2 = cursorQuery.moveToFirst() ? cursorQuery.getString(0) : "";
                ai5.b.a(cursorQuery, null);
                str = string2;
            } finally {
            }
        }
        String str2 = str == null ? "" : str;
        if (strReplaceAll != null && strReplaceAll.length() != 0) {
            z16 = false;
        }
        if (z16) {
            lVar.a(i17, qVar.o("fail"));
            return;
        }
        HashMap map = new HashMap();
        map.put("phoneNumber", strReplaceAll);
        map.put("displayName", str2);
        lVar.a(i17, qVar.r("ok", map));
    }
}
