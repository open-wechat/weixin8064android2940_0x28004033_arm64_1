package com.tencent.tmassistantsdk.downloadservice;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.storage.table.DownloadSettingTable;
import com.tencent.tmassistantsdk.util.TMLog;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class DownloadSetting {
    public static final String ISDOWNLOADWIFIONLY = "isDownloadWifiOnly";
    public static final String ISTASKAUTORESUME = "isTaskAutoResume";
    public static final String MAXTASKNUM = "maxTaskNum";
    private static final String TAG = "DownloadSetting";
    public static final String TYPE_BOOLEAN = "boolean";
    public static final String TYPE_INTEGER = "Integer";
    protected static DownloadSetting mInstance;
    protected boolean isTaskAutoResume = true;
    protected boolean isDownloadWifiOnly = false;
    protected int maxTaskNum = 5;

    public DownloadSetting() {
        loadFromDB();
    }

    public static synchronized DownloadSetting getInstance() {
        if (mInstance == null) {
            mInstance = new DownloadSetting();
        }
        return mInstance;
    }

    public static int getSplitSizeInBytes(String str) {
        if (str.equalsIgnoreCase("WIFI")) {
            throw new UnsupportedOperationException("Split is not allowed in current version. netType: ".concat(str));
        }
        return (!str.contains("net") && str.contains("wap")) ? Downloads.SPLIT_RANGE_SIZE_WAP : Downloads.SPLIT_RANGE_SIZE_NET;
    }

    private void loadFromDB() {
        HashMap<String, String> mapQuery = DownloadSettingTable.query();
        String str = mapQuery.get(ISTASKAUTORESUME);
        if (str != null && str.length() > 0) {
            this.isTaskAutoResume = !str.equals("false");
        }
        String str2 = mapQuery.get(ISDOWNLOADWIFIONLY);
        if (str2 != null && str2.length() > 0) {
            this.isDownloadWifiOnly = !str2.equals("false");
        }
        String str3 = mapQuery.get(MAXTASKNUM);
        if (str3 == null || str3.length() <= 0) {
            return;
        }
        this.maxTaskNum = x8.O(str3, 0);
    }

    public boolean getIsDownloadWifiOnly() {
        return this.isDownloadWifiOnly;
    }

    public boolean getIsTaskAutoResume() {
        return this.isTaskAutoResume;
    }

    public int getMaxTaskNum() {
        return this.maxTaskNum;
    }

    public boolean isAutoDownload() {
        if (!this.isTaskAutoResume) {
            return false;
        }
        String netStatus = DownloadHelper.getNetStatus();
        return netStatus.contains("wifi") || netStatus.contains("net");
    }

    public void setIsDownloadWifiOnly(boolean z16) {
        DownloadSetting downloadSetting = mInstance;
        if (downloadSetting.isDownloadWifiOnly == z16) {
            return;
        }
        downloadSetting.isDownloadWifiOnly = z16;
        DownloadSettingTable.save(ISDOWNLOADWIFIONLY, String.valueOf(z16), TYPE_BOOLEAN);
    }

    public void setIsTaskAutoResume(boolean z16) {
        DownloadSetting downloadSetting = mInstance;
        if (downloadSetting.isTaskAutoResume == z16) {
            return;
        }
        downloadSetting.isTaskAutoResume = z16;
        DownloadSettingTable.save(ISTASKAUTORESUME, String.valueOf(z16), TYPE_BOOLEAN);
    }

    public void setMaxTaskNum(int i16) {
        DownloadSetting downloadSetting = mInstance;
        if (downloadSetting.maxTaskNum == i16) {
            return;
        }
        downloadSetting.maxTaskNum = i16;
        DownloadSettingTable.save(MAXTASKNUM, String.valueOf(i16), TYPE_INTEGER);
    }

    public boolean isAutoDownload(String str, String str2) {
        TMLog.i(TAG, "downloadInfoNetType = " + str);
        TMLog.i(TAG, "currentNetType = " + str2);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str2.equalsIgnoreCase("WIFI")) {
            return true;
        }
        return str2.contains("net") && !str.equalsIgnoreCase("WIFI");
    }
}
