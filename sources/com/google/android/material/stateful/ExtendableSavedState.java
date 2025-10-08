package com.google.android.material.stateful;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.customview.view.AbsSavedState;
import da.a;
import t0.n;

/* loaded from: classes11.dex */
public class ExtendableSavedState extends AbsSavedState {
    public static final Parcelable.Creator<ExtendableSavedState> CREATOR = new a();

    /* renamed from: f, reason: collision with root package name */
    public final n f26167f;

    public ExtendableSavedState(Parcelable parcelable) {
        super(parcelable);
        this.f26167f = new n();
    }

    public String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f26167f + "}";
    }

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeParcelable(this.f6787d, i16);
        n nVar = this.f26167f;
        int i17 = nVar.f360074f;
        parcel.writeInt(i17);
        String[] strArr = new String[i17];
        Bundle[] bundleArr = new Bundle[i17];
        for (int i18 = 0; i18 < i17; i18++) {
            strArr[i18] = (String) nVar.h(i18);
            bundleArr[i18] = (Bundle) nVar.j(i18);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public ExtendableSavedState(Parcel parcel, ClassLoader classLoader, a aVar) {
        super(parcel, classLoader);
        int i16 = parcel.readInt();
        String[] strArr = new String[i16];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[i16];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f26167f = new n(i16);
        for (int i17 = 0; i17 < i16; i17++) {
            this.f26167f.put(strArr[i17], bundleArr[i17]);
        }
    }
}
