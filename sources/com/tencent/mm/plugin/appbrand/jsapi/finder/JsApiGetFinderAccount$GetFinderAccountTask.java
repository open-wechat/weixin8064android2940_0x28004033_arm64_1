package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
class JsApiGetFinderAccount$GetFinderAccountTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiGetFinderAccount$GetFinderAccountTask> CREATOR = new o();

    /* renamed from: f, reason: collision with root package name */
    public final t8 f76369f;

    /* renamed from: g, reason: collision with root package name */
    public final int f76370g;

    /* renamed from: h, reason: collision with root package name */
    public String f76371h;

    public JsApiGetFinderAccount$GetFinderAccountTask(t8 t8Var, int i16) {
        this.f76369f = t8Var;
        this.f76370g = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f76371h = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        t8 t8Var = this.f76369f;
        String appId = t8Var.getAppId();
        String str = this.f76371h;
        int i16 = this.f76370g;
        m2.j("MicroMsg.Finder.JsApiGetFinderAccount", "runInClientProcess callback, appId[%s], msg[%s], callbackId[%d], isRunning[%b]", appId, str, Integer.valueOf(i16), Boolean.valueOf(t8Var.isRunning()));
        t8Var.a(i16, this.f76371h);
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).getClass();
        k12.b.f285577e.z1("JsApiGetFinderAccount").j().K(new n(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76371h);
    }

    public JsApiGetFinderAccount$GetFinderAccountTask(Parcel parcel) {
        q(parcel);
    }
}
