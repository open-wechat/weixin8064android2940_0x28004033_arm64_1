package com.tencent.mm.plugin.appbrand.event;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.event.IEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import z21.a;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/event/StartActivityFromAppBrandEvent;", "Lcom/tencent/mm/sdk/event/IEvent;", "Landroid/os/Parcelable;", "appbrand-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class StartActivityFromAppBrandEvent extends IEvent implements Parcelable {
    public static final Parcelable.Creator<StartActivityFromAppBrandEvent> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    public final Intent f73594g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f73595h;

    public StartActivityFromAppBrandEvent(Intent intent, boolean z16) {
        o.g(intent, "intent");
        this.f73594g = intent;
        this.f73595h = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeParcelable(this.f73594g, i16);
        out.writeInt(this.f73595h ? 1 : 0);
    }
}
