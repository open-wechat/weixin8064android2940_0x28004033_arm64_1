package com.tencent.mm.plugin.setting.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.event.IEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lp3.m0;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/setting/model/ShowMuteModeToastEvent;", "Lcom/tencent/mm/sdk/event/IEvent;", "Landroid/os/Parcelable;", "setting-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class ShowMuteModeToastEvent extends IEvent implements Parcelable {
    public static final Parcelable.Creator<ShowMuteModeToastEvent> CREATOR = new m0();

    /* renamed from: g, reason: collision with root package name */
    public final int f150678g;

    public ShowMuteModeToastEvent(int i16) {
        this.f150678g = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f150678g);
    }
}
