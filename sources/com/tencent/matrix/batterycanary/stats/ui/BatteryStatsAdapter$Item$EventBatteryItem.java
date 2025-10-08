package com.tencent.matrix.batterycanary.stats.ui;

import ch.h;
import com.tencent.matrix.batterycanary.stats.BatteryRecord;

/* loaded from: classes11.dex */
public class BatteryStatsAdapter$Item$EventBatteryItem extends BatteryRecord.EventStatRecord implements h {

    /* renamed from: i, reason: collision with root package name */
    public final BatteryRecord.EventStatRecord f34038i;

    public BatteryStatsAdapter$Item$EventBatteryItem(BatteryRecord.EventStatRecord eventStatRecord) {
        this.f34013e = eventStatRecord.f34013e;
        this.f34038i = eventStatRecord;
        this.f34016f = eventStatRecord.f34016f;
        this.f34017g = eventStatRecord.f34017g;
    }

    @Override // ch.h
    public int a() {
        return 6;
    }
}
