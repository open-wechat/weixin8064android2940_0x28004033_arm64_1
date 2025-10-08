package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.launch.WALaunchParams;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/launch/magicbrush_frame/WAMagicBrushFrameLaunchParams;", "Lcom/tencent/mm/plugin/appbrand/launch/WALaunchParams;", "CREATOR", "com/tencent/mm/plugin/appbrand/launch/magicbrush_frame/x", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class WAMagicBrushFrameLaunchParams extends WALaunchParams {
    public static final x CREATOR = new x(null);

    /* renamed from: i */
    public String f79381i;

    /* renamed from: m */
    public String f79382m;

    public WAMagicBrushFrameLaunchParams(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.f79369d = parcel.readString();
        this.f79370e = parcel.readString();
        this.f79371f = parcel.readInt();
        this.f79372g = parcel.readInt();
        this.f79373h = parcel.readString();
        this.f79381i = parcel.readString();
        this.f79382m = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("WAMagicBrushFrameLaunchParams(username:");
        String str = this.f79369d;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(", appId:");
        String str2 = this.f79370e;
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        sb6.append(", appPath:");
        String str3 = this.f79373h;
        if (str3 == null) {
            str3 = "";
        }
        sb6.append(str3);
        sb6.append(", bizInstanceName:");
        String str4 = this.f79381i;
        if (str4 == null) {
            str4 = "";
        }
        sb6.append(str4);
        sb6.append(", mbServerProcessName:");
        String str5 = this.f79382m;
        sb6.append(str5 != null ? str5 : "");
        sb6.append(')');
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeString(this.f79369d);
        dest.writeString(this.f79370e);
        dest.writeInt(this.f79371f);
        dest.writeInt(this.f79372g);
        dest.writeString(this.f79373h);
        dest.writeString(this.f79381i);
        dest.writeString(this.f79382m);
    }
}
