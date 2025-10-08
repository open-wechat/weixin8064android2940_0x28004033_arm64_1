package sw2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveStartInfoPayload;
import kotlin.jvm.internal.o;
import sw2.m;

/* loaded from: classes.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        final String string = parcel.readString();
        final String string2 = parcel.readString();
        final String string3 = parcel.readString();
        final long j16 = parcel.readLong();
        final String string4 = parcel.readString();
        return new Parcelable(string, string2, string3, j16, string4) { // from class: com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveStartInfoPayload
            public static final Parcelable.Creator<GameLiveAppbrandEventService$LiveStartInfoPayload> CREATOR = new m();

            /* renamed from: d, reason: collision with root package name */
            public final String f133597d;

            /* renamed from: e, reason: collision with root package name */
            public final String f133598e;

            /* renamed from: f, reason: collision with root package name */
            public final String f133599f;

            /* renamed from: g, reason: collision with root package name */
            public final long f133600g;

            /* renamed from: h, reason: collision with root package name */
            public final String f133601h;

            {
                this.f133597d = string;
                this.f133598e = string2;
                this.f133599f = string3;
                this.f133600g = j16;
                this.f133601h = string4;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof GameLiveAppbrandEventService$LiveStartInfoPayload)) {
                    return false;
                }
                GameLiveAppbrandEventService$LiveStartInfoPayload gameLiveAppbrandEventService$LiveStartInfoPayload = (GameLiveAppbrandEventService$LiveStartInfoPayload) obj;
                return o.b(this.f133597d, gameLiveAppbrandEventService$LiveStartInfoPayload.f133597d) && o.b(this.f133598e, gameLiveAppbrandEventService$LiveStartInfoPayload.f133598e) && o.b(this.f133599f, gameLiveAppbrandEventService$LiveStartInfoPayload.f133599f) && this.f133600g == gameLiveAppbrandEventService$LiveStartInfoPayload.f133600g && o.b(this.f133601h, gameLiveAppbrandEventService$LiveStartInfoPayload.f133601h);
            }

            public int hashCode() {
                String str = this.f133597d;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.f133598e;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.f133599f;
                int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Long.hashCode(this.f133600g)) * 31;
                String str4 = this.f133601h;
                return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
            }

            public String toString() {
                return "LiveStartInfoPayload(nickname=" + this.f133597d + ", headerUrl=" + this.f133598e + ", joinLiveTips=" + this.f133599f + ", liveId=" + this.f133600g + ", finderUsrName=" + this.f133601h + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel out, int i16) {
                o.g(out, "out");
                out.writeString(this.f133597d);
                out.writeString(this.f133598e);
                out.writeString(this.f133599f);
                out.writeLong(this.f133600g);
                out.writeString(this.f133601h);
            }
        };
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GameLiveAppbrandEventService$LiveStartInfoPayload[i16];
    }
}
