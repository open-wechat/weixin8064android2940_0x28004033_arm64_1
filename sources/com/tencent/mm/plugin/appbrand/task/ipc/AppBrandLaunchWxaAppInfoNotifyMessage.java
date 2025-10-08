package com.tencent.mm.plugin.appbrand.task.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;
import ge.n;
import hc1.h;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/task/ipc/AppBrandLaunchWxaAppInfoNotifyMessage;", "Lcom/tencent/luggage/sdk/processes/client/LuggageClientProcessMessage;", "Lcom/tencent/mm/plugin/appbrand/k6;", "hc1/j", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AppBrandLaunchWxaAppInfoNotifyMessage extends LuggageClientProcessMessage<k6> {
    public static final Parcelable.Creator<AppBrandLaunchWxaAppInfoNotifyMessage> CREATOR = new h();

    /* renamed from: e, reason: collision with root package name */
    public final String f83844e;

    /* renamed from: f, reason: collision with root package name */
    public final Parcelable f83845f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandLaunchWxaAppInfoNotifyMessage(String appId, Parcelable data) {
        super(appId);
        o.g(appId, "appId");
        o.g(data, "data");
        this.f83844e = appId;
        this.f83845f = data;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    /* renamed from: a, reason: from getter */
    public String getF83844e() {
        return this.f83844e;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    public void b(n nVar) {
        final k6 runtime = (k6) nVar;
        o.g(runtime, "runtime");
        final Parcelable parcelable = this.f83845f;
        m2.j("MicroMsg.ILaunchWxaAppInfoNotify.RuntimeHelper[permission]", "handleIPCNotifyMessage runtime(%s %d), destroyed %b", runtime.f70470m, Integer.valueOf(runtime.f70472o.f72851g), Boolean.valueOf(runtime.q0()));
        if (runtime.q0()) {
            return;
        }
        runtime.Y1(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.launching.e7$$a
            /* JADX WARN: Removed duplicated region for block: B:58:0x0172  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 567
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.e7$$a.run():void");
            }
        });
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f83844e);
        out.writeParcelable(this.f83845f, i16);
    }
}
