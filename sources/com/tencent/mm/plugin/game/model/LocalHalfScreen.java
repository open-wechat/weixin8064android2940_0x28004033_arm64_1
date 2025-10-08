package com.tencent.mm.plugin.game.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/game/model/LocalHalfScreen;", "Landroid/os/Parcelable;", "plugin-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final /* data */ class LocalHalfScreen implements Parcelable {
    public static final Parcelable.Creator<LocalHalfScreen> CREATOR = new r2();

    /* renamed from: d */
    public final int f131740d;

    /* renamed from: e */
    public final int f131741e;

    /* renamed from: f */
    public final float f131742f;

    public LocalHalfScreen(int i16, int i17, float f16) {
        this.f131740d = i16;
        this.f131741e = i17;
        this.f131742f = f16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalHalfScreen)) {
            return false;
        }
        LocalHalfScreen localHalfScreen = (LocalHalfScreen) obj;
        return this.f131740d == localHalfScreen.f131740d && this.f131741e == localHalfScreen.f131741e && Float.compare(this.f131742f, localHalfScreen.f131742f) == 0;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f131740d) * 31) + Integer.hashCode(this.f131741e)) * 31) + Float.hashCode(this.f131742f);
    }

    public String toString() {
        return "LocalHalfScreen(type=" + this.f131740d + ", screenHeightDp=" + this.f131741e + ", screenHeightPercent=" + this.f131742f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f131740d);
        out.writeInt(this.f131741e);
        out.writeFloat(this.f131742f);
    }
}
