package com.tencent.mm.plugin.appbrand.jsapi.storage;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;

/* loaded from: classes8.dex */
public class JsApiClearStorageTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiClearStorageTask> CREATOR = new j();

    /* renamed from: f, reason: collision with root package name */
    public String f78444f;

    /* renamed from: g, reason: collision with root package name */
    public int f78445g;

    public JsApiClearStorageTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f78444f = parcel.readString();
        this.f78445g = parcel.readInt();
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
        nVarFa.b(this.f78445g, this.f78444f);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f78444f);
        parcel.writeInt(this.f78445g);
    }

    public JsApiClearStorageTask(Parcel parcel) {
        q(parcel);
    }
}
