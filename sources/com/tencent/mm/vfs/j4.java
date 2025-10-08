package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class j4 implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public static final t5 f199699a = new t5(new NullFileSystem(null));

    public j4(i4 i4Var) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return (NullFileSystem) f199699a.f199873a;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new NullFileSystem[i16];
    }
}
