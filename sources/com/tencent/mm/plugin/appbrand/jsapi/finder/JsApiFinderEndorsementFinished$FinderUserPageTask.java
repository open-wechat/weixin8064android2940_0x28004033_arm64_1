package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;

/* loaded from: classes8.dex */
class JsApiFinderEndorsementFinished$FinderUserPageTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiFinderEndorsementFinished$FinderUserPageTask> CREATOR = new l();

    /* renamed from: f, reason: collision with root package name */
    public String f76368f;

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f76368f = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76368f);
    }

    private JsApiFinderEndorsementFinished$FinderUserPageTask(Parcel parcel) {
        q(parcel);
    }

    public JsApiFinderEndorsementFinished$FinderUserPageTask(String str) {
        this.f76368f = str;
    }
}
