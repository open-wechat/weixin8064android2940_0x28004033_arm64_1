package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes.dex */
class JsApiStartChannelsLive$StartChannelsLiveTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiStartChannelsLive$StartChannelsLiveTask> CREATOR = new f1();

    /* renamed from: f, reason: collision with root package name */
    public final t8 f76398f;

    /* renamed from: g, reason: collision with root package name */
    public final int f76399g;

    /* renamed from: h, reason: collision with root package name */
    public String f76400h;

    /* renamed from: i, reason: collision with root package name */
    public final JSONObject f76401i;

    public JsApiStartChannelsLive$StartChannelsLiveTask(t8 t8Var, int i16, JSONObject jSONObject) {
        this.f76398f = t8Var;
        this.f76399g = i16;
        this.f76401i = jSONObject;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f76400h = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        this.f76398f.a(this.f76399g, this.f76400h);
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        t8 t8Var = this.f76398f;
        Context context = t8Var != null ? t8Var.getContext() : null;
        if (context == null) {
            context = a3.f181960a;
        }
        JSONObject jSONObject = this.f76401i;
        if (jSONObject != null) {
            m2.j("JsApiStartChannelsLive", "runInMainProcess data:%s", jSONObject.toString());
            String finderUsername = jSONObject.optString("finderUsername", "");
            if (!x8.K0(finderUsername)) {
                ((u12.h) ((m00.g0) bv4.n0.c(m00.g0.class))).getClass();
                kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
                if (!k12.b.f285577e.H1(finderUsername)) {
                    m2.j("JsApiStartChannelsLive", "not isMasterAccount", null);
                    c();
                    return;
                }
            }
        }
        ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Na(context, "", 10);
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76400h);
    }

    public JsApiStartChannelsLive$StartChannelsLiveTask(Parcel parcel) {
        q(parcel);
    }
}
