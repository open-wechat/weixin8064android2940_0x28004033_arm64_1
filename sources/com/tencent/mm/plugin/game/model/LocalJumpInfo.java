package com.tencent.mm.plugin.game.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/game/model/LocalJumpInfo;", "Landroid/os/Parcelable;", "plugin-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final /* data */ class LocalJumpInfo implements Parcelable {
    public static final Parcelable.Creator<LocalJumpInfo> CREATOR = new s2();

    /* renamed from: d */
    public final int f131743d;

    /* renamed from: e */
    public final String f131744e;

    /* renamed from: f */
    public final WeAppJumpInfo f131745f;

    /* renamed from: g */
    public final LocalHalfScreen f131746g;

    public LocalJumpInfo(int i16, String str, WeAppJumpInfo weAppJumpInfo, LocalHalfScreen localHalfScreen) {
        this.f131743d = i16;
        this.f131744e = str;
        this.f131745f = weAppJumpInfo;
        this.f131746g = localHalfScreen;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalJumpInfo)) {
            return false;
        }
        LocalJumpInfo localJumpInfo = (LocalJumpInfo) obj;
        return this.f131743d == localJumpInfo.f131743d && kotlin.jvm.internal.o.b(this.f131744e, localJumpInfo.f131744e) && kotlin.jvm.internal.o.b(this.f131745f, localJumpInfo.f131745f) && kotlin.jvm.internal.o.b(this.f131746g, localJumpInfo.f131746g);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f131743d) * 31;
        String str = this.f131744e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        WeAppJumpInfo weAppJumpInfo = this.f131745f;
        int iHashCode3 = (iHashCode2 + (weAppJumpInfo == null ? 0 : weAppJumpInfo.hashCode())) * 31;
        LocalHalfScreen localHalfScreen = this.f131746g;
        return iHashCode3 + (localHalfScreen != null ? localHalfScreen.hashCode() : 0);
    }

    public String toString() {
        return "LocalJumpInfo(jumpType=" + this.f131743d + ", jumpUrl=" + this.f131744e + ", weAppJumpInfo=" + this.f131745f + ", halfScreen=" + this.f131746g + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f131743d);
        out.writeString(this.f131744e);
        WeAppJumpInfo weAppJumpInfo = this.f131745f;
        if (weAppJumpInfo == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            weAppJumpInfo.writeToParcel(out, i16);
        }
        LocalHalfScreen localHalfScreen = this.f131746g;
        if (localHalfScreen == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            localHalfScreen.writeToParcel(out, i16);
        }
    }
}
