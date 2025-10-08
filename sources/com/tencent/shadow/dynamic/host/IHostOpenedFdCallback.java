package com.tencent.shadow.dynamic.host;

import android.os.ParcelFileDescriptor;
import java.util.Map;

/* loaded from: classes6.dex */
public interface IHostOpenedFdCallback {
    void handleFds(Map<String, ParcelFileDescriptor> map);
}
