package com.tencent.mm.plugin.appbrand.jsapi.bio.face;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.autogen.events.GetIsSupportFaceEvent;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.m2;
import dl.cg;
import java.util.HashMap;

/* loaded from: classes.dex */
class JsApiCheckIsSupportFaceDetect$GetIsSupportFaceTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiCheckIsSupportFaceDetect$GetIsSupportFaceTask> CREATOR = new a();

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f75395f;

    /* renamed from: g, reason: collision with root package name */
    public final int f75396g;

    /* renamed from: h, reason: collision with root package name */
    public final b f75397h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f75398i;

    /* renamed from: m, reason: collision with root package name */
    public int f75399m;

    /* renamed from: n, reason: collision with root package name */
    public String f75400n;

    /* renamed from: o, reason: collision with root package name */
    public int f75401o;

    public JsApiCheckIsSupportFaceDetect$GetIsSupportFaceTask(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, b bVar) {
        this.f75395f = null;
        this.f75396g = -1;
        this.f75398i = false;
        this.f75399m = -1;
        this.f75400n = "not returned";
        this.f75401o = -1;
        this.f75395f = lVar;
        this.f75396g = i16;
        this.f75397h = bVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        super.q(parcel);
        this.f75398i = parcel.readByte() != 0;
        this.f75399m = parcel.readInt();
        this.f75400n = parcel.readString();
        this.f75401o = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        super.v();
        HashMap map = new HashMap(3);
        map.put("errCode", Integer.valueOf(this.f75399m));
        map.put("libVersionCode", Integer.valueOf(this.f75401o));
        int i16 = this.f75399m;
        b bVar = this.f75397h;
        int i17 = this.f75396g;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75395f;
        if (i16 == 0) {
            lVar.a(i17, bVar.r("ok", map));
        } else {
            lVar.a(i17, bVar.r("fail " + this.f75400n, map));
        }
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        GetIsSupportFaceEvent getIsSupportFaceEvent = new GetIsSupportFaceEvent();
        getIsSupportFaceEvent.e();
        cg cgVar = getIsSupportFaceEvent.f51747g;
        boolean z16 = cgVar.f212493a;
        this.f75398i = z16;
        this.f75399m = cgVar.f212494b;
        this.f75400n = cgVar.f212495c;
        this.f75401o = cgVar.f212496d;
        m2.j("MicroMsg.GetIsSupportFaceTask", "hy: is support: %b, errCode: %d, errMsg: %s, ilbVersion: %d", Boolean.valueOf(z16), Integer.valueOf(this.f75399m), this.f75400n, Integer.valueOf(this.f75401o));
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeByte(this.f75398i ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f75399m);
        parcel.writeString(this.f75400n);
        parcel.writeInt(this.f75401o);
    }

    public JsApiCheckIsSupportFaceDetect$GetIsSupportFaceTask(Parcel parcel) {
        this.f75395f = null;
        this.f75396g = -1;
        this.f75398i = false;
        this.f75399m = -1;
        this.f75400n = "not returned";
        this.f75401o = -1;
        q(parcel);
    }
}
