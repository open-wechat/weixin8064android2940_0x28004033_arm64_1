package com.tencent.mm.plugin.appbrand.task.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage;
import com.tencent.mm.plugin.appbrand.k6;
import ee.a;
import ge.n;
import hc1.c;
import hc1.d;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/task/ipc/AppBrandFinishMessage;", "Lcom/tencent/luggage/sdk/processes/client/LuggageClientProcessMessage;", "Lcom/tencent/mm/plugin/appbrand/k6;", "Lee/a;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AppBrandFinishMessage extends LuggageClientProcessMessage<k6> implements a {
    public static final Parcelable.Creator<AppBrandFinishMessage> CREATOR = new c();

    /* renamed from: e, reason: collision with root package name */
    public final String f83838e;

    /* renamed from: f, reason: collision with root package name */
    public final String f83839f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f83840g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandFinishMessage(String appId, String str, boolean z16) {
        super(appId);
        o.g(appId, "appId");
        this.f83838e = appId;
        this.f83839f = str;
        this.f83840g = z16;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    /* renamed from: a, reason: from getter */
    public String getF83838e() {
        return this.f83838e;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    public void b(n nVar) throws InterruptedException {
        k6 runtime = (k6) nVar;
        o.g(runtime, "runtime");
        if (!this.f83840g) {
            runtime.O();
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        runtime.I.add(new d(countDownLatch));
        runtime.O();
        if (countDownLatch.getCount() <= 0) {
            return;
        }
        try {
            countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
        } catch (Exception unused) {
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f83838e);
        out.writeString(this.f83839f);
        out.writeInt(this.f83840g ? 1 : 0);
    }
}
