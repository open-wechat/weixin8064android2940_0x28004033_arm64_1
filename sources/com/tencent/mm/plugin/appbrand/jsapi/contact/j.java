package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Parcelable;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class j extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 226;
    public static final String NAME = "addPhoneContact";

    public static void C(j jVar, Intent intent, c cVar, Activity activity, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        Bitmap bitmapCreateScaledBitmap;
        jVar.getClass();
        intent.setFlags(268435456);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        b bVar = cVar.f75790a;
        StringBuilder sb6 = new StringBuilder();
        String str = bVar.f75787a;
        boolean zA0 = x8.A0(str);
        String str2 = bVar.f75788b;
        String str3 = bVar.f75789c;
        if (zA0 || x8.A0(str2) || x8.A0(str3)) {
            if (str3.trim().length() > 0) {
                sb6.append(str3);
            }
            if (str2.trim().length() > 0) {
                sb6.append(str2);
            }
            if (str.trim().length() > 0) {
                sb6.append(str);
            }
        } else {
            if (str.trim().length() > 0) {
                sb6.append(str);
            }
            if (str2.trim().length() > 0) {
                sb6.append(" ");
                sb6.append(str2);
            }
            if (str3.trim().length() > 0) {
                sb6.append(" ");
                sb6.append(str3);
            }
        }
        String string = sb6.toString();
        if (x8.K0(string)) {
            m2.e("MicroMsg.JsApiAddPhoneContact", "no contact user name", null);
        } else {
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, string);
        }
        if (!x8.K0(cVar.f75791b)) {
            String str4 = cVar.f75791b;
            ContentValues contentValues = new ContentValues();
            contentValues.put("mimetype", "vnd.android.cursor.item/nickname");
            contentValues.put("data1", str4);
            contentValues.put("data2", (Integer) 1);
            arrayList.add(contentValues);
        }
        if (!x8.K0(cVar.f75802m)) {
            String str5 = cVar.f75802m;
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("mimetype", "vnd.android.cursor.item/note");
            contentValues2.put("data1", str5);
            arrayList.add(contentValues2);
        }
        if (!x8.K0(cVar.f75804o) || !x8.K0(cVar.f75801l)) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("mimetype", "vnd.android.cursor.item/organization");
            if (!x8.K0(cVar.f75804o)) {
                contentValues3.put("data1", cVar.f75804o);
            }
            if (!x8.K0(cVar.f75801l)) {
                contentValues3.put("data4", cVar.f75801l);
            }
            contentValues3.put("data2", (Integer) 1);
            arrayList.add(contentValues3);
        }
        if (!x8.K0(cVar.f75803n)) {
            String str6 = cVar.f75803n;
            ContentValues contentValues4 = new ContentValues();
            contentValues4.put("mimetype", "vnd.android.cursor.item/website");
            contentValues4.put("data1", str6);
            contentValues4.put("data2", (Integer) 1);
            arrayList.add(contentValues4);
        }
        if (!x8.K0(cVar.f75800k)) {
            intent.putExtra(Scopes.EMAIL, cVar.f75800k);
        }
        if (!x8.K0(cVar.f75796g)) {
            jVar.E(arrayList, cVar.f75796g, 2);
        }
        if (!x8.K0(cVar.f75797h)) {
            jVar.E(arrayList, cVar.f75797h, 1);
        }
        if (!x8.K0(cVar.f75799j)) {
            jVar.E(arrayList, cVar.f75799j, 3);
        }
        if (!x8.K0(cVar.f75798i)) {
            jVar.E(arrayList, cVar.f75798i, 10);
        }
        if (!x8.K0(cVar.f75806q)) {
            jVar.E(arrayList, cVar.f75806q, 5);
        }
        if (!x8.K0(cVar.f75805p)) {
            jVar.E(arrayList, cVar.f75805p, 4);
        }
        jVar.D(arrayList, cVar.f75795f, 3);
        jVar.D(arrayList, cVar.f75794e, 2);
        jVar.D(arrayList, cVar.f75793d, 1);
        if (!x8.K0(cVar.f75807r)) {
            String str7 = cVar.f75807r;
            String string2 = activity.getString(R.string.l89);
            ContentValues contentValues5 = new ContentValues();
            contentValues5.put("mimetype", "vnd.android.cursor.item/im");
            contentValues5.put("data1", str7);
            contentValues5.put("data5", (Integer) (-1));
            contentValues5.put("data6", string2);
            arrayList.add(contentValues5);
        }
        r6 absoluteFile = lVar.getFileSystem().getAbsoluteFile(cVar.f75792c);
        if (absoluteFile != null && absoluteFile.m()) {
            try {
                Bitmap bitmapC = com.tencent.mm.graphics.e.c(absoluteFile.o());
                if (bitmapC != null) {
                    if (bitmapC.getByteCount() > 819200) {
                        while (true) {
                            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapC, bitmapC.getWidth() / 2, bitmapC.getHeight() / 2, false);
                            try {
                                bitmapC.recycle();
                            } catch (Throwable unused) {
                            }
                            if (bitmapCreateScaledBitmap == null || bitmapCreateScaledBitmap.getByteCount() <= 819200) {
                                break;
                            } else {
                                bitmapC = bitmapCreateScaledBitmap;
                            }
                        }
                        bitmapC = bitmapCreateScaledBitmap;
                    }
                    if (bitmapC != null) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        bitmapC.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        ContentValues contentValues6 = new ContentValues();
                        contentValues6.put("mimetype", "vnd.android.cursor.item/photo");
                        contentValues6.put("data15", byteArray);
                        arrayList.add(contentValues6);
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th6) {
                            m2.n("MicroMsg.JsApiAddPhoneContact", th6, "processContactIntent, close avatar stream", new Object[0]);
                        }
                        try {
                            bitmapC.recycle();
                        } catch (Throwable unused2) {
                        }
                    }
                }
            } catch (OutOfMemoryError unused3) {
                m2.e("MicroMsg.JsApiAddPhoneContact", "processContactIntent, put avatar bitmap oom, file=%s", absoluteFile);
            }
        }
        intent.putParcelableArrayListExtra("data", arrayList);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (jSONObject == null) {
            lVar.a(i16, o("fail:data is null"));
            m2.e("MicroMsg.JsApiAddPhoneContact", "data is null", null);
            return;
        }
        if (x8.K0(jSONObject.optString("firstName"))) {
            lVar.a(i16, o("fail:firstName is null"));
            m2.e("MicroMsg.JsApiAddPhoneContact", "firstName is null", null);
            return;
        }
        Context context = lVar.getContext();
        if (context == null || !(context instanceof Activity)) {
            lVar.a(i16, o("fail"));
            m2.e("MicroMsg.JsApiAddPhoneContact", "activity is null, invoke fail!", null);
            return;
        }
        c cVar = new c();
        cVar.f75792c = jSONObject.optString("photoFilePath");
        cVar.f75791b = jSONObject.optString("nickName");
        cVar.f75790a = new b(jSONObject.optString("firstName"), jSONObject.optString("middleName"), jSONObject.optString("lastName"));
        cVar.f75802m = jSONObject.optString("remark");
        cVar.f75796g = jSONObject.optString("mobilePhoneNumber");
        cVar.f75807r = jSONObject.optString("weChatNumber");
        cVar.f75795f = F(jSONObject, "address");
        cVar.f75804o = jSONObject.optString("organization");
        cVar.f75801l = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        cVar.f75805p = jSONObject.optString("workFaxNumber");
        cVar.f75799j = jSONObject.optString("workPhoneNumber");
        cVar.f75798i = jSONObject.optString("hostNumber");
        cVar.f75800k = jSONObject.optString(Scopes.EMAIL);
        cVar.f75803n = jSONObject.optString("url");
        cVar.f75794e = F(jSONObject, "workAddress");
        cVar.f75806q = jSONObject.optString("homeFaxNumber");
        cVar.f75797h = jSONObject.optString("homePhoneNumber");
        cVar.f75793d = F(jSONObject, "homeAddress");
        lVar.p(new d(this, context, cVar, lVar, i16));
    }

    public final void D(ArrayList arrayList, a aVar, int i16) {
        if (aVar == null || aVar.a().length() <= 0) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("mimetype", "vnd.android.cursor.item/postal-address_v2");
        contentValues.put("data1", aVar.a());
        contentValues.put("data9", aVar.f75781e);
        contentValues.put("data2", Integer.valueOf(i16));
        arrayList.add(contentValues);
    }

    public final void E(ArrayList arrayList, String str, int i16) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
        contentValues.put("data1", str);
        contentValues.put("data2", Integer.valueOf(i16));
        arrayList.add(contentValues);
    }

    public final a F(JSONObject jSONObject, String str) {
        return new a(jSONObject.optString(str + "Country"), jSONObject.optString(str + "State"), jSONObject.optString(str + "City"), jSONObject.optString(str + "Street"), jSONObject.optString(str + "PostalCode"));
    }
}
