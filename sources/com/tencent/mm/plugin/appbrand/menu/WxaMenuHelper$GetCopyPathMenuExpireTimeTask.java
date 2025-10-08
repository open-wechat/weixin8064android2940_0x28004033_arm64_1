package com.tencent.mm.plugin.appbrand.menu;

import android.os.Parcel;
import android.os.Parcelable;
import ca1.r2;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;

/* loaded from: classes4.dex */
class WxaMenuHelper$GetCopyPathMenuExpireTimeTask extends MainProcessTask {
    public static final Parcelable.Creator<WxaMenuHelper$GetCopyPathMenuExpireTimeTask> CREATOR = new i1();

    /* renamed from: f, reason: collision with root package name */
    public String f80918f;

    /* renamed from: g, reason: collision with root package name */
    public long f80919g = 0;

    public WxaMenuHelper$GetCopyPathMenuExpireTimeTask(String str) {
        this.f80918f = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f80919g = parcel.readLong();
        this.f80918f = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        Long l16 = r2.INSTANCE.l(this.f80918f, "copypath");
        if (l16 == null) {
            this.f80919g = 0L;
        } else {
            this.f80919g = l16.longValue();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f80919g);
        parcel.writeString(this.f80918f);
    }

    public WxaMenuHelper$GetCopyPathMenuExpireTimeTask(Parcel parcel) {
        q(parcel);
    }
}
