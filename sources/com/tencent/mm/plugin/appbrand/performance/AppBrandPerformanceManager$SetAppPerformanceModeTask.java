package com.tencent.mm.plugin.appbrand.performance;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;

/* loaded from: classes6.dex */
class AppBrandPerformanceManager$SetAppPerformanceModeTask extends MainProcessTask {
    public static final Parcelable.Creator<AppBrandPerformanceManager$SetAppPerformanceModeTask> CREATOR = new g();

    /* renamed from: f, reason: collision with root package name */
    public String f82225f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f82226g;

    private AppBrandPerformanceManager$SetAppPerformanceModeTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f82225f = parcel.readString();
        this.f82226g = parcel.readByte() != 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        ((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).getClass();
        h9.ya().x2(this.f82225f + "_PerformancePanelEnabled", this.f82226g ? "1" : "0");
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f82225f);
        parcel.writeByte(this.f82226g ? (byte) 1 : (byte) 0);
    }
}
