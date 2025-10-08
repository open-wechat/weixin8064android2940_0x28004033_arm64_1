package androidx.appcompat.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
class AppCompatDelegateImpl$PanelFeatureState$SavedState implements Parcelable {
    public static final Parcelable.Creator<AppCompatDelegateImpl$PanelFeatureState$SavedState> CREATOR = new d0();

    /* renamed from: d */
    public int f4926d;

    /* renamed from: e */
    public boolean f4927e;

    /* renamed from: f */
    public Bundle f4928f;

    public static AppCompatDelegateImpl$PanelFeatureState$SavedState a(Parcel parcel, ClassLoader classLoader) {
        AppCompatDelegateImpl$PanelFeatureState$SavedState appCompatDelegateImpl$PanelFeatureState$SavedState = new AppCompatDelegateImpl$PanelFeatureState$SavedState();
        appCompatDelegateImpl$PanelFeatureState$SavedState.f4926d = parcel.readInt();
        boolean z16 = parcel.readInt() == 1;
        appCompatDelegateImpl$PanelFeatureState$SavedState.f4927e = z16;
        if (z16) {
            appCompatDelegateImpl$PanelFeatureState$SavedState.f4928f = parcel.readBundle(classLoader);
        }
        return appCompatDelegateImpl$PanelFeatureState$SavedState;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f4926d);
        parcel.writeInt(this.f4927e ? 1 : 0);
        if (this.f4927e) {
            parcel.writeBundle(this.f4928f);
        }
    }
}
