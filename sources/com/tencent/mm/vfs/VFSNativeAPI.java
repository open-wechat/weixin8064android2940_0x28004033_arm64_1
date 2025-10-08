package com.tencent.mm.vfs;

import android.os.ParcelFileDescriptor;
import com.tencent.stubs.logger.Log;
import java.io.IOException;

/* loaded from: classes8.dex */
final class VFSNativeAPI {
    private VFSNativeAPI() {
    }

    public static int openFd(String str, int i16) {
        String strConcat;
        if ((i16 & (-1604)) != 0) {
            throw new IllegalArgumentException("Flags unsupported: " + i16);
        }
        int i17 = i16 & 3;
        if (i17 == 0) {
            strConcat = "r";
        } else if (i17 == 1) {
            strConcat = "w";
        } else {
            if (i17 != 2) {
                throw new IllegalArgumentException("Invalid access mode: " + i16);
            }
            strConcat = "rw";
        }
        if ((i16 & 512) != 0) {
            strConcat = strConcat.concat("t");
        }
        if ((i16 & 1024) != 0) {
            strConcat = strConcat + "a";
        }
        ParcelFileDescriptor parcelFileDescriptorA = null;
        try {
            try {
                parcelFileDescriptorA = w6.A(z7.a(str), null, strConcat);
                if (parcelFileDescriptorA != null) {
                    return parcelFileDescriptorA.detachFd();
                }
            } catch (IOException e16) {
                Log.e("VFS.VFSNativeAPI", e16, "Failed to open file descriptor for file: " + str);
            }
            return -1;
        } finally {
            e8.c(parcelFileDescriptorA);
        }
    }
}
