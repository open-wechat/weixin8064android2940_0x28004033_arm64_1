package c4;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes12.dex */
public class r implements Parcelable.ClassLoaderCreator {

    /* renamed from: a, reason: collision with root package name */
    public final s f19479a;

    public r(s sVar) {
        this.f19479a = sVar;
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return this.f19479a.createFromParcel(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return this.f19479a.newArray(i16);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return this.f19479a.createFromParcel(parcel, classLoader);
    }
}
