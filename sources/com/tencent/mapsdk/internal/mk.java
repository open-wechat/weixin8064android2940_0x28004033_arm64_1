package com.tencent.mapsdk.internal;

import android.net.Uri;
import android.text.TextUtils;
import com.tencent.map.tools.Util;
import com.tencent.map.tools.net.NetMethod;
import com.tencent.map.tools.net.NetRequest;
import com.tencent.map.tools.net.processor.RequestProcessor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class mk implements RequestProcessor {

    /* renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f31860a = true;

    /* renamed from: b, reason: collision with root package name */
    private final String f31861b;

    /* renamed from: com.tencent.mapsdk.internal.mk$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31862a;

        static {
            int[] iArr = new int[NetMethod.values().length];
            f31862a = iArr;
            try {
                iArr[NetMethod.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31862a[NetMethod.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private mk(String str) {
        this.f31861b = str;
    }

    public static mk a(String str) {
        return new mk(str);
    }

    @Override // com.tencent.map.tools.net.processor.RequestProcessor
    public void onRequest(NetRequest netRequest) {
        byte[] bArr;
        String str = this.f31861b;
        if (netRequest == null || TextUtils.isEmpty(str)) {
            return;
        }
        Uri uri = Uri.parse(netRequest.url);
        HashMap map = new HashMap();
        int i16 = AnonymousClass1.f31862a[netRequest.mNetMethod.ordinal()];
        if (i16 == 1) {
            String query = uri.getQuery();
            if (!TextUtils.isEmpty(query)) {
                if (!f31860a && query == null) {
                    throw new AssertionError();
                }
                for (String str2 : query.split("&")) {
                    String[] strArrSplit = str2.split("=");
                    String strSubstring = str2.substring(strArrSplit[0].length() + 1);
                    strArrSplit[1] = strSubstring;
                    map.put(strArrSplit[0], strSubstring);
                }
            }
        } else if (i16 == 2 && ((bArr = netRequest.postData) == null || bArr.length > 0)) {
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr));
                JSONArray jSONArrayNames = jSONObject.names();
                for (int i17 = 0; i17 < jSONArrayNames.length(); i17++) {
                    String strOptString = jSONArrayNames.optString(i17);
                    map.put(strOptString, jSONObject.opt(strOptString));
                }
            } catch (JSONException unused) {
            }
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(uri.getPath());
        sb6.append("?");
        if (!map.isEmpty()) {
            ArrayList arrayList = new ArrayList(map.keySet());
            Collections.sort(arrayList);
            for (int i18 = 0; i18 < arrayList.size(); i18++) {
                String str3 = (String) arrayList.get(i18);
                Object obj = map.get(str3);
                if (obj != null) {
                    if (i18 == arrayList.size() - 1) {
                        sb6.append(str3);
                        sb6.append("=");
                        sb6.append(obj.toString());
                    } else {
                        sb6.append(str3);
                        sb6.append("=");
                        sb6.append(obj.toString());
                        sb6.append("&");
                    }
                }
            }
        }
        sb6.append(str);
        netRequest.url = uri.buildUpon().appendQueryParameter("sig", Util.getMD5String(sb6.toString())).build().toString();
    }

    private static void a(NetRequest netRequest, String str) {
        byte[] bArr;
        if (netRequest == null || TextUtils.isEmpty(str)) {
            return;
        }
        Uri uri = Uri.parse(netRequest.url);
        HashMap map = new HashMap();
        int i16 = AnonymousClass1.f31862a[netRequest.mNetMethod.ordinal()];
        if (i16 == 1) {
            String query = uri.getQuery();
            if (!TextUtils.isEmpty(query)) {
                if (!f31860a && query == null) {
                    throw new AssertionError();
                }
                for (String str2 : query.split("&")) {
                    String[] strArrSplit = str2.split("=");
                    String strSubstring = str2.substring(strArrSplit[0].length() + 1);
                    strArrSplit[1] = strSubstring;
                    map.put(strArrSplit[0], strSubstring);
                }
            }
        } else if (i16 == 2 && ((bArr = netRequest.postData) == null || bArr.length > 0)) {
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr));
                JSONArray jSONArrayNames = jSONObject.names();
                for (int i17 = 0; i17 < jSONArrayNames.length(); i17++) {
                    String strOptString = jSONArrayNames.optString(i17);
                    map.put(strOptString, jSONObject.opt(strOptString));
                }
            } catch (JSONException unused) {
            }
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(uri.getPath());
        sb6.append("?");
        if (!map.isEmpty()) {
            ArrayList arrayList = new ArrayList(map.keySet());
            Collections.sort(arrayList);
            for (int i18 = 0; i18 < arrayList.size(); i18++) {
                String str3 = (String) arrayList.get(i18);
                Object obj = map.get(str3);
                if (obj != null) {
                    if (i18 == arrayList.size() - 1) {
                        sb6.append(str3);
                        sb6.append("=");
                        sb6.append(obj.toString());
                    } else {
                        sb6.append(str3);
                        sb6.append("=");
                        sb6.append(obj.toString());
                        sb6.append("&");
                    }
                }
            }
        }
        sb6.append(str);
        netRequest.url = uri.buildUpon().appendQueryParameter("sig", Util.getMD5String(sb6.toString())).build().toString();
    }
}
