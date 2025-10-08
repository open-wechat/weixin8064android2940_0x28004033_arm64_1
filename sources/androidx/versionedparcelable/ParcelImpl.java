package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import p5.a;
import p5.d;
import p5.e;

/* loaded from: classes11.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new a();

    /* renamed from: d, reason: collision with root package name */
    public final e f8083d;

    public ParcelImpl(e eVar) {
        this.f8083d = eVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        new d(parcel).l(this.f8083d);
    }

    public ParcelImpl(Parcel parcel) {
        this.f8083d = new d(parcel).h();
    }
}
