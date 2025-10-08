package xv1;

import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import zv1.b;

/* loaded from: classes10.dex */
public abstract class a {
    public static void a(long j16, int i16) {
        b bVarG1 = l3.ya().g1(j16 + "");
        if (bVarG1 == null) {
            m2.e("MicroMsg.exdevice.BTDeviceReport", "SubCoreExDevice.getHardDeviceInfoStorage().getByDeviceId Failed!!!", null);
            return;
        }
        g0.INSTANCE.kvStat(11232, bVarG1.field_deviceType + ',' + bVarG1.field_deviceID + ',' + i16);
    }
}
