package com.tencent.mm.plugin.appbrand.jsapi.nfc;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
class HCEEventLogic$SendHCEEventToMMTask extends MainProcessTask {
    public static final Parcelable.Creator<HCEEventLogic$SendHCEEventToMMTask> CREATOR = new c();

    /* renamed from: f, reason: collision with root package name */
    public int f77518f;

    /* renamed from: g, reason: collision with root package name */
    public String f77519g;

    /* renamed from: h, reason: collision with root package name */
    public Bundle f77520h;

    public /* synthetic */ HCEEventLogic$SendHCEEventToMMTask(String str, int i16, Bundle bundle, b bVar) {
        this(str, i16, bundle);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        super.q(parcel);
        this.f77518f = parcel.readInt();
        this.f77519g = parcel.readString();
        this.f77520h = parcel.readBundle();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        super.v();
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        m2.j("MicroMsg.HCEEventLogic", "HCEEventLogic SendHCEEventToMMTask runInMainProcess", null);
        y51.o.f430037n.c(this.f77518f, this.f77519g, this.f77520h);
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeInt(this.f77518f);
        parcel.writeString(this.f77519g);
        parcel.writeBundle(this.f77520h);
    }

    private HCEEventLogic$SendHCEEventToMMTask(String str, int i16, Bundle bundle) {
        this.f77518f = i16;
        this.f77519g = str;
        this.f77520h = bundle;
    }

    public HCEEventLogic$SendHCEEventToMMTask(Parcel parcel) {
        q(parcel);
    }
}
