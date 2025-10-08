package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.shell.events.EngineWriteDataModel;
import com.tencent.mapsdk.shell.events.ReportEvent;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class tg extends ReportEvent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private tg(EngineWriteDataModel engineWriteDataModel) {
        super("map_engine_writeData", null);
        engineWriteDataModel.getClass();
        HashMap map = new HashMap();
        this.params = map;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(engineWriteDataModel.resultCode);
        map.put("err", sb6.toString());
        Map<String, String> map2 = this.params;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(engineWriteDataModel.totalWriteCount);
        map2.put("writeCount", sb7.toString());
        Map<String, String> map3 = this.params;
        StringBuilder sb8 = new StringBuilder();
        sb8.append(engineWriteDataModel.dataSize);
        map3.put("size", sb8.toString());
        Map<String, String> map4 = this.params;
        StringBuilder sb9 = new StringBuilder();
        sb9.append(engineWriteDataModel.ptr);
        map4.put("ptr", sb9.toString());
        this.params.put("url", engineWriteDataModel.url);
    }
}
