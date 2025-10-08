package com.tencent.mm.plugin.appbrand.ui.banner;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;

/* loaded from: classes.dex */
public class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        MainProcessTask mainProcessTask = new MainProcessTask() { // from class: com.tencent.mm.plugin.appbrand.ui.banner.AppBrandStickyBannerLogic$OperateTask
            public static final Parcelable.Creator<AppBrandStickyBannerLogic$OperateTask> CREATOR = new e();

            /* renamed from: f, reason: collision with root package name */
            public int f84354f = 0;

            /* renamed from: g, reason: collision with root package name */
            public boolean f84355g;

            /* renamed from: h, reason: collision with root package name */
            public String f84356h;

            /* renamed from: i, reason: collision with root package name */
            public int f84357i;

            /* renamed from: m, reason: collision with root package name */
            public String f84358m;

            @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
            public void q(Parcel parcel2) {
                this.f84354f = parcel2.readInt();
                this.f84355g = parcel2.readByte() != 0;
                this.f84356h = parcel2.readString();
                this.f84357i = parcel2.readInt();
                this.f84358m = parcel2.readString();
            }

            @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
            public void w() {
                if (this.f84354f != 1) {
                    return;
                }
                this.f84355g = false;
                c();
            }

            @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
            public void writeToParcel(Parcel parcel2, int i16) {
                super.writeToParcel(parcel2, i16);
                parcel2.writeInt(this.f84354f);
                parcel2.writeByte(this.f84355g ? (byte) 1 : (byte) 0);
                parcel2.writeString(this.f84356h);
                parcel2.writeInt(this.f84357i);
                parcel2.writeString(this.f84358m);
            }
        };
        mainProcessTask.q(parcel);
        return mainProcessTask;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandStickyBannerLogic$OperateTask[i16];
    }
}
