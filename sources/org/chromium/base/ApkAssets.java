package org.chromium.base;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.text.TextUtils;
import java.io.IOException;
import org.chromium.base.annotations.JNINamespace;

@JNINamespace("base::android")
/* loaded from: classes8.dex */
public class ApkAssets {
    private static final String TAG = "ApkAssets";
    private static String sLastError;

    public static long[] open(String str, String str2) throws IOException {
        AssetFileDescriptor assetFileDescriptorOpenNonAssetFd = null;
        sLastError = null;
        try {
            try {
                Context applicationContext = ContextUtils.getApplicationContext();
                if (!TextUtils.isEmpty(str2) && BundleUtils.isIsolatedSplitInstalled(str2)) {
                    applicationContext = BundleUtils.createIsolatedSplitContext(applicationContext, str2);
                }
                assetFileDescriptorOpenNonAssetFd = applicationContext.getAssets().openNonAssetFd(str);
                long[] jArr = {assetFileDescriptorOpenNonAssetFd.getParcelFileDescriptor().detachFd(), assetFileDescriptorOpenNonAssetFd.getStartOffset(), assetFileDescriptorOpenNonAssetFd.getLength()};
                try {
                    assetFileDescriptorOpenNonAssetFd.close();
                } catch (IOException e16) {
                    Log.e(TAG, "Unable to close AssetFileDescriptor", (Throwable) e16);
                }
                return jArr;
            } catch (IOException e17) {
                sLastError = "Error while loading asset " + str + " from " + str2 + ": " + e17;
                if (!e17.getMessage().equals("") && !e17.getMessage().equals(str)) {
                    Log.e(TAG, sLastError);
                }
                long[] jArr2 = {-1, -1, -1};
                if (assetFileDescriptorOpenNonAssetFd != null) {
                    try {
                        assetFileDescriptorOpenNonAssetFd.close();
                    } catch (IOException e18) {
                        Log.e(TAG, "Unable to close AssetFileDescriptor", (Throwable) e18);
                    }
                }
                return jArr2;
            }
        } catch (Throwable th6) {
            if (assetFileDescriptorOpenNonAssetFd != null) {
                try {
                    assetFileDescriptorOpenNonAssetFd.close();
                } catch (IOException e19) {
                    Log.e(TAG, "Unable to close AssetFileDescriptor", (Throwable) e19);
                }
            }
            throw th6;
        }
    }

    private static String takeLastErrorString() {
        String str = sLastError;
        sLastError = null;
        return str;
    }
}
