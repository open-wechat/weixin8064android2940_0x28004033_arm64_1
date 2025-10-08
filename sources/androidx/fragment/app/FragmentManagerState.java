package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

/* loaded from: classes12.dex */
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new u1();

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f6891d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f6892e;

    /* renamed from: f, reason: collision with root package name */
    public BackStackState[] f6893f;

    /* renamed from: g, reason: collision with root package name */
    public int f6894g;

    /* renamed from: h, reason: collision with root package name */
    public String f6895h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f6896i;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f6897m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f6898n;

    public FragmentManagerState() {
        this.f6895h = null;
        this.f6896i = new ArrayList();
        this.f6897m = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeTypedList(this.f6891d);
        parcel.writeStringList(this.f6892e);
        parcel.writeTypedArray(this.f6893f, i16);
        parcel.writeInt(this.f6894g);
        parcel.writeString(this.f6895h);
        parcel.writeStringList(this.f6896i);
        parcel.writeTypedList(this.f6897m);
        parcel.writeTypedList(this.f6898n);
    }

    public FragmentManagerState(Parcel parcel) {
        this.f6895h = null;
        this.f6896i = new ArrayList();
        this.f6897m = new ArrayList();
        this.f6891d = parcel.createTypedArrayList(FragmentState.CREATOR);
        this.f6892e = parcel.createStringArrayList();
        this.f6893f = (BackStackState[]) parcel.createTypedArray(BackStackState.CREATOR);
        this.f6894g = parcel.readInt();
        this.f6895h = parcel.readString();
        this.f6896i = parcel.createStringArrayList();
        this.f6897m = parcel.createTypedArrayList(Bundle.CREATOR);
        this.f6898n = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
    }
}
