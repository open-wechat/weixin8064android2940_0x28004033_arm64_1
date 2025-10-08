package com.tencent.mm.plugin.expt.pageflow;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes.dex */
class g implements com.tencent.mm.ipcinvoker.j {
    private g() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("key_page_flow_name");
        int i16 = bundle.getInt("key_page_flow_type");
        m2.j("MicroMsg.MMPageFlowSenderByIPCInvoker", "MMPageFlowReceiver async receive action name[%s-%d-%d] type[%d]", string, Integer.valueOf(bundle.getInt("key_page_flow_hashcode", 0)), Long.valueOf(bundle.getLong("key_page_flow_time_stamp", 0L)), Integer.valueOf(i16));
        try {
            x3.h(new f(this));
        } catch (Exception e16) {
            m2.n("MicroMsg.MMPageFlowSenderByIPCInvoker", e16, "post to main thread error? [%s]", e16.toString());
        }
        g0.INSTANCE.idkeyStat(932L, 101L, 1L, false);
    }
}
