package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/media/GetSightParamsIPCTask;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/plugin/appbrand/jsapi/media/GetSightParamsIPCTask$TaskParams;", "Lcom/tencent/mm/plugin/mmsight/SightParams;", "<init>", "()V", "TaskParams", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class GetSightParamsIPCTask implements com.tencent.mm.ipcinvoker.k0 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/media/GetSightParamsIPCTask$TaskParams;", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/media/m1", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes8.dex */
    public static final /* data */ class TaskParams implements Parcelable {
        public static final m1 CREATOR = new m1(null);

        /* renamed from: d, reason: collision with root package name */
        public final int f76786d;

        /* renamed from: e, reason: collision with root package name */
        public final int f76787e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f76788f;

        public TaskParams(int i16, int i17, boolean z16) {
            this.f76786d = i16;
            this.f76787e = i17;
            this.f76788f = z16;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TaskParams)) {
                return false;
            }
            TaskParams taskParams = (TaskParams) obj;
            return this.f76786d == taskParams.f76786d && this.f76787e == taskParams.f76787e && this.f76788f == taskParams.f76788f;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.f76786d) * 31) + Integer.hashCode(this.f76787e)) * 31) + Boolean.hashCode(this.f76788f);
        }

        public String toString() {
            return "TaskParams(sightMode=" + this.f76786d + ", maxDuration=" + this.f76787e + ", isFront=" + this.f76788f + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int i16) {
            kotlin.jvm.internal.o.g(dest, "dest");
            dest.writeInt(this.f76786d);
            dest.writeInt(this.f76787e);
            dest.writeByte(this.f76788f ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        TaskParams data = (TaskParams) obj;
        kotlin.jvm.internal.o.g(data, "data");
        StringBuilder sb6 = new StringBuilder("microMsg_");
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        String string = sb6.toString();
        String str = vj0.b.m() + "microMsg." + string + ".mp4";
        String str2 = vj0.b.m() + "microMsg." + string + ".jpeg";
        int i16 = data.f76786d;
        if (i16 == 2) {
            SightParams sightParams = new SightParams(3, 2);
            sightParams.f140020m = vj0.b.m();
            sightParams.f140019i = "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG;
            return sightParams;
        }
        SightParams sightParams2 = new SightParams(3, 1);
        sightParams2.f140015e = data.f76788f ? 1 : 2;
        sightParams2.f140014d = i16;
        if (sightParams2.f140016f == null) {
            sightParams2.f140016f = new VideoTransPara();
        }
        sightParams2.f140016f.f66757h = data.f76787e;
        sightParams2.f140023p = false;
        sightParams2.a(string, str, str2, mt4.c.d() + "capture" + System.currentTimeMillis() + ResourcesUtils.JPG);
        return sightParams2;
    }
}
