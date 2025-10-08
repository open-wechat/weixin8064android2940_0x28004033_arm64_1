package com.tencent.mm.plugin.appbrand.jsapi.storage;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;

/* loaded from: classes8.dex */
public class GetStorageSizeTask extends MainProcessTask {
    public static final Parcelable.Creator<GetStorageSizeTask> CREATOR = new b();

    /* renamed from: f, reason: collision with root package name */
    public String f78441f;

    /* renamed from: g, reason: collision with root package name */
    public int f78442g;

    /* renamed from: h, reason: collision with root package name */
    public Runnable f78443h;

    public GetStorageSizeTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f78441f = parcel.readString();
        this.f78442g = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        Runnable runnable = this.f78443h;
        if (runnable != null) {
            ((com.tencent.mm.plugin.appbrand.performance.d) runnable).run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        com.tencent.mm.plugin.appbrand.appstorage.n nVarFa;
        if (uc.f.a(vd.a.class) == null) {
            nVarFa = null;
        } else {
            ((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).getClass();
            nVarFa = h9.fa();
        }
        if (nVarFa == null) {
            c();
        } else {
            this.f78442g = nVarFa.A(this.f78441f);
            c();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeString(this.f78441f);
        parcel.writeInt(this.f78442g);
    }

    public GetStorageSizeTask(Parcel parcel) {
        q(parcel);
    }
}
