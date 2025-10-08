package com.tencent.mm.plugin.appbrand.jsapi.bio.soter;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.autogen.events.GetIsSupportSoterEvent;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes.dex */
class JsApiCheckIsSupportSoterAuthentication$GetIsSupportSoterTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiCheckIsSupportSoterAuthentication$GetIsSupportSoterTask> CREATOR = new d();

    /* renamed from: f, reason: collision with root package name */
    public final l f75418f;

    /* renamed from: g, reason: collision with root package name */
    public final int f75419g;

    /* renamed from: h, reason: collision with root package name */
    public final e f75420h;

    /* renamed from: i, reason: collision with root package name */
    public int f75421i;

    public JsApiCheckIsSupportSoterAuthentication$GetIsSupportSoterTask(l lVar, int i16, e eVar) {
        this.f75418f = null;
        this.f75419g = -1;
        this.f75421i = 0;
        this.f75418f = lVar;
        this.f75419g = i16;
        this.f75420h = eVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        super.q(parcel);
        this.f75421i = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        super.v();
        HashMap map = new HashMap(2);
        map.put("supportMode", a.b(this.f75421i));
        this.f75418f.a(this.f75419g, this.f75420h.r("ok", map));
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        GetIsSupportSoterEvent getIsSupportSoterEvent = new GetIsSupportSoterEvent();
        getIsSupportSoterEvent.e();
        int i16 = getIsSupportSoterEvent.f51748g.f212601a;
        this.f75421i = i16;
        m2.j("MicroMsg.GetIsSupportSoterTask", "hy: supportMode: %d", Integer.valueOf(i16));
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeInt(this.f75421i);
    }

    public JsApiCheckIsSupportSoterAuthentication$GetIsSupportSoterTask(Parcel parcel) {
        this.f75418f = null;
        this.f75419g = -1;
        this.f75421i = 0;
        q(parcel);
    }
}
