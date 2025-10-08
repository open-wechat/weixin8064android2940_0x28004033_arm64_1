package org.chromium.base.memory;

import android.os.Debug;
import java.io.IOException;
import org.chromium.base.Log;

/* loaded from: classes8.dex */
public final class JavaHeapDumpGenerator {
    private static final String TAG = "JavaHprofGenerator";

    private JavaHeapDumpGenerator() {
    }

    public static boolean generateHprof(String str) throws IOException {
        try {
            Debug.dumpHprofData(str);
            return true;
        } catch (IOException e16) {
            Log.i(TAG, "Error writing to file " + str + ". Error: " + e16.getMessage());
            return false;
        }
    }
}
