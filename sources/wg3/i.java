package wg3;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class i implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        Bundle bundle = (Bundle) obj;
        int i16 = bundle.getInt("kv_report_key");
        int i17 = bundle.getInt("kv_report_value");
        g0.INSTANCE.c(i16, Integer.valueOf(i17));
        m2.j("MicroMsg.ReportKVTask", "report key %d, value %d", Integer.valueOf(i16), Integer.valueOf(i17));
    }
}
