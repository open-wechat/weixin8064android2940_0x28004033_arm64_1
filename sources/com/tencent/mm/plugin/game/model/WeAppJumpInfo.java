package com.tencent.mm.plugin.game.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/game/model/WeAppJumpInfo;", "Landroid/os/Parcelable;", "plugin-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final /* data */ class WeAppJumpInfo implements Parcelable {
    public static final Parcelable.Creator<WeAppJumpInfo> CREATOR = new z3();

    /* renamed from: d */
    public final String f131758d;

    /* renamed from: e */
    public final String f131759e;

    public WeAppJumpInfo(String str, String str2) {
        this.f131758d = str;
        this.f131759e = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WeAppJumpInfo)) {
            return false;
        }
        WeAppJumpInfo weAppJumpInfo = (WeAppJumpInfo) obj;
        return kotlin.jvm.internal.o.b(this.f131758d, weAppJumpInfo.f131758d) && kotlin.jvm.internal.o.b(this.f131759e, weAppJumpInfo.f131759e);
    }

    public int hashCode() {
        String str = this.f131758d;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f131759e;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "WeAppJumpInfo(appId=" + this.f131758d + ", path=" + this.f131759e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f131758d);
        out.writeString(this.f131759e);
    }
}
