package si1;

import ch.x;
import com.tencent.matrix.batterycanary.stats.BatteryRecord;
import com.tencent.mm.plugin.battery.stats.MMBatteryStatsActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final /* synthetic */ class a$$d implements x {
    @Override // ch.x
    public final List a(List list) {
        int i16 = MMBatteryStatsActivity.f88408n;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BatteryRecord batteryRecord = (BatteryRecord) it.next();
            if (batteryRecord instanceof BatteryRecord.EventStatRecord) {
                BatteryRecord.EventStatRecord eventStatRecord = (BatteryRecord.EventStatRecord) batteryRecord;
                if ("BATTERY_STAT".equals(eventStatRecord.f34017g) && (eventStatRecord.f34018h.containsKey("battery-change") || eventStatRecord.f34018h.containsKey("battery-low"))) {
                    arrayList.add(batteryRecord);
                }
            }
        }
        return arrayList;
    }
}
