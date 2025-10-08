package com.tencent.mm.plugin.gamelife.conversation;

import android.os.Parcel;
import android.os.Parcelable;
import iw2.b0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/gamelife/conversation/GameLifeOutputDataWrapper;", "Landroid/os/Parcelable;", "CREATOR", "iw2/b0", "game-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final /* data */ class GameLifeOutputDataWrapper implements Parcelable {
    public static final b0 CREATOR = new b0(null);

    /* renamed from: d */
    public final String f133530d;

    /* renamed from: e */
    public final String f133531e;

    /* renamed from: f */
    public final String f133532f;

    public GameLifeOutputDataWrapper(String str, String str2, String str3) {
        this.f133530d = str;
        this.f133531e = str2;
        this.f133532f = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameLifeOutputDataWrapper)) {
            return false;
        }
        GameLifeOutputDataWrapper gameLifeOutputDataWrapper = (GameLifeOutputDataWrapper) obj;
        return o.b(this.f133530d, gameLifeOutputDataWrapper.f133530d) && o.b(this.f133531e, gameLifeOutputDataWrapper.f133531e) && o.b(this.f133532f, gameLifeOutputDataWrapper.f133532f);
    }

    public int hashCode() {
        String str = this.f133530d;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f133531e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f133532f;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "GameLifeOutputDataWrapper(sessionId=" + this.f133530d + ", talker=" + this.f133531e + ", selfUsername=" + this.f133532f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.f133530d);
        parcel.writeString(this.f133531e);
        parcel.writeString(this.f133532f);
    }
}
