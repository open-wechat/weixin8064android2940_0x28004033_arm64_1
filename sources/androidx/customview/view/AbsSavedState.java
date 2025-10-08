package androidx.customview.view;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public abstract class AbsSavedState implements Parcelable {

    /* renamed from: d */
    public final Parcelable f6787d;

    /* renamed from: e */
    public static final AbsSavedState f6786e = new AbsSavedState() { // from class: androidx.customview.view.AbsSavedState.1
    };
    public static final Parcelable.Creator<AbsSavedState> CREATOR = new a();

    /* renamed from: androidx.customview.view.AbsSavedState$1 */
    public static class AnonymousClass1 extends AbsSavedState {
    }

    public AbsSavedState(AnonymousClass1 anonymousClass1) {
        this.f6787d = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeParcelable(this.f6787d, i16);
    }

    public AbsSavedState(Parcelable parcelable) {
        if (parcelable != null) {
            this.f6787d = parcelable == f6786e ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbsSavedState(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f6787d = parcelable == null ? f6786e : parcelable;
    }
}
