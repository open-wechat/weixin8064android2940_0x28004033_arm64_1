package com.tencent.thumbplayer.tplayer.reportv2;

import android.content.Context;
import com.tencent.thumbplayer.api.TPCommonEnum;
import com.tencent.thumbplayer.api.capability.TPCapability;
import com.tencent.thumbplayer.config.TPPlayerConfig;
import com.tencent.thumbplayer.core.common.TPSystemInfo;
import com.tencent.thumbplayer.tplayer.reportv2.data.TPCommonParams;
import com.tencent.thumbplayer.utils.TPNetWorkUtils;
import com.tencent.thumbplayer.utils.TPNetworkChangeMonitor;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes15.dex */
public class TPReportUtils implements TPNetworkChangeMonitor.OnNetStatusChangeListener {
    private static final int DEVICE_TYPE = 0;
    private static final int INIT_SEQ = 0;
    private static final String OS_VERSION = String.format("android %s", TPSystemInfo.getOsVersion());
    private static final int PLATFORM_TYPE = 0;
    private static final Map<Integer, Integer> REPORT_DRM_TYPE;
    private static final Map<Integer, Integer> REPORT_PLAYER_TYPE;
    public static final String REPORT_PROTOCOL_VERSION = "1.0.0";
    private static final String TAG = "TPReportUtils";
    private Context mContext;

    static {
        HashMap map = new HashMap();
        REPORT_PLAYER_TYPE = map;
        map.put(0, -1);
        map.put(1, 0);
        map.put(2, 3);
        map.put(3, 3);
        HashMap map2 = new HashMap();
        REPORT_DRM_TYPE = map2;
        map2.put(-1, -1);
        map2.put(0, 32);
        map2.put(2, 4);
    }

    public TPReportUtils(Context context) {
        this.mContext = context;
        TPNetworkChangeMonitor.getInstance().addOnNetStatusChangeListener(this);
    }

    public static int convertTPDRMTypeToReportDrmType(@TPCommonEnum.TP_DRM_TYPE int i16) {
        Integer num = REPORT_DRM_TYPE.get(Integer.valueOf(i16));
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public static int convertTPPlayerTypeToReportPlayerEnum(int i16) {
        Integer num = REPORT_PLAYER_TYPE.get(Integer.valueOf(i16));
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    private int getDrmAbility() {
        int iConvertTPDRMTypeToReportDrmType = 0;
        for (int i16 : TPCapability.getDRMCapabilities()) {
            iConvertTPDRMTypeToReportDrmType |= convertTPDRMTypeToReportDrmType(i16);
        }
        return iConvertTPDRMTypeToReportDrmType;
    }

    public void initDeviceParams(TPCommonParams tPCommonParams) {
        tPCommonParams.setGuid(TPPlayerConfig.getGuid());
        tPCommonParams.setPlatformType(0);
        tPCommonParams.setDeviceType(0);
        tPCommonParams.setNetworkType(TPNetWorkUtils.getNetWorkClass(this.mContext));
        tPCommonParams.setDeviceName(TPSystemInfo.getDeviceName());
        tPCommonParams.setOsVersion(OS_VERSION);
        tPCommonParams.setAppName(this.mContext.getPackageName());
        tPCommonParams.setAppVer(TPPlayerConfig.getAppVersionName(this.mContext));
        tPCommonParams.setReportProtocolVer("1.0.0");
        tPCommonParams.setPlayerVer(TPPlayerConfig.VERSION);
        tPCommonParams.setPlatform(TPPlayerConfig.getPlatform());
        tPCommonParams.setSeq(0);
        tPCommonParams.setDrmAbility(getDrmAbility());
    }

    @Override // com.tencent.thumbplayer.utils.TPNetworkChangeMonitor.OnNetStatusChangeListener
    public void onStatusChanged(int i16, int i17, int i18, int i19) {
        TPNetWorkUtils.onNetworkChange(this.mContext);
    }

    public void updateCommonParams(TPCommonParams tPCommonParams) {
        tPCommonParams.setNetworkType(TPNetWorkUtils.getNetWorkClass(this.mContext));
    }
}
