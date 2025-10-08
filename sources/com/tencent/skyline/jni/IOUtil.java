package com.tencent.skyline.jni;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;

/* loaded from: classes6.dex */
public final class IOUtil {
    private static final String TAG = "IOUtil";

    private IOUtil() {
    }

    public static String convertStreamToString(InputStream inputStream) throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        char[] cArr = new char[16384];
        StringWriter stringWriter = new StringWriter();
        while (true) {
            try {
                try {
                    int i16 = inputStreamReader.read(cArr);
                    if (-1 == i16) {
                        qualityClose(inputStreamReader);
                        qualityClose(inputStream);
                        return stringWriter.toString();
                    }
                    stringWriter.write(cArr, 0, i16);
                } catch (Exception e16) {
                    String.format("convertStreamToString: read, %s", e16.getMessage());
                    qualityClose(inputStreamReader);
                    qualityClose(inputStream);
                    return "";
                }
            } catch (Throwable th6) {
                qualityClose(inputStreamReader);
                qualityClose(inputStream);
                throw th6;
            }
        }
    }

    public static String getAssetAsString(Context context, String str) throws IOException {
        InputStream inputStreamOpen;
        try {
            inputStreamOpen = context.getAssets().open(str);
        } catch (Exception e16) {
            String.format("openRead file( %s ) failed, exp = %s", str, e16);
            inputStreamOpen = null;
        }
        return inputStreamOpen == null ? "" : convertStreamToString(inputStreamOpen);
    }

    public static void qualityClose(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
