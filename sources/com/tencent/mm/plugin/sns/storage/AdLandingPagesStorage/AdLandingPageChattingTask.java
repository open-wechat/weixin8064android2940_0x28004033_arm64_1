package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage;

import android.os.Parcel;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import h21.m3;
import mx3.l;
import mx3.m;
import r53.i3;
import rg0.j1;

/* loaded from: classes4.dex */
public class AdLandingPageChattingTask extends MainProcessTask {
    public static final Parcelable.Creator<AdLandingPageChattingTask> CREATOR = new m();

    /* renamed from: f */
    public String f155262f;

    /* renamed from: g */
    public String f155263g;

    /* renamed from: h */
    public String f155264h;

    /* renamed from: i */
    public Runnable f155265i;

    public AdLandingPageChattingTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        SnsMethodCalculate.markStartTimeMs("parseFromParcel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask");
        this.f155262f = parcel.readString();
        this.f155263g = parcel.readString();
        this.f155264h = parcel.readString();
        SnsMethodCalculate.markEndTimeMs("parseFromParcel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask");
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        SnsMethodCalculate.markStartTimeMs("runInClientProcess", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask");
        Runnable runnable = this.f155265i;
        if (runnable != null) {
            runnable.run();
        }
        SnsMethodCalculate.markEndTimeMs("runInClientProcess", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask");
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        SnsMethodCalculate.markStartTimeMs("runInMainProcess", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask");
        if (!j1.b().f345558p) {
            c();
            SnsMethodCalculate.markEndTimeMs("runInMainProcess", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask");
            return;
        }
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.f155263g, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
            d3 d3Var = new d3(this.f155263g);
            d3Var.setType(0);
            d3Var.U1(this.f155264h);
            ((u1) ((i3) j1.s(i3.class))).fa().h0(d3Var);
            m2.j("MicroMsg.AdLandingPageChattingTask", "%s save to contact_table", this.f155263g);
        }
        ((m3) ((z4) n0.c(z4.class))).ma(this.f155263g, new l(this));
        SnsMethodCalculate.markEndTimeMs("runInMainProcess", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask");
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        SnsMethodCalculate.markStartTimeMs("writeToParcel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask");
        parcel.writeString(this.f155262f);
        parcel.writeString(this.f155263g);
        parcel.writeString(this.f155264h);
        SnsMethodCalculate.markEndTimeMs("writeToParcel", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask");
    }

    public AdLandingPageChattingTask(Parcel parcel) {
        q(parcel);
    }
}
