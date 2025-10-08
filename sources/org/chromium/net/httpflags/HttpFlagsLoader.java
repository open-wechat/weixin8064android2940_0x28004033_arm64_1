package org.chromium.net.httpflags;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.chromium.base.Log;
import org.chromium.net.impl.CronetManifest;

/* loaded from: classes11.dex */
public final class HttpFlagsLoader {
    static final String FLAGS_FILE_DIR_NAME = "app_httpflags";
    static final String FLAGS_FILE_NAME = "flags.binarypb";
    static final String FLAGS_FILE_PROVIDER_INTENT_ACTION = "android.net.http.FLAGS_FILE_PROVIDER";
    private static final String TAG = "HttpFlagsLoader";

    private HttpFlagsLoader() {
    }

    private static File getFlagsFileFromProvider(Context context, ApplicationInfo applicationInfo) {
        return new File(new File(new File(applicationInfo.deviceProtectedDataDir), FLAGS_FILE_DIR_NAME), FLAGS_FILE_NAME);
    }

    private static ApplicationInfo getProviderApplicationInfo(Context context) {
        ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(new Intent(FLAGS_FILE_PROVIDER_INTENT_ACTION), 1048576);
        if (resolveInfoResolveService != null) {
            return resolveInfoResolveService.serviceInfo.applicationInfo;
        }
        Log.w(TAG, "Unable to resolve the HTTP flags file provider package. This is expected if the host system is not set up to provide HTTP flags.");
        return null;
    }

    public static Flags load(Context context) throws IOException {
        if (!CronetManifest.shouldReadHttpFlags(context)) {
            Log.d(TAG, "Not loading HTTP flags because they are disabled in the manifest", new Object[0]);
            return null;
        }
        try {
            ApplicationInfo providerApplicationInfo = getProviderApplicationInfo(context);
            if (providerApplicationInfo == null) {
                return null;
            }
            Log.d(TAG, "Found application exporting HTTP flags: %s", providerApplicationInfo.packageName);
            File flagsFileFromProvider = getFlagsFileFromProvider(context, providerApplicationInfo);
            Log.d(TAG, "HTTP flags file path: %s", flagsFileFromProvider.getAbsolutePath());
            Flags flagsLoadFlagsFile = loadFlagsFile(flagsFileFromProvider);
            if (flagsLoadFlagsFile == null) {
                return null;
            }
            Log.d(TAG, "Successfully loaded HTTP flags: %s", flagsLoadFlagsFile);
            return flagsLoadFlagsFile;
        } catch (RuntimeException e16) {
            Log.e(TAG, "Unable to load HTTP flags file", (Throwable) e16);
            return null;
        }
    }

    private static Flags loadFlagsFile(File file) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                Flags delimitedFrom = Flags.parseDelimitedFrom(fileInputStream);
                fileInputStream.close();
                return delimitedFrom;
            } catch (Throwable th6) {
                try {
                    fileInputStream.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
                throw th6;
            }
        } catch (FileNotFoundException unused) {
            Log.w(TAG, "HTTP flags file `%s` is missing. This is expected if HTTP flags functionality is currently disabled in the host system.", file.getPath());
            return null;
        } catch (IOException e16) {
            throw new RuntimeException("Unable to read HTTP flags file", e16);
        }
    }
}
