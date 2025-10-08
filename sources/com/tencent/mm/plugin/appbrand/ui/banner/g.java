package com.tencent.mm.plugin.appbrand.ui.banner;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        MainProcessTask mainProcessTask = new MainProcessTask() { // from class: com.tencent.mm.plugin.appbrand.ui.banner.AppBrandStickyBannerLogic$Watcher

            /* renamed from: f, reason: collision with root package name */
            public String f84360f;

            /* renamed from: g, reason: collision with root package name */
            public String f84361g;

            /* renamed from: h, reason: collision with root package name */
            public int f84362h;

            /* renamed from: i, reason: collision with root package name */
            public static final transient Map f84359i = new HashMap();
            public static final Parcelable.Creator<AppBrandStickyBannerLogic$Watcher> CREATOR = new g();

            @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
            public void q(Parcel parcel2) {
                this.f84360f = parcel2.readString();
                this.f84361g = parcel2.readString();
                this.f84362h = parcel2.readInt();
            }

            @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
            public void v() {
            }

            @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
            public void w() {
                if (x8.K0(this.f84360f)) {
                    return;
                }
                Map map = f84359i;
                synchronized (map) {
                    if (((HashMap) map).containsKey(this.f84360f)) {
                    }
                    HashMap map2 = (HashMap) map;
                    map2.put(this.f84360f, new f(this));
                }
            }

            @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
            public void writeToParcel(Parcel parcel2, int i16) {
                parcel2.writeString(this.f84360f);
                parcel2.writeString(this.f84361g);
                parcel2.writeInt(this.f84362h);
            }
        };
        mainProcessTask.q(parcel);
        return mainProcessTask;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new AppBrandStickyBannerLogic$Watcher[i16];
    }
}
