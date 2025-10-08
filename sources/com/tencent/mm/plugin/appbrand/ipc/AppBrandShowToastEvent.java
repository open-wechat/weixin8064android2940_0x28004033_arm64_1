package com.tencent.mm.plugin.appbrand.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.event.IEvent;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandShowToastEvent;", "Lcom/tencent/mm/sdk/event/IEvent;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AppBrandShowToastEvent extends IEvent implements Parcelable {
    public static final Parcelable.Creator<AppBrandShowToastEvent> CREATOR = new z();

    /* renamed from: g, reason: collision with root package name */
    public final int f73954g;

    /* renamed from: h, reason: collision with root package name */
    public final String f73955h;

    public AppBrandShowToastEvent(int i16, String text) {
        kotlin.jvm.internal.o.g(text, "text");
        this.f73954g = i16;
        this.f73955h = text;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f73954g);
        out.writeString(this.f73955h);
    }
}
