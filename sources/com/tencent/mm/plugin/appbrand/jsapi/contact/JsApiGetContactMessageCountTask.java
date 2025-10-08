package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.p3;
import r53.i3;
import rg0.j1;

/* loaded from: classes8.dex */
class JsApiGetContactMessageCountTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiGetContactMessageCountTask> CREATOR = new d0();

    /* renamed from: f, reason: collision with root package name */
    public String f75772f;

    /* renamed from: g, reason: collision with root package name */
    public int f75773g;

    public JsApiGetContactMessageCountTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f75772f = parcel.readString();
        this.f75773g = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p(this.f75772f);
        if (p3VarP == null) {
            this.f75773g = -1;
            c();
        } else {
            this.f75773g = p3VarP.g1();
            c();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f75772f);
        parcel.writeInt(this.f75773g);
    }

    public JsApiGetContactMessageCountTask(Parcel parcel) {
        q(parcel);
    }
}
