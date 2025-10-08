package od2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.finder.live.view.adapter.FinderLiveWhiteListGroupAdapter$ChatRoomInfo;
import kotlin.jvm.internal.o;
import od2.e9;

/* loaded from: classes.dex */
public final class e9 implements Parcelable.Creator {
    public e9(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(final Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new Parcelable(parcel) { // from class: com.tencent.mm.plugin.finder.live.view.adapter.FinderLiveWhiteListGroupAdapter$ChatRoomInfo
            public static final e9 CREATOR = new e9(null);

            /* renamed from: d, reason: collision with root package name */
            public final String f109789d;

            /* renamed from: e, reason: collision with root package name */
            public final String f109790e;

            {
                o.g(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                this.f109789d = string;
                this.f109790e = string2;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof FinderLiveWhiteListGroupAdapter$ChatRoomInfo)) {
                    return false;
                }
                FinderLiveWhiteListGroupAdapter$ChatRoomInfo finderLiveWhiteListGroupAdapter$ChatRoomInfo = (FinderLiveWhiteListGroupAdapter$ChatRoomInfo) obj;
                return o.b(this.f109789d, finderLiveWhiteListGroupAdapter$ChatRoomInfo.f109789d) && o.b(this.f109790e, finderLiveWhiteListGroupAdapter$ChatRoomInfo.f109790e);
            }

            public int hashCode() {
                String str = this.f109789d;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.f109790e;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return "ChatRoomInfo(username=" + this.f109789d + ", nickname=" + this.f109790e + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel2, int i16) {
                o.g(parcel2, "parcel");
                parcel2.writeString(this.f109789d);
                parcel2.writeString(this.f109790e);
            }
        };
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new FinderLiveWhiteListGroupAdapter$ChatRoomInfo[i16];
    }
}
