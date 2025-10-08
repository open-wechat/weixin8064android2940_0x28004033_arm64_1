package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class n2 implements Parcelable.Creator {

    /* renamed from: a */
    public static final t5 f199766a = new t5(new FileSchemeResolver(null));

    public n2(m2 m2Var) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return (FileSchemeResolver) f199766a.f199873a;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new FileSchemeResolver[i16];
    }
}
