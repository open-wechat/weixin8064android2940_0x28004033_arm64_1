package com.tencent.mm.ipcinvoker.extension;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public class d implements a {
    @Override // com.tencent.mm.ipcinvoker.extension.a
    public boolean a(Object obj) {
        return obj instanceof Parcelable;
    }

    @Override // com.tencent.mm.ipcinvoker.extension.a
    public Object b(Parcel parcel) {
        return parcel.readParcelable(d.class.getClassLoader());
    }

    @Override // com.tencent.mm.ipcinvoker.extension.a
    public void c(Object obj, Parcel parcel) {
        parcel.writeParcelable((Parcelable) obj, 0);
    }

    @Override // com.tencent.mm.ipcinvoker.extension.a
    public String getName() {
        return d.class.getName();
    }
}
