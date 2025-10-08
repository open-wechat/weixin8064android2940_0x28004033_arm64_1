package com.tencent.mm.plugin.game.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/game/model/LocalTabCornerSetting;", "Landroid/os/Parcelable;", "plugin-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final /* data */ class LocalTabCornerSetting implements Parcelable {
    public static final Parcelable.Creator<LocalTabCornerSetting> CREATOR = new t2();

    /* renamed from: d */
    public final String f131747d;

    /* renamed from: e */
    public final String f131748e;

    /* renamed from: f */
    public final String f131749f;

    /* renamed from: g */
    public final LocalJumpInfo f131750g;

    public LocalTabCornerSetting(String str, String str2, String str3, LocalJumpInfo localJumpInfo) {
        this.f131747d = str;
        this.f131748e = str2;
        this.f131749f = str3;
        this.f131750g = localJumpInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalTabCornerSetting)) {
            return false;
        }
        LocalTabCornerSetting localTabCornerSetting = (LocalTabCornerSetting) obj;
        return kotlin.jvm.internal.o.b(this.f131747d, localTabCornerSetting.f131747d) && kotlin.jvm.internal.o.b(this.f131748e, localTabCornerSetting.f131748e) && kotlin.jvm.internal.o.b(this.f131749f, localTabCornerSetting.f131749f) && kotlin.jvm.internal.o.b(this.f131750g, localTabCornerSetting.f131750g);
    }

    public int hashCode() {
        String str = this.f131747d;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f131748e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f131749f;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LocalJumpInfo localJumpInfo = this.f131750g;
        return iHashCode3 + (localJumpInfo != null ? localJumpInfo.hashCode() : 0);
    }

    public String toString() {
        return "LocalTabCornerSetting(key=" + this.f131747d + ", iconUrl=" + this.f131748e + ", darkModeIconUrl=" + this.f131749f + ", jumpInfo=" + this.f131750g + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f131747d);
        out.writeString(this.f131748e);
        out.writeString(this.f131749f);
        LocalJumpInfo localJumpInfo = this.f131750g;
        if (localJumpInfo == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            localJumpInfo.writeToParcel(out, i16);
        }
    }
}
