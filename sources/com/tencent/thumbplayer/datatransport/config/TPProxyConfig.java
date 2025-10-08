package com.tencent.thumbplayer.datatransport.config;

import android.text.TextUtils;
import com.tencent.thumbplayer.api.TPPlayerMgr;
import com.tencent.thumbplayer.config.TPPlayerConfig;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDLProxyInitParam;
import com.tencent.thumbplayer.datatransport.config.TPProxyServiceConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes14.dex */
public class TPProxyConfig {
    private static final int SERVICE_TYPE_DEFAULT = 0;
    private static final Map<Integer, TPProxyServiceConfig> mConfigs = new HashMap(1);
    private static volatile boolean mProxyEnable = true;
    private static int mDefaultServiceType = 0;

    private static void addServiceConfig(TPProxyServiceConfig tPProxyServiceConfig) {
        Map<Integer, TPProxyServiceConfig> map = mConfigs;
        synchronized (map) {
            map.put(Integer.valueOf(tPProxyServiceConfig.serviceType), tPProxyServiceConfig);
        }
    }

    public static int getDefaultServiceType() {
        return mDefaultServiceType;
    }

    public static TPProxyServiceConfig getProxyConfig(int i16) {
        TPProxyServiceConfig serviceConfig = getServiceConfig(i16);
        return serviceConfig == null ? new TPProxyServiceConfig() : TPProxyServiceConfig.Helper.clone(serviceConfig);
    }

    public static TPDLProxyInitParam getProxyInitParam(int i16) {
        TPProxyServiceConfig serviceConfig = getServiceConfig(i16);
        if (serviceConfig == null) {
            serviceConfig = getProxyConfig(mDefaultServiceType);
        }
        return new TPDLProxyInitParam(TPPlayerConfig.getPlatform(), TPPlayerConfig.getAppVersionName(TPPlayerMgr.getAppContext()), TPPlayerConfig.getGuid(), serviceConfig.cacheDir, serviceConfig.dataDir, TPProxyServiceConfig.Helper.jsonConfig(serviceConfig));
    }

    private static TPProxyServiceConfig getServiceConfig(int i16) {
        TPProxyServiceConfig tPProxyServiceConfig;
        Map<Integer, TPProxyServiceConfig> map = mConfigs;
        synchronized (map) {
            tPProxyServiceConfig = map.get(Integer.valueOf(i16));
        }
        return tPProxyServiceConfig;
    }

    public static boolean isProxyEnable() {
        return mProxyEnable;
    }

    public static void setDefaultServiceType(int i16) {
        mDefaultServiceType = i16;
        TPProxyServiceConfig tPProxyServiceConfig = new TPProxyServiceConfig();
        tPProxyServiceConfig.serviceType = mDefaultServiceType;
        setProxyConfig(tPProxyServiceConfig);
    }

    public static void setInitConfig(int i16, String str) {
        TPProxyServiceConfig serviceConfig = getServiceConfig(i16);
        if (serviceConfig == null || TextUtils.isEmpty(str)) {
            return;
        }
        serviceConfig.initConfig = str;
    }

    public static void setMaxUseMemoryMB(long j16) {
        Map<Integer, TPProxyServiceConfig> map = mConfigs;
        synchronized (map) {
            Iterator<TPProxyServiceConfig> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().maxUseMemoryMB = j16;
            }
        }
    }

    public static void setMaxUseStorageMB(long j16) {
        Map<Integer, TPProxyServiceConfig> map = mConfigs;
        synchronized (map) {
            Iterator<TPProxyServiceConfig> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().maxUseStorageMB = j16;
            }
        }
    }

    public static void setProxyConfig(int i16, String str, String str2) {
        TPProxyServiceConfig serviceConfig = getServiceConfig(i16);
        if (serviceConfig == null) {
            serviceConfig = new TPProxyServiceConfig();
        }
        serviceConfig.serviceType = i16;
        serviceConfig.cacheDir = str;
        serviceConfig.dataDir = str2;
        addServiceConfig(serviceConfig);
    }

    public static void setProxyEnable(boolean z16) {
        mProxyEnable = z16;
    }

    public static void setReportEnable(boolean z16) {
        Map<Integer, TPProxyServiceConfig> map = mConfigs;
        synchronized (map) {
            Iterator<TPProxyServiceConfig> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().reportEnable = z16;
            }
        }
    }

    public static void setVodCachedEnable(boolean z16) {
        Map<Integer, TPProxyServiceConfig> map = mConfigs;
        synchronized (map) {
            Iterator<TPProxyServiceConfig> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().vodCachedEnable = z16;
            }
        }
    }

    public static void setMaxUseMemoryMB(int i16, long j16) {
        TPProxyServiceConfig serviceConfig = getServiceConfig(i16);
        if (serviceConfig != null) {
            serviceConfig.maxUseMemoryMB = j16;
        }
    }

    public static void setMaxUseStorageMB(int i16, long j16) {
        TPProxyServiceConfig serviceConfig = getServiceConfig(i16);
        if (serviceConfig != null) {
            serviceConfig.maxUseStorageMB = j16;
        }
    }

    public static void setReportEnable(int i16, boolean z16) {
        TPProxyServiceConfig serviceConfig = getServiceConfig(i16);
        if (serviceConfig != null) {
            serviceConfig.reportEnable = z16;
        }
    }

    public static void setVodCachedEnable(int i16, boolean z16) {
        TPProxyServiceConfig serviceConfig = getServiceConfig(i16);
        if (serviceConfig != null) {
            serviceConfig.vodCachedEnable = z16;
        }
    }

    public static void setProxyConfig(TPProxyServiceConfig tPProxyServiceConfig) {
        if (getServiceConfig(tPProxyServiceConfig.serviceType) == null) {
            TPProxyServiceConfig tPProxyServiceConfigClone = TPProxyServiceConfig.Helper.clone(tPProxyServiceConfig);
            tPProxyServiceConfigClone.serviceType = tPProxyServiceConfig.serviceType;
            tPProxyServiceConfigClone.cacheDir = tPProxyServiceConfig.cacheDir;
            tPProxyServiceConfigClone.dataDir = tPProxyServiceConfig.dataDir;
            tPProxyServiceConfigClone.maxUseMemoryMB = tPProxyServiceConfig.maxUseMemoryMB;
            tPProxyServiceConfigClone.maxUseStorageMB = tPProxyServiceConfig.maxUseStorageMB;
            tPProxyServiceConfigClone.vodCachedEnable = tPProxyServiceConfig.vodCachedEnable;
            tPProxyServiceConfigClone.initConfig = tPProxyServiceConfig.initConfig;
            addServiceConfig(tPProxyServiceConfigClone);
        }
    }
}
