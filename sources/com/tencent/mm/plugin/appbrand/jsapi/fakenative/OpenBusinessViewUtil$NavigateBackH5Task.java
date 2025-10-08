package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.autogen.events.NavigateBackH5Event;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import dl.lk;

/* loaded from: classes.dex */
public final class OpenBusinessViewUtil$NavigateBackH5Task extends MainProcessTask {
    public static final Parcelable.Creator<OpenBusinessViewUtil$NavigateBackH5Task> CREATOR = new g0();

    /* renamed from: f, reason: collision with root package name */
    public String f76119f;

    /* renamed from: g, reason: collision with root package name */
    public String f76120g;

    /* renamed from: h, reason: collision with root package name */
    public int f76121h;

    public OpenBusinessViewUtil$NavigateBackH5Task() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f76119f = parcel.readString();
        this.f76120g = parcel.readString();
        this.f76121h = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        String str = this.f76120g;
        int i16 = this.f76121h;
        NavigateBackH5Event navigateBackH5Event = new NavigateBackH5Event();
        lk lkVar = navigateBackH5Event.f51860g;
        lkVar.getClass();
        lkVar.f213521a = i16;
        lkVar.f213522b = str;
        navigateBackH5Event.e();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76119f);
        parcel.writeString(this.f76120g);
        parcel.writeInt(this.f76121h);
    }

    public OpenBusinessViewUtil$NavigateBackH5Task(String str, String str2, int i16) {
        this.f76119f = str;
        this.f76120g = str2;
        this.f76121h = i16;
    }
}
