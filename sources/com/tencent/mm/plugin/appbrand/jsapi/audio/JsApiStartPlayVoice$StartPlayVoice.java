package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.x3;
import gl.d4;
import java.util.HashMap;

/* loaded from: classes8.dex */
class JsApiStartPlayVoice$StartPlayVoice extends MainProcessTask {
    public static final Parcelable.Creator<JsApiStartPlayVoice$StartPlayVoice> CREATOR = new s2();

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.jsapi.j0 f74652f;

    /* renamed from: g, reason: collision with root package name */
    public t8 f74653g;

    /* renamed from: h, reason: collision with root package name */
    public int f74654h;

    /* renamed from: i, reason: collision with root package name */
    public String f74655i;

    /* renamed from: m, reason: collision with root package name */
    public String f74656m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f74657n = false;

    public JsApiStartPlayVoice$StartPlayVoice(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, t8 t8Var, int i16) {
        this.f74652f = j0Var;
        this.f74653g = t8Var;
        this.f74654h = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74655i = parcel.readString();
        this.f74656m = parcel.readString();
        this.f74657n = parcel.readByte() != 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        HashMap map = new HashMap();
        map.put(d4.COL_LOCALID, this.f74655i);
        this.f74653g.a(this.f74654h, this.f74652f.r(this.f74657n ? "fail" : "ok", map));
        t2.f74821h = null;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        x3.h(new r2(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74655i);
        parcel.writeString(this.f74656m);
        parcel.writeByte(this.f74657n ? (byte) 1 : (byte) 0);
    }

    public JsApiStartPlayVoice$StartPlayVoice(Parcel parcel) {
        q(parcel);
    }
}
