package com.tencent.midas.data;

import com.tencent.midas.api.request.APMidasBaseRequest;
import com.tencent.midas.api.request.APMidasGameRequest;
import com.tencent.midas.api.request.APMidasGoodsRequest;
import com.tencent.midas.api.request.APMidasMonthRequest;
import com.tencent.midas.api.request.APMidasSubscribeRequest;
import com.tencent.midas.comm.APLog;

/* loaded from: classes15.dex */
public class APMidasAnalyzeParams {

    public static class SingletonHolder {
        private static APMidasAnalyzeParams instance = new APMidasAnalyzeParams();

        private SingletonHolder() {
        }
    }

    private void AnalyzeCommParams(APMidasBaseRequest aPMidasBaseRequest) {
        try {
            APPluginDataInterface aPPluginDataInterfaceSingleton = APPluginDataInterface.singleton();
            aPPluginDataInterfaceSingleton.setOfferId(aPMidasBaseRequest.offerId);
            aPPluginDataInterfaceSingleton.setOpenId(aPMidasBaseRequest.openId);
            aPPluginDataInterfaceSingleton.setOpenKey(aPMidasBaseRequest.openKey);
            aPPluginDataInterfaceSingleton.setSessionId(aPMidasBaseRequest.sessionId);
            aPPluginDataInterfaceSingleton.setSessionType(aPMidasBaseRequest.sessionType);
            aPPluginDataInterfaceSingleton.setPf(aPMidasBaseRequest.f34553pf);
            aPPluginDataInterfaceSingleton.setPfKey(aPMidasBaseRequest.pfKey);
            aPPluginDataInterfaceSingleton.setZoneId(aPMidasBaseRequest.zoneId);
            aPPluginDataInterfaceSingleton.setDiscountUrl(aPMidasBaseRequest.mpInfo.discountUrl);
            aPPluginDataInterfaceSingleton.setReserv(aPMidasBaseRequest.reserv);
        } catch (Exception e16) {
            APLog.i("AnalyzeCommParams", e16.toString());
        }
    }

    public static APMidasAnalyzeParams getInstance() {
        return SingletonHolder.instance;
    }

    public void AnalyzeParams(APMidasBaseRequest aPMidasBaseRequest) {
        if (aPMidasBaseRequest != null) {
            AnalyzeCommParams(aPMidasBaseRequest);
            setSaveType(aPMidasBaseRequest);
        }
    }

    public void setSaveType(APMidasBaseRequest aPMidasBaseRequest) {
        APPluginDataInterface aPPluginDataInterfaceSingleton = APPluginDataInterface.singleton();
        try {
            if (aPMidasBaseRequest instanceof APMidasGameRequest) {
                if (aPMidasBaseRequest.acctType.equals("qb")) {
                    aPPluginDataInterfaceSingleton.setSaveType(3);
                } else {
                    aPPluginDataInterfaceSingleton.setSaveType(0);
                }
            } else if (aPMidasBaseRequest instanceof APMidasGoodsRequest) {
                aPPluginDataInterfaceSingleton.setSaveType(1);
            } else if (aPMidasBaseRequest instanceof APMidasMonthRequest) {
                aPPluginDataInterfaceSingleton.setSaveType(4);
            } else if (aPMidasBaseRequest instanceof APMidasSubscribeRequest) {
                aPPluginDataInterfaceSingleton.setSaveType(5);
            }
        } catch (Exception e16) {
            APLog.i("setSaveType", e16.toString());
        }
    }
}
