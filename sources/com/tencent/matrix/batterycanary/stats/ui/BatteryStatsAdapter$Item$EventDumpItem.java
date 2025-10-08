package com.tencent.matrix.batterycanary.stats.ui;

import ch.h;
import com.tencent.matrix.batterycanary.stats.BatteryRecord;

/* loaded from: classes11.dex */
public class BatteryStatsAdapter$Item$EventDumpItem extends BatteryRecord.ReportRecord implements h {

    /* renamed from: p, reason: collision with root package name */
    public final BatteryRecord.ReportRecord f34039p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f34040q = false;

    public BatteryStatsAdapter$Item$EventDumpItem(BatteryRecord.ReportRecord reportRecord) {
        this.f34039p = reportRecord;
        this.f34013e = reportRecord.f34013e;
        this.f34016f = reportRecord.f34016f;
        this.f34017g = reportRecord.f34017g;
        this.f34018h = reportRecord.f34018h;
        this.f34021i = reportRecord.f34021i;
        this.f34022m = reportRecord.f34022m;
        this.f34023n = reportRecord.f34023n;
        this.f34024o = reportRecord.f34024o;
    }

    @Override // ch.h
    public int a() {
        return 1;
    }
}
