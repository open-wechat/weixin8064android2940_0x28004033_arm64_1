package com.tencent.mm.plugin.appbrand.jsapi.bio.soter;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.autogen.events.GetIsEnrolledEvent;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes.dex */
class JsApiCheckBioEnrollment$GetIsEnrolledTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiCheckBioEnrollment$GetIsEnrolledTask> CREATOR = new b();

    /* renamed from: f, reason: collision with root package name */
    public final l f75413f;

    /* renamed from: g, reason: collision with root package name */
    public final int f75414g;

    /* renamed from: h, reason: collision with root package name */
    public final c f75415h;

    /* renamed from: i, reason: collision with root package name */
    public int f75416i;

    /* renamed from: m, reason: collision with root package name */
    public int f75417m;

    public JsApiCheckBioEnrollment$GetIsEnrolledTask(l lVar, int i16, int i17, c cVar) {
        this.f75413f = null;
        this.f75414g = -1;
        this.f75417m = -1;
        this.f75413f = lVar;
        this.f75414g = i16;
        this.f75415h = cVar;
        this.f75416i = i17;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        super.q(parcel);
        this.f75417m = parcel.readInt();
        this.f75416i = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        super.v();
        HashMap map = new HashMap(2);
        map.put("isEnrolled", Boolean.valueOf(this.f75417m == 1));
        int i16 = this.f75417m;
        c cVar = this.f75415h;
        int i17 = this.f75414g;
        l lVar = this.f75413f;
        if (i16 == 0) {
            lVar.a(i17, cVar.r("ok", map));
        } else if (i16 == -1) {
            lVar.a(i17, cVar.r("fail not support", map));
        } else if (i16 == 1) {
            lVar.a(i17, cVar.r("ok", map));
        } else {
            lVar.a(i17, cVar.r("fail unknown error", map));
        }
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        GetIsEnrolledEvent getIsEnrolledEvent = new GetIsEnrolledEvent();
        getIsEnrolledEvent.f51745g.f212314a = this.f75416i;
        getIsEnrolledEvent.e();
        int i16 = getIsEnrolledEvent.f51746h.f212419a;
        this.f75417m = i16;
        m2.j("MicroMsg.GetIsEnrolledTask", "hy: enrollResult: %d", Integer.valueOf(i16));
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeInt(this.f75417m);
        parcel.writeInt(this.f75416i);
    }

    public JsApiCheckBioEnrollment$GetIsEnrolledTask(Parcel parcel) {
        this.f75413f = null;
        this.f75414g = -1;
        this.f75416i = -1;
        this.f75417m = -1;
        q(parcel);
    }
}
