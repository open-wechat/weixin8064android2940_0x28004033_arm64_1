package com.tencent.mm.plugin.game.luggage.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mv2.a;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/game/luggage/model/H5CgiPreloadModel;", "Landroid/os/Parcelable;", "luggage-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final /* data */ class H5CgiPreloadModel implements Parcelable {
    public static final Parcelable.Creator<H5CgiPreloadModel> CREATOR = new a();

    /* renamed from: d */
    public long f131437d;

    /* renamed from: e */
    public long f131438e;

    /* renamed from: f */
    public boolean f131439f;

    /* renamed from: g */
    public String f131440g;

    public H5CgiPreloadModel(long j16, long j17, boolean z16, String str) {
        this.f131437d = j16;
        this.f131438e = j17;
        this.f131439f = z16;
        this.f131440g = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H5CgiPreloadModel)) {
            return false;
        }
        H5CgiPreloadModel h5CgiPreloadModel = (H5CgiPreloadModel) obj;
        return this.f131437d == h5CgiPreloadModel.f131437d && this.f131438e == h5CgiPreloadModel.f131438e && this.f131439f == h5CgiPreloadModel.f131439f && o.b(this.f131440g, h5CgiPreloadModel.f131440g);
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.f131437d) * 31) + Long.hashCode(this.f131438e)) * 31) + Boolean.hashCode(this.f131439f)) * 31;
        String str = this.f131440g;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "H5CgiPreloadModel(timeStamp=" + this.f131437d + ", cgiCostTimeMs=" + this.f131438e + ", isRequestFail=" + this.f131439f + ", cgiResponseStr=" + this.f131440g + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeLong(this.f131437d);
        out.writeLong(this.f131438e);
        out.writeInt(this.f131439f ? 1 : 0);
        out.writeString(this.f131440g);
    }
}
