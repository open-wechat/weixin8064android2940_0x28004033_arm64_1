package com.tencent.mm.plugin.webview.luggage;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.webview.model.j5;

/* loaded from: classes8.dex */
class LuggageMMLocalResourceProvider$GetLocalResourceInfoTask extends MainProcessTask {
    public static final Parcelable.Creator<LuggageMMLocalResourceProvider$GetLocalResourceInfoTask> CREATOR = new b0();

    /* renamed from: f, reason: collision with root package name */
    public String f172087f;

    /* renamed from: g, reason: collision with root package name */
    public int f172088g;

    /* renamed from: h, reason: collision with root package name */
    public String f172089h;

    /* renamed from: i, reason: collision with root package name */
    public Runnable f172090i;

    private LuggageMMLocalResourceProvider$GetLocalResourceInfoTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f172087f = parcel.readString();
        this.f172088g = parcel.readInt();
        this.f172089h = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        Runnable runnable = this.f172090i;
        if (runnable != null) {
            ((a0) runnable).run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        int i16 = this.f172088g;
        if (i16 == 1) {
            this.f172089h = j5.e(this.f172087f);
        } else if (i16 == 2) {
            this.f172089h = j5.d(this.f172087f);
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f172087f);
        parcel.writeInt(this.f172088g);
        parcel.writeString(this.f172089h);
    }

    public /* synthetic */ LuggageMMLocalResourceProvider$GetLocalResourceInfoTask(a0 a0Var) {
        this();
    }
}
