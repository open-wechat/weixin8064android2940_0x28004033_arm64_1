package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class c0 implements Parcelable.Creator {

    /* renamed from: a */
    public static final t5 f199532a = new t5(new ContentsSchemeResolver(null));

    public c0(b0 b0Var) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return (ContentsSchemeResolver) f199532a.f199873a;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ContentsSchemeResolver[i16];
    }
}
