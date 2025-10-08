package com.tencent.mapsdk.shell.events;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class NetFlowEvent extends ReportEvent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetFlowEvent(NetFlowEventModel netFlowEventModel) {
        super("cm_nf", null);
        netFlowEventModel.getClass();
        HashMap map = new HashMap();
        this.params = map;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(netFlowEventModel.uploadFlow);
        map.put("up", sb6.toString());
        Map<String, String> map2 = this.params;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(netFlowEventModel.downloadFlow);
        map2.put("dw", sb7.toString());
        Map<String, String> map3 = this.params;
        StringBuilder sb8 = new StringBuilder();
        sb8.append(netFlowEventModel.uploadTime);
        map3.put("up_time", sb8.toString());
        Map<String, String> map4 = this.params;
        StringBuilder sb9 = new StringBuilder();
        sb9.append(netFlowEventModel.downloadTime);
        map4.put("dw_time", sb9.toString());
        Map<String, String> map5 = this.params;
        StringBuilder sb10 = new StringBuilder();
        sb10.append(netFlowEventModel.downloadTime - netFlowEventModel.uploadTime);
        map5.put("rt", sb10.toString());
        this.params.put("biz_type", netFlowEventModel.bizType);
        this.params.put("url", netFlowEventModel.url);
        Map<String, String> map6 = this.params;
        StringBuilder sb11 = new StringBuilder();
        sb11.append(netFlowEventModel.errorCode);
        map6.put("err", sb11.toString());
    }
}
