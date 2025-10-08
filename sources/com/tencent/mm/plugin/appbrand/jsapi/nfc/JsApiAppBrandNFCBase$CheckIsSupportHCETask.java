package com.tencent.mm.plugin.appbrand.jsapi.nfc;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
class JsApiAppBrandNFCBase$CheckIsSupportHCETask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiAppBrandNFCBase$CheckIsSupportHCETask> CREATOR = new g();

    /* renamed from: f, reason: collision with root package name */
    public final h f77521f;

    /* renamed from: g, reason: collision with root package name */
    public int f77522g;

    /* renamed from: h, reason: collision with root package name */
    public String f77523h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f77524i;

    public JsApiAppBrandNFCBase$CheckIsSupportHCETask(h hVar) {
        this(hVar, false);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        super.q(parcel);
        this.f77522g = parcel.readInt();
        this.f77523h = parcel.readString();
        this.f77524i = 1 == parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        super.v();
        r();
        h hVar = this.f77521f;
        if (hVar != null) {
            int i16 = this.f77522g;
            String str = this.f77523h;
            hVar.getClass();
            m2.j("MicroMsg.JsApiAppBrandNFCBase", "checkIsSupport resultCallback errCode: %d, errMsg: %s", Integer.valueOf(i16), str);
            if (i16 == 0) {
                f fVar = hVar.f77531g;
                if (fVar != null) {
                    fVar.onResult(i16, str);
                    return;
                }
                return;
            }
            if (x8.K0(str)) {
                str = "unknown error";
            }
            f fVar2 = hVar.f77531g;
            if (fVar2 != null) {
                fVar2.onResult(i16, str);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        if (!b61.d.b()) {
            this.f77522g = 13000;
            this.f77523h = "not support NFC";
        } else if (!b61.d.a()) {
            this.f77522g = 13002;
            this.f77523h = "not support HCE";
        } else if (!this.f77524i || b61.d.c()) {
            this.f77522g = 0;
            this.f77523h = "support HCE and system NFC switch is opened";
        } else {
            this.f77522g = 13001;
            this.f77523h = "system NFC switch not opened";
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeInt(this.f77522g);
        parcel.writeString(this.f77523h);
        parcel.writeInt(this.f77524i ? 1 : 0);
    }

    public JsApiAppBrandNFCBase$CheckIsSupportHCETask(h hVar, boolean z16) {
        this.f77521f = null;
        this.f77521f = hVar;
        this.f77524i = z16;
    }

    public JsApiAppBrandNFCBase$CheckIsSupportHCETask(Parcel parcel) {
        this.f77521f = null;
        q(parcel);
    }
}
