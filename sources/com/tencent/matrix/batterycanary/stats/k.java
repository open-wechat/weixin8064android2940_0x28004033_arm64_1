package com.tencent.matrix.batterycanary.stats;

import android.os.Process;
import com.tencent.matrix.batterycanary.stats.BatteryRecord;
import java.util.Map;

/* loaded from: classes11.dex */
public final class k extends yg.a {

    /* renamed from: b, reason: collision with root package name */
    public j f34034b;

    @Override // yg.a, yg.e3
    public void a(boolean z16) {
        super.a(z16);
        int i16 = z16 ? 1 : 2;
        if (this.f34034b != null) {
            new BatteryRecord.AppStatRecord().f34014f = i16;
        }
    }

    @Override // yg.e3
    public int b() {
        return 0;
    }

    @Override // yg.a, yg.e3
    public void c() {
        super.c();
        this.f436284a.f423264d.getClass();
        this.f34034b = this.f436284a.f423264d.f423236z;
        BatteryRecord.ProcStatRecord procStatRecord = new BatteryRecord.ProcStatRecord();
        procStatRecord.f34020g = Process.myPid();
        procStatRecord.f34019f = 1;
    }

    @Override // yg.a, yg.e3
    public void e() {
        super.e();
        BatteryRecord.ProcStatRecord procStatRecord = new BatteryRecord.ProcStatRecord();
        procStatRecord.f34020g = Process.myPid();
        procStatRecord.f34019f = 2;
    }

    @Override // yg.a
    public String i() {
        return "Matrix.battery.BatteryStats";
    }

    public void k(String str, int i16, Map map) {
        j jVar = this.f34034b;
        if (jVar != null) {
            ((i) jVar).getClass();
            BatteryRecord.EventStatRecord eventStatRecord = new BatteryRecord.EventStatRecord();
            eventStatRecord.f34016f = i16;
            eventStatRecord.f34017g = str;
            if (map.isEmpty()) {
                return;
            }
            eventStatRecord.f34018h = map;
        }
    }
}
