package cd3;

import android.os.Parcel;
import android.os.Parcelable;
import cd3.n0;
import com.tencent.mm.plugin.normsg.utils.ScreenRecordDetector$ScreenRecordInfo;

/* loaded from: classes.dex */
public class n0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(final Parcel parcel) {
        return new Parcelable(parcel) { // from class: com.tencent.mm.plugin.normsg.utils.ScreenRecordDetector$ScreenRecordInfo
            public static final Parcelable.Creator<ScreenRecordDetector$ScreenRecordInfo> CREATOR = new n0();

            /* renamed from: d, reason: collision with root package name */
            public final int f143594d;

            /* renamed from: e, reason: collision with root package name */
            public final String f143595e;

            /* renamed from: f, reason: collision with root package name */
            public final long f143596f;

            {
                this.f143594d = parcel.readInt();
                this.f143595e = parcel.readString();
                this.f143596f = parcel.readLong();
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel2, int i16) {
                parcel2.writeInt(this.f143594d);
                parcel2.writeString(this.f143595e);
                parcel2.writeLong(this.f143596f);
            }
        };
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ScreenRecordDetector$ScreenRecordInfo[i16];
    }
}
