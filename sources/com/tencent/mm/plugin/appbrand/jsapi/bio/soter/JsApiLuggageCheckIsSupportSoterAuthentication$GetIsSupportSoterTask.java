package com.tencent.mm.plugin.appbrand.jsapi.bio.soter;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
class JsApiLuggageCheckIsSupportSoterAuthentication$GetIsSupportSoterTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiLuggageCheckIsSupportSoterAuthentication$GetIsSupportSoterTask> CREATOR = new h();

    /* renamed from: f, reason: collision with root package name */
    public final l f75427f;

    /* renamed from: g, reason: collision with root package name */
    public final int f75428g;

    /* renamed from: h, reason: collision with root package name */
    public final i f75429h;

    /* renamed from: i, reason: collision with root package name */
    public String f75430i;

    public JsApiLuggageCheckIsSupportSoterAuthentication$GetIsSupportSoterTask(l lVar, int i16, i iVar) {
        this.f75427f = null;
        this.f75428g = -1;
        this.f75430i = "";
        this.f75427f = lVar;
        this.f75428g = i16;
        this.f75429h = iVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        super.q(parcel);
        this.f75430i = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        super.v();
        HashMap map = new HashMap(2);
        map.put("verifyRemote", this.f75430i);
        map.put("nativeSupport", Boolean.valueOf(dd5.a.l()));
        m2.j("MicroMsg.GetIsSupportSoterTask", "hy: nativeSupport:" + dd5.a.l(), null);
        this.f75427f.a(this.f75428g, this.f75429h.r("ok", map));
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        String strB = dd5.a.b();
        this.f75430i = strB;
        m2.j("MicroMsg.GetIsSupportSoterTask", "hy: verifyRemoteStr: %s", strB);
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeString(this.f75430i);
    }

    public JsApiLuggageCheckIsSupportSoterAuthentication$GetIsSupportSoterTask(Parcel parcel) {
        this.f75427f = null;
        this.f75428g = -1;
        this.f75430i = "";
        q(parcel);
    }
}
