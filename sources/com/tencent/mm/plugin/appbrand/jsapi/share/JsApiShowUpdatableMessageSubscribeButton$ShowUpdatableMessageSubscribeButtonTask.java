package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;

/* loaded from: classes4.dex */
class JsApiShowUpdatableMessageSubscribeButton$ShowUpdatableMessageSubscribeButtonTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiShowUpdatableMessageSubscribeButton$ShowUpdatableMessageSubscribeButtonTask> CREATOR = new j1();

    /* renamed from: f, reason: collision with root package name */
    public String f78156f;

    public JsApiShowUpdatableMessageSubscribeButton$ShowUpdatableMessageSubscribeButtonTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f78156f = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        int i16;
        int i17;
        if (bv4.n0.c(vt0.q0.class) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShowUpdatableMessageSubscribeButtonTask", "IWxaUpdateableMsgService is null, err, return", null);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            return;
        }
        vn0.e eVarDa = ((ca1.k2) ((vt0.q0) bv4.n0.c(vt0.q0.class))).da(this.f78156f);
        if (eVarDa != null && (i17 = eVarDa.field_msgType) != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShowUpdatableMessageSubscribeButtonTask", "shareKey:%s msgType:%d", this.f78156f, Integer.valueOf(i17));
        } else if (eVarDa == null || ((i16 = eVarDa.field_btnState) != 2 && eVarDa.field_msgState == 0)) {
            ((ca1.k2) ((vt0.q0) bv4.n0.c(vt0.q0.class))).fa(this.f78156f, 1, 0);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShowUpdatableMessageSubscribeButtonTask", "shareKey:%s btnState:%d msgState:%d ingore already process", this.f78156f, Integer.valueOf(i16), Integer.valueOf(eVarDa.field_msgState));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f78156f);
    }

    public JsApiShowUpdatableMessageSubscribeButton$ShowUpdatableMessageSubscribeButtonTask(Parcel parcel) {
        q(parcel);
    }
}
