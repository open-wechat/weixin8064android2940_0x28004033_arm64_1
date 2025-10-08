package com.tencent.thumbplayer.datatransport.config;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class TPProxyServiceConfig {
    public String cacheDir;
    public String dataDir;
    public String initConfig;
    public long maxUseMemoryMB;
    public long maxUseStorageMB;
    public int serviceType;
    public boolean vodCachedEnable = false;
    public boolean reportEnable = true;

    public static final class Helper {
        public static String bufferTimeSecJsonConfig(long j16) throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("VodEmergencyTimeMax", j16);
                jSONObject.put("VodSafePlayTimeMax", j16);
                jSONObject.put("FileVodEmergencyTimeMax", j16);
                jSONObject.put("FileVodSafePlayTimeMax", j16);
                return jSONObject.toString();
            } catch (JSONException unused) {
                return "";
            }
        }

        public static TPProxyServiceConfig clone(TPProxyServiceConfig tPProxyServiceConfig) {
            TPProxyServiceConfig tPProxyServiceConfig2 = new TPProxyServiceConfig();
            tPProxyServiceConfig2.serviceType = tPProxyServiceConfig.serviceType;
            tPProxyServiceConfig2.cacheDir = tPProxyServiceConfig.cacheDir;
            tPProxyServiceConfig2.dataDir = tPProxyServiceConfig.dataDir;
            tPProxyServiceConfig2.maxUseMemoryMB = tPProxyServiceConfig.maxUseMemoryMB;
            tPProxyServiceConfig2.maxUseStorageMB = tPProxyServiceConfig.maxUseStorageMB;
            tPProxyServiceConfig2.vodCachedEnable = tPProxyServiceConfig.vodCachedEnable;
            tPProxyServiceConfig2.reportEnable = tPProxyServiceConfig.reportEnable;
            tPProxyServiceConfig2.initConfig = tPProxyServiceConfig.initConfig;
            return tPProxyServiceConfig2;
        }

        public static String jsonConfig(TPProxyServiceConfig tPProxyServiceConfig) throws JSONException {
            if (!TextUtils.isEmpty(tPProxyServiceConfig.initConfig)) {
                return tPProxyServiceConfig.initConfig;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("EnableReport", tPProxyServiceConfig.reportEnable);
                jSONObject.put("VodCacheEnable", tPProxyServiceConfig.vodCachedEnable);
                long j16 = tPProxyServiceConfig.maxUseMemoryMB;
                if (j16 > 0) {
                    jSONObject.put("MaxUseMemoryLevel1MB", j16);
                    jSONObject.put("MaxUseMemoryLevel2MB", tPProxyServiceConfig.maxUseMemoryMB);
                    jSONObject.put("MaxUseMemoryMB", tPProxyServiceConfig.maxUseMemoryMB);
                }
                return jSONObject.toString();
            } catch (JSONException unused) {
                return "";
            }
        }

        public static String maxUseMemoryMBJsonConfig(long j16) throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("MaxUseMemoryLevel1MB", j16);
                jSONObject.put("MaxUseMemoryLevel2MB", j16);
                jSONObject.put("MaxUseMemoryMB", j16);
                return jSONObject.toString();
            } catch (JSONException unused) {
                return "";
            }
        }

        public static String reportEnableJsonConfig(boolean z16) throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("EnableReport", z16);
                return jSONObject.toString();
            } catch (JSONException unused) {
                return "";
            }
        }

        public static String vodCachedEnableJsonConfig(boolean z16) throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("VodCacheEnable", z16);
                return jSONObject.toString();
            } catch (JSONException unused) {
                return "";
            }
        }
    }
}
