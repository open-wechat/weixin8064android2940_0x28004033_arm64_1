package com.tencent.mm.plugin.appbrand.jsapi.bio.soter;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes.dex */
class JsApiLuggageCheckBioEnrollment$GetIsEnrolledTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiLuggageCheckBioEnrollment$GetIsEnrolledTask> CREATOR = new f();

    /* renamed from: f, reason: collision with root package name */
    public final l f75422f;

    /* renamed from: g, reason: collision with root package name */
    public final int f75423g;

    /* renamed from: h, reason: collision with root package name */
    public final g f75424h;

    /* renamed from: i, reason: collision with root package name */
    public int f75425i;

    /* renamed from: m, reason: collision with root package name */
    public int f75426m;

    public JsApiLuggageCheckBioEnrollment$GetIsEnrolledTask(l lVar, int i16, int i17, g gVar) {
        this.f75422f = null;
        this.f75423g = -1;
        this.f75426m = -1;
        this.f75422f = lVar;
        this.f75423g = i16;
        this.f75424h = gVar;
        this.f75425i = i17;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        super.q(parcel);
        this.f75426m = parcel.readInt();
        this.f75425i = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        super.v();
        HashMap map = new HashMap(2);
        map.put("isEnrolled", Boolean.valueOf(this.f75426m == 1));
        int i16 = this.f75426m;
        g gVar = this.f75424h;
        int i17 = this.f75423g;
        l lVar = this.f75422f;
        if (i16 == 0) {
            lVar.a(i17, gVar.r("ok", map));
        } else if (i16 == -1) {
            lVar.a(i17, gVar.r("fail not support", map));
        } else if (i16 == 1) {
            lVar.a(i17, gVar.r("ok", map));
        } else {
            lVar.a(i17, gVar.r("fail unknown error", map));
        }
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        Context context = g.f75433h;
        int i16 = 1;
        if (this.f75425i != 1) {
            i16 = -1;
        } else if (!dd5.a.p(context)) {
            i16 = 0;
        }
        this.f75426m = i16;
        m2.j("MicroMsg.GetIsEnrolledTask", "hy: enrollResult: %d", Integer.valueOf(i16));
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeInt(this.f75426m);
        parcel.writeInt(this.f75425i);
    }

    public JsApiLuggageCheckBioEnrollment$GetIsEnrolledTask(Parcel parcel) {
        this.f75422f = null;
        this.f75423g = -1;
        this.f75425i = -1;
        this.f75426m = -1;
        q(parcel);
    }
}
