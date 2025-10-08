package com.tencent.shadow.dynamic.host;

import android.os.ParcelFileDescriptor;
import com.tencent.shadow.core.common.Logger;
import com.tencent.shadow.core.common.LoggerFactory;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class HostOpenPathDelegate {
    private static final Logger logger = LoggerFactory.getLogger("WVA.HostOpenPathDelegate");
    private static final Map<String, ParcelFileDescriptor> mHostFds = new HashMap();

    public static void addHostOpenPath(String str, String str2) throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(new File(str2), 939524096);
            Map<String, ParcelFileDescriptor> map = mHostFds;
            if (map.containsKey(str)) {
                map.get(str).close();
            }
            map.put(str, parcelFileDescriptorOpen);
            logger.info("addHostOpenPath key:" + str + " path:" + str2);
        } catch (Exception e16) {
            logger.error("addHostOpenPath error", (Throwable) e16);
        }
    }

    public static Map<String, ParcelFileDescriptor> getHostOpenFdsMap() {
        return mHostFds;
    }
}
