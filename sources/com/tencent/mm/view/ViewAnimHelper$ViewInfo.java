package com.tencent.mm.view;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import s65.l6;

/* loaded from: classes3.dex */
public class ViewAnimHelper$ViewInfo implements Parcelable {
    public static final Parcelable.Creator<ViewAnimHelper$ViewInfo> CREATOR = new l6();

    /* renamed from: d */
    public final Rect f200172d;

    public ViewAnimHelper$ViewInfo(Rect rect) {
        Rect rect2 = new Rect();
        this.f200172d = rect2;
        rect2.set(rect);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeParcelable(this.f200172d, i16);
    }

    public ViewAnimHelper$ViewInfo(Parcel parcel) {
        this.f200172d = new Rect();
        this.f200172d = (Rect) parcel.readParcelable(Rect.class.getClassLoader());
    }
}
