package org.chromium.support_lib_boundary;

import java.util.Set;

/* loaded from: classes6.dex */
public interface ServiceWorkerWebSettingsBoundaryInterface {
    boolean getAllowContentAccess();

    boolean getAllowFileAccess();

    boolean getBlockNetworkLoads();

    int getCacheMode();

    Set<String> getRequestedWithHeaderOriginAllowList();

    void setAllowContentAccess(boolean z16);

    void setAllowFileAccess(boolean z16);

    void setBlockNetworkLoads(boolean z16);

    void setCacheMode(int i16);

    void setRequestedWithHeaderOriginAllowList(Set<String> set);
}
