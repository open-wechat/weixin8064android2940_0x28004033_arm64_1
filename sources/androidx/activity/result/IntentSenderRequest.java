package androidx.activity.result;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes12.dex */
public final class IntentSenderRequest implements Parcelable {
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = new j();

    /* renamed from: d */
    public final IntentSender f4900d;

    /* renamed from: e */
    public final Intent f4901e;

    /* renamed from: f */
    public final int f4902f;

    /* renamed from: g */
    public final int f4903g;

    public IntentSenderRequest(IntentSender intentSender, Intent intent, int i16, int i17) {
        this.f4900d = intentSender;
        this.f4901e = intent;
        this.f4902f = i16;
        this.f4903g = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeParcelable(this.f4900d, i16);
        parcel.writeParcelable(this.f4901e, i16);
        parcel.writeInt(this.f4902f);
        parcel.writeInt(this.f4903g);
    }

    public IntentSenderRequest(Parcel parcel) {
        this.f4900d = (IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader());
        this.f4901e = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f4902f = parcel.readInt();
        this.f4903g = parcel.readInt();
    }
}
