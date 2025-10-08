package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import java.io.OutputStream;

/* loaded from: classes6.dex */
public abstract class y6 {
    public static OutputStream a(Context context, String str) {
        OutputStream outputStream;
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        m2.j("MicroMsg.ScopedStorageUtil", "#getFileOutputStream: " + str, null);
        if (uri == null || !h7.a(context)) {
            outputStream = null;
        } else {
            try {
                OutputStream[] outputStreamArr = {null};
                f7.d(context, str, uri, new a7(outputStreamArr));
                outputStream = outputStreamArr[0];
            } catch (Exception e16) {
                m2.s("MicroMsg.ScopedStorageUtil", "getMediaStoreOutputStream fail: " + e16.getMessage(), null);
            }
        }
        if (outputStream != null) {
            return outputStream;
        }
        try {
            return com.tencent.mm.vfs.w6.L(str, false);
        } catch (Exception e17) {
            m2.s("MicroMsg.ScopedStorageUtil", "getFileOutputStream fail: " + e17.getMessage(), null);
            return outputStream;
        }
    }

    public static void b(Context context, String str, c7 c7Var) {
        f7.d(context, str, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new w6(c7Var, str, context));
    }

    public static boolean c(Context context, String str, String str2, Uri uri, c7 c7Var) {
        boolean z16;
        boolean[] zArr;
        m2.j("MicroMsg.ScopedStorageUtil", "#saveImage: " + str + " >> " + str2, null);
        if (!com.tencent.mm.vfs.w6.k(str)) {
            m2.s("MicroMsg.ScopedStorageUtil", "src file not exist!", null);
            return false;
        }
        if (uri == null || !h7.a(context)) {
            z16 = false;
        } else {
            try {
                m2.j("MicroMsg.ScopedStorageUtil", "Try save with MediaStore", null);
                zArr = new boolean[]{false};
            } catch (Exception e16) {
                m2.s("MicroMsg.ScopedStorageUtil", "saveWithMediaStore fail: " + e16.getMessage(), null);
            }
            if (com.tencent.mm.vfs.w6.k(str)) {
                f7.d(context, str2, uri, new b7(str, zArr, c7Var));
                z16 = zArr[0];
            } else {
                m2.s("MicroMsg.ScopedStorageUtil", "src file not exist!", null);
                z16 = false;
            }
        }
        if (z16) {
            return z16;
        }
        try {
            m2.j("MicroMsg.ScopedStorageUtil", "Try save with BIO", null);
            return com.tencent.mm.vfs.w6.d(str, str2, false) < 0 ? z16 : true;
        } catch (Exception e17) {
            m2.s("MicroMsg.ScopedStorageUtil", "saveWithBio fail: " + e17.getMessage(), null);
            return z16;
        }
    }
}
