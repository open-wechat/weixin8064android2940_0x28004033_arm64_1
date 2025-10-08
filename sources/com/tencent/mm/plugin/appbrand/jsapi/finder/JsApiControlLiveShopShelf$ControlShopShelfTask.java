package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.feature.finder.live.u4;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.nc;
import wq4.jp1;
import zd2.c6;

/* loaded from: classes.dex */
class JsApiControlLiveShopShelf$ControlShopShelfTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiControlLiveShopShelf$ControlShopShelfTask> CREATOR = new b();

    /* renamed from: f, reason: collision with root package name */
    public final t8 f76361f;

    /* renamed from: g, reason: collision with root package name */
    public final int f76362g;

    /* renamed from: h, reason: collision with root package name */
    public String f76363h;

    /* renamed from: i, reason: collision with root package name */
    public JSONObject f76364i;

    public JsApiControlLiveShopShelf$ControlShopShelfTask(t8 t8Var, JSONObject jSONObject, int i16) {
        this.f76361f = t8Var;
        this.f76362g = i16;
        this.f76364i = jSONObject;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        try {
            this.f76364i = new JSONObject(parcel.readString());
        } catch (JSONException e16) {
            m2.n("JsApiControlLiveShopShelf", e16, "parseFromParcel", new Object[0]);
            this.f76364i = null;
        }
        this.f76363h = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        t8 t8Var = this.f76361f;
        String appId = t8Var.getAppId();
        String str = this.f76363h;
        int i16 = this.f76362g;
        m2.j("JsApiControlLiveShopShelf", "runInClientProcess callback, appId[%s], msg[%s], callbackId[%d], isRunning[%b]", appId, str, Integer.valueOf(i16), Boolean.valueOf(t8Var.isRunning()));
        t8Var.a(i16, this.f76363h);
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        jp1 jp1Var;
        m2.j("JsApiControlLiveShopShelf", "runInMainProcess data = " + this.f76364i.toString(), null);
        String liveId = this.f76364i.optString("liveID");
        if (this.f76364i.optBoolean("open")) {
            ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
            kotlin.jvm.internal.o.g(liveId, "liveId");
            nc ncVar = nc.f334681a;
            zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
            boolean z16 = false;
            Long lValueOf = (x0Var == null || (jp1Var = x0Var.f444317q) == null) ? null : Long.valueOf(jp1Var.getLong(0));
            long jY = ah0.v.Y(liveId);
            if (lValueOf != null && jY == lValueOf.longValue()) {
                c6 c6Var = (c6) ncVar.i(c6.class);
                if (c6Var != null && c6Var.f443648i) {
                    z16 = true;
                }
                if (z16) {
                    com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
                    if (k0Var != null) {
                        k0Var.statusChange(aj0.b.Z1, null);
                    }
                } else {
                    ah0.v.V(u4.f63073d);
                }
            } else {
                m2.e("MicroMsg.FinderLiveFeatureService", "showShoppingList failed, liveId " + liveId + " does not match current liveId " + lValueOf, null);
            }
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76364i.toString());
        parcel.writeString(this.f76363h);
    }

    public JsApiControlLiveShopShelf$ControlShopShelfTask(Parcel parcel) {
        q(parcel);
    }
}
