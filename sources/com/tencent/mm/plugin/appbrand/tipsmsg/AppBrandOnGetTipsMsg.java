package com.tencent.mm.plugin.appbrand.tipsmsg;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage;
import com.tencent.mm.plugin.appbrand.k6;
import ee.h;
import ge.n;
import ic1.a;
import ic1.b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/tipsmsg/AppBrandOnGetTipsMsg;", "Lcom/tencent/luggage/sdk/processes/client/LuggageClientProcessMessage;", "Lcom/tencent/mm/plugin/appbrand/k6;", "Lee/h;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AppBrandOnGetTipsMsg extends LuggageClientProcessMessage<k6> implements h {
    public static final Parcelable.Creator<AppBrandOnGetTipsMsg> CREATOR = new a();

    /* renamed from: e, reason: collision with root package name */
    public final String f84015e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f84016f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f84017g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandOnGetTipsMsg(String appId, ArrayList infoList, boolean z16) {
        super(appId);
        o.g(appId, "appId");
        o.g(infoList, "infoList");
        this.f84015e = appId;
        this.f84016f = infoList;
        this.f84017g = z16;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    /* renamed from: a, reason: from getter */
    public String getF84015e() {
        return this.f84015e;
    }

    @Override // com.tencent.luggage.sdk.processes.client.LuggageClientProcessMessage
    public void b(n nVar) {
        k6 runtime = (k6) nVar;
        o.g(runtime, "runtime");
        runtime.e1(new b(this, runtime));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f84015e);
        ArrayList arrayList = this.f84016f;
        out.writeInt(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            out.writeParcelable((Parcelable) it.next(), i16);
        }
        out.writeInt(this.f84017g ? 1 : 0);
    }
}
