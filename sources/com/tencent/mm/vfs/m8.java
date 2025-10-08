package com.tencent.mm.vfs;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class m8 implements Parcelable.Creator {

    /* renamed from: a */
    public static final t5 f199765a = new t5(new WcfSchemeResolver(null));

    public m8(l8 l8Var) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return (WcfSchemeResolver) f199765a.f199873a;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WcfSchemeResolver[i16];
    }
}
