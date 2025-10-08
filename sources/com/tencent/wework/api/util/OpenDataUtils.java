package com.tencent.wework.api.util;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;

/* loaded from: classes11.dex */
public abstract class OpenDataUtils {
    public static long a(Context context, String str, String str2, Bundle bundle) {
        try {
            Uri uriBuild = new Uri.Builder().scheme("content").authority(str2 + ".wwapi").appendPath("bundle").appendQueryParameter("pakage", str).build();
            uriBuild.toString();
            ContentValues contentValues = new ContentValues();
            Parcel parcelObtain = Parcel.obtain();
            bundle.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            contentValues.put("data", bArrMarshall);
            return ContentUris.parseId(context.getContentResolver().insert(uriBuild, contentValues));
        } catch (Throwable th6) {
            th6.toString();
            return -1L;
        }
    }
}
