package com.google.android.gms.common.util;

import android.content.res.AssetManager;
import android.content.res.Resources;
import android.database.CharArrayBuffer;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: classes10.dex */
public final class DataUtils {
    public static void copyStringToBuffer(String str, CharArrayBuffer charArrayBuffer) {
        if (TextUtils.isEmpty(str)) {
            charArrayBuffer.sizeCopied = 0;
        } else {
            char[] cArr = charArrayBuffer.data;
            if (cArr == null || cArr.length < str.length()) {
                charArrayBuffer.data = str.toCharArray();
            } else {
                str.getChars(0, str.length(), charArrayBuffer.data, 0);
            }
        }
        charArrayBuffer.sizeCopied = str.length();
    }

    public static byte[] loadImageBytes(AssetManager assetManager, String str) {
        try {
            return IOUtils.readInputStreamFully(assetManager.open(str));
        } catch (IOException e16) {
            throw new RuntimeException(e16);
        }
    }

    public static byte[] loadImageBytes(Resources resources, int i16) {
        try {
            return IOUtils.readInputStreamFully(resources.openRawResource(i16));
        } catch (IOException e16) {
            throw new RuntimeException(e16);
        }
    }

    public static byte[] loadImageBytes(Bitmap bitmap) {
        return loadImageBytes(bitmap, 100);
    }

    public static byte[] loadImageBytes(Bitmap bitmap, int i16) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, i16, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] loadImageBytes(BitmapDrawable bitmapDrawable) {
        return loadImageBytes(bitmapDrawable.getBitmap());
    }
}
