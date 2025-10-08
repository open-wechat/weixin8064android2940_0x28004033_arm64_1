package com.tencent.mm.plugin.appbrand.task.ipc;

import android.app.Activity;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.luggage.sdk.processes.c;
import com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.ui.l8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import com.tencent.xweb.z2;
import hc1.e;
import hc1.f;
import hc1.g;
import iw1.d0;
import iw1.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.f0;
import rd5.t0;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/task/ipc/AppBrandKillByClientMessage;", "Lcom/tencent/luggage/sdk/processes/client/LuggageClientProcessMessage;", "Lcom/tencent/mm/plugin/appbrand/k6;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AppBrandKillByClientMessage extends LuggageClientProcessMessage<k6> {
    public static final Parcelable.Creator<AppBrandKillByClientMessage> CREATOR = new e();

    /* renamed from: e */
    public final String f83841e;

    /* renamed from: f */
    public final int f83842f;

    /* renamed from: g */
    public final c f83843g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandKillByClientMessage(String appId, int i16) {
        super(appId);
        o.g(appId, "appId");
        this.f83841e = appId;
        this.f83842f = i16;
        this.f83843g = c.values()[i16];
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    /* renamed from: a, reason: from getter */
    public String getF83841e() {
        return this.f83841e;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    /* renamed from: c */
    public void b(k6 runtime) {
        o.g(runtime, "runtime");
        if (!o.b(Looper.getMainLooper(), Looper.myLooper())) {
            ((t0) t0.f344539d).B(new f(this, runtime));
            return;
        }
        f0 f0Var = null;
        m2.j("MicroMsg.AppBrandKillByClientMessage", "runInLuggageProcess killType:" + this.f83843g + ", web-kernel:" + WebView.getCurrentModuleWebCoreType(), null);
        int iOrdinal = this.f83843g.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 3) {
                z2.c(true);
                d(runtime);
                return;
            } else {
                if (iOrdinal != 4) {
                    d(runtime);
                    return;
                }
                Activity activityU = runtime.U();
                if (activityU != null) {
                    activityU.finish();
                    return;
                }
                return;
            }
        }
        z2.c(true);
        if (((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_account_expired_enable, false)) {
            d(runtime);
            return;
        }
        Activity activityU2 = runtime.U();
        if (activityU2 != null) {
            l8.f84617a.a(activityU2);
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            d(runtime);
        }
    }

    public final void d(k6 k6Var) {
        m2.j("MicroMsg.AppBrandKillByClientMessage", "silentKill runtime:" + k6Var.f70470m, null);
        k6Var.f2(g.f260509d);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f83841e);
        out.writeInt(this.f83842f);
    }
}
