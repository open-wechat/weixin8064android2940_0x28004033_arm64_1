package com.tencent.mm.opensdk.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class d {
    public static Context D;

    public static class a {
        public static ThreadPoolExecutor E;

        static {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 9, 30L, TimeUnit.SECONDS, new LinkedBlockingDeque());
            E = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        }
    }

    private static int a(ContentResolver contentResolver, Uri uri) throws IOException {
        Log.i("MicroMsg.SDK.Util", "getFileSize with content url");
        if (contentResolver == null || uri == null) {
            Log.w("MicroMsg.SDK.Util", "getFileSize fail, resolver or uri is null");
            return 0;
        }
        InputStream inputStream = null;
        try {
            try {
                InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e16) {
                            Log.e("MicroMsg.SDK.Util", "getFileSize exception: " + e16.getMessage());
                        }
                    }
                    return 0;
                }
                int iAvailable = inputStreamOpenInputStream.available();
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e17) {
                    Log.e("MicroMsg.SDK.Util", "getFileSize exception: " + e17.getMessage());
                }
                return iAvailable;
            } catch (Exception e18) {
                Log.w("MicroMsg.SDK.Util", "getFileSize fail, " + e18.getMessage());
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e19) {
                        Log.e("MicroMsg.SDK.Util", "getFileSize exception: " + e19.getMessage());
                    }
                }
                return 0;
            }
        } catch (Throwable th6) {
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException e26) {
                    Log.e("MicroMsg.SDK.Util", "getFileSize exception: " + e26.getMessage());
                }
            }
            throw th6;
        }
    }

    public static ThreadPoolExecutor b() {
        return a.E;
    }

    public static int c(String str) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    return Integer.parseInt(str);
                }
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public static int getFileSize(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        File file = new File(str);
        if (file.exists()) {
            return (int) file.length();
        }
        if (D != null && str.startsWith("content")) {
            try {
                return a(D.getContentResolver(), Uri.parse(str));
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public static boolean a(int i16) {
        return i16 == 36 || i16 == 46;
    }

    public static boolean b(int i16) {
        return i16 == 101;
    }

    public static boolean b(String str) {
        return str == null || str.length() <= 0;
    }
}
