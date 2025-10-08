package com.tencent.mapsdk.shell.events;

import com.tencent.mapsdk.internal.tf;
import java.util.Map;

/* loaded from: classes11.dex */
public class ReportEvent {
    public String code;
    public boolean isSucceed;
    public Map<String, String> params;
    public String appKey = tf.f33010k;
    public boolean realtime = false;

    public ReportEvent(String str, Map<String, String> map) {
        this.code = str;
        this.params = map;
    }
}
