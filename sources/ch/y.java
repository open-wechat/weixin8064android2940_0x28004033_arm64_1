package ch;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.matrix.batterycanary.stats.BatteryRecord;
import com.tencent.matrix.batterycanary.stats.ui.BatteryStatsAdapter$Item$EventBatteryItem;
import com.tencent.matrix.batterycanary.stats.ui.BatteryStatsAdapter$Item$EventDumpItem;
import com.tencent.matrix.batterycanary.stats.ui.BatteryStatsAdapter$Item$EventLevel1Item;
import com.tencent.matrix.batterycanary.stats.ui.BatteryStatsAdapter$Item$EventLevel2Item;
import com.tencent.matrix.batterycanary.stats.ui.BatteryStatsAdapter$Item$EventSimpleItem;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class y {

    /* renamed from: a */
    public final t f23766a;

    /* renamed from: f */
    public x f23771f;

    /* renamed from: c */
    public final Handler f23768c = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    public int f23769d = 0;

    /* renamed from: e */
    public String f23770e = "";

    /* renamed from: b */
    public final int f23767b = 7;

    public y(t tVar) {
        this.f23766a = tVar;
    }

    public f a(int i16) {
        List list = this.f23766a.f23760d;
        for (int i17 = i16; i17 >= 0; i17--) {
            ArrayList arrayList = (ArrayList) list;
            if (i16 < arrayList.size() && (arrayList.get(i17) instanceof f)) {
                return (f) arrayList.get(i17);
            }
        }
        return null;
    }

    public void b() {
        if (TextUtils.isEmpty(this.f23770e)) {
            vi.j.f("Matrix.battery.loader", "Call #reset first!", new Object[0]);
        } else {
            wg.a.b(com.tencent.matrix.batterycanary.stats.k.class, new u(this, this.f23769d));
        }
    }

    public h c(BatteryRecord batteryRecord) {
        String str;
        if (batteryRecord instanceof BatteryRecord.ProcStatRecord) {
            BatteryStatsAdapter$Item$EventLevel1Item batteryStatsAdapter$Item$EventLevel1Item = new BatteryStatsAdapter$Item$EventLevel1Item(batteryRecord);
            BatteryRecord.ProcStatRecord procStatRecord = (BatteryRecord.ProcStatRecord) batteryRecord;
            int i16 = procStatRecord.f34019f;
            if (i16 == 1) {
                str = "PROCESS_INIT";
            } else if (i16 != 2) {
                str = "PROCESS_ID_" + procStatRecord.f34019f;
            } else {
                str = "PROCESS_QUIT";
            }
            batteryStatsAdapter$Item$EventLevel1Item.f34041f = str + " (pid " + procStatRecord.f34020g + "\uff09";
            return batteryStatsAdapter$Item$EventLevel1Item;
        }
        if (batteryRecord instanceof BatteryRecord.AppStatRecord) {
            BatteryStatsAdapter$Item$EventLevel1Item batteryStatsAdapter$Item$EventLevel1Item2 = new BatteryStatsAdapter$Item$EventLevel1Item(batteryRecord);
            BatteryRecord.AppStatRecord appStatRecord = (BatteryRecord.AppStatRecord) batteryRecord;
            int i17 = appStatRecord.f34014f;
            if (i17 == 1) {
                batteryStatsAdapter$Item$EventLevel1Item2.f34041f = "App \u5207\u6362\u5230\u524d\u53f0";
            } else if (i17 == 2) {
                batteryStatsAdapter$Item$EventLevel1Item2.f34041f = "App \u5207\u6362\u5230\u540e\u53f0";
            } else if (i17 == 3) {
                batteryStatsAdapter$Item$EventLevel1Item2.f34041f = "App \u5207\u6362\u5230\u540e\u53f0 (\u6709\u524d\u53f0\u670d\u52a1)";
            } else if (i17 != 4) {
                batteryStatsAdapter$Item$EventLevel1Item2.f34041f = "App \u72b6\u6001\u53d8\u5316: " + appStatRecord.f34014f;
            } else {
                batteryStatsAdapter$Item$EventLevel1Item2.f34041f = "App \u5207\u6362\u5230\u540e\u53f0 (\u6709\u6d6e\u7a97)";
            }
            return batteryStatsAdapter$Item$EventLevel1Item2;
        }
        if (!(batteryRecord instanceof BatteryRecord.DevStatRecord)) {
            if (batteryRecord instanceof BatteryRecord.SceneStatRecord) {
                BatteryStatsAdapter$Item$EventLevel2Item batteryStatsAdapter$Item$EventLevel2Item = new BatteryStatsAdapter$Item$EventLevel2Item(batteryRecord);
                batteryStatsAdapter$Item$EventLevel2Item.f34042f = "UI: " + ((BatteryRecord.SceneStatRecord) batteryRecord).f34033f;
                return batteryStatsAdapter$Item$EventLevel2Item;
            }
            if (batteryRecord instanceof BatteryRecord.ReportRecord) {
                return new BatteryStatsAdapter$Item$EventDumpItem((BatteryRecord.ReportRecord) batteryRecord);
            }
            if (batteryRecord instanceof BatteryRecord.EventStatRecord) {
                BatteryRecord.EventStatRecord eventStatRecord = (BatteryRecord.EventStatRecord) batteryRecord;
                return "BATTERY_STAT".equals(eventStatRecord.f34017g) ? new BatteryStatsAdapter$Item$EventBatteryItem(eventStatRecord) : new BatteryStatsAdapter$Item$EventSimpleItem(eventStatRecord);
            }
            BatteryStatsAdapter$Item$EventLevel2Item batteryStatsAdapter$Item$EventLevel2Item2 = new BatteryStatsAdapter$Item$EventLevel2Item(batteryRecord);
            batteryStatsAdapter$Item$EventLevel2Item2.f34042f = "Unknown: ".concat(batteryRecord.getClass().getName());
            return batteryStatsAdapter$Item$EventLevel2Item2;
        }
        BatteryStatsAdapter$Item$EventLevel2Item batteryStatsAdapter$Item$EventLevel2Item3 = new BatteryStatsAdapter$Item$EventLevel2Item(batteryRecord);
        BatteryRecord.DevStatRecord devStatRecord = (BatteryRecord.DevStatRecord) batteryRecord;
        switch (devStatRecord.f34015f) {
            case 1:
                batteryStatsAdapter$Item$EventLevel2Item3.f34042f = "CHARGE_ON";
                return batteryStatsAdapter$Item$EventLevel2Item3;
            case 2:
                batteryStatsAdapter$Item$EventLevel2Item3.f34042f = "CHARGE_OFF";
                return batteryStatsAdapter$Item$EventLevel2Item3;
            case 3:
                batteryStatsAdapter$Item$EventLevel2Item3.f34042f = "SCREEN_OFF";
                return batteryStatsAdapter$Item$EventLevel2Item3;
            case 4:
                batteryStatsAdapter$Item$EventLevel2Item3.f34042f = "\u5f85\u673a\u6a21\u5f0f(Standby) ON";
                return batteryStatsAdapter$Item$EventLevel2Item3;
            case 5:
                batteryStatsAdapter$Item$EventLevel2Item3.f34042f = "SCREEN_ON";
                return batteryStatsAdapter$Item$EventLevel2Item3;
            case 6:
                batteryStatsAdapter$Item$EventLevel2Item3.f34042f = "\u5f85\u673a\u6a21\u5f0f(Standby) OFF";
                return batteryStatsAdapter$Item$EventLevel2Item3;
            case 7:
                batteryStatsAdapter$Item$EventLevel2Item3.f34042f = "\u4f4e\u7535\u8017\u6a21\u5f0f(Doze) ON";
                return batteryStatsAdapter$Item$EventLevel2Item3;
            case 8:
                batteryStatsAdapter$Item$EventLevel2Item3.f34042f = "\u4f4e\u7535\u8017\u6a21\u5f0f(Doze) OFF";
                return batteryStatsAdapter$Item$EventLevel2Item3;
            default:
                batteryStatsAdapter$Item$EventLevel2Item3.f34042f = "\u8bbe\u5907\u72b6\u6001\u53d8\u5316: " + devStatRecord.f34015f;
                return batteryStatsAdapter$Item$EventLevel2Item3;
        }
    }
}
