package com.tencent.mm.plugin.wepkg.utils;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class a {
    public static String a(Object... objArr) {
        StringBuilder sb6 = new StringBuilder();
        int length = objArr.length - 1;
        for (int i16 = 0; i16 < length; i16++) {
            sb6.append(String.valueOf(objArr[i16]));
            sb6.append(',');
        }
        sb6.append(String.valueOf(objArr[length]));
        return sb6.toString();
    }

    public static void b(String str, int i16, String str2, long j16) {
        dm4.a aVarX0 = dm4.b.G0().x0(str);
        if (aVarX0 != null) {
            String strA = a(str, aVarX0.field_version, 0, Integer.valueOf(i16), 0, 0, str2, "", aVarX0.field_oldVersion, 4, Long.valueOf(j16), Integer.valueOf(aVarX0.field_pkgSize));
            td0.a aVarA = td0.a.a();
            td0.b bVar = new td0.b(14229, strA);
            ((com.tencent.mm.game.report.c) aVarA).getClass();
            com.tencent.mm.game.report.k.a(bVar);
        }
    }

    public static void c(String str, String str2, String str3, String str4, long j16, long j17, String str5) {
        try {
            if (x8.K0(str5)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(DownloadInfo.NETTYPE, w4.c(a3.f181960a));
                str5 = URLEncoder.encode(jSONObject.toString(), rv.f32703b);
            } else {
                JSONObject jSONObject2 = new JSONObject(URLDecoder.decode(str5, rv.f32703b));
                jSONObject2.put(DownloadInfo.NETTYPE, w4.c(a3.f181960a));
                str5 = URLEncoder.encode(jSONObject2.toString(), rv.f32703b);
            }
            if (!x8.K0(str2)) {
                str2 = URLEncoder.encode(str2, rv.f32703b);
            }
        } catch (Exception unused) {
        }
        g0.INSTANCE.c(13980, str, str2, str3, str4, Long.valueOf(j16), str5, Long.valueOf(j17));
    }

    public static String d(int i16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("subCode", i16);
            return URLEncoder.encode(jSONObject.toString(), rv.f32703b);
        } catch (UnsupportedEncodingException | JSONException unused) {
            return null;
        }
    }
}
