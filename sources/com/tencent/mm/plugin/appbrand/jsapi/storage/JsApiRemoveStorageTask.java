package com.tencent.mm.plugin.appbrand.jsapi.storage;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;

/* loaded from: classes8.dex */
public class JsApiRemoveStorageTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiRemoveStorageTask> CREATOR = new d0();

    /* renamed from: f, reason: collision with root package name */
    public String f78463f;

    /* renamed from: g, reason: collision with root package name */
    public int f78464g;

    /* renamed from: h, reason: collision with root package name */
    public String f78465h;

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f78463f = parcel.readString();
        this.f78464g = parcel.readInt();
        this.f78465h = parcel.readString();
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
            return;
        }
        nVarFa.o(this.f78464g, this.f78463f, this.f78465h);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f78463f);
        parcel.writeInt(this.f78464g);
        parcel.writeString(this.f78465h);
    }
}
