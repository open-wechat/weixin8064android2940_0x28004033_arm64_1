package androidx.activity.result;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes9.dex */
public final class ActivityResult implements Parcelable {
    public static final Parcelable.Creator<ActivityResult> CREATOR = new a();

    /* renamed from: d */
    public final int f4894d;

    /* renamed from: e */
    public final Intent f4895e;

    public ActivityResult(int i16, Intent intent) {
        this.f4894d = i16;
        this.f4895e = intent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("ActivityResult{resultCode=");
        int i16 = this.f4894d;
        sb6.append(i16 != -1 ? i16 != 0 ? String.valueOf(i16) : "RESULT_CANCELED" : "RESULT_OK");
        sb6.append(", data=");
        sb6.append(this.f4895e);
        sb6.append('}');
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f4894d);
        Intent intent = this.f4895e;
        parcel.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(parcel, i16);
        }
    }

    public ActivityResult(Parcel parcel) {
        this.f4894d = parcel.readInt();
        this.f4895e = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
