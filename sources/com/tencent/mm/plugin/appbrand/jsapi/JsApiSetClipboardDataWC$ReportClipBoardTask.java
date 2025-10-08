package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;

/* loaded from: classes8.dex */
class JsApiSetClipboardDataWC$ReportClipBoardTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiSetClipboardDataWC$ReportClipBoardTask> CREATOR = new kc();

    /* renamed from: f, reason: collision with root package name */
    public String f74192f;

    /* renamed from: g, reason: collision with root package name */
    public String f74193g;

    /* renamed from: h, reason: collision with root package name */
    public int f74194h;

    public JsApiSetClipboardDataWC$ReportClipBoardTask(String str, String str2, int i16) {
        this.f74192f = str;
        this.f74193g = str2;
        this.f74194h = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74192f = parcel.readString();
        this.f74193g = parcel.readString();
        this.f74194h = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        yo3.a.INSTANCE.dc(5, this.f74194h, this.f74192f, this.f74193g);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74192f);
        parcel.writeString(this.f74193g);
        parcel.writeInt(this.f74194h);
    }

    public JsApiSetClipboardDataWC$ReportClipBoardTask(Parcel parcel) {
        q(parcel);
    }
}
