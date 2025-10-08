package com.tencent.mm.vfs;

import android.os.Parcel;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class SingletonSchemeResolver implements SchemeResolver, s5 {
    @Override // com.tencent.mm.vfs.a0
    public Object b(Map map) {
        return this;
    }

    public z7 c(m5 m5Var, z7 z7Var) {
        if (a(m5Var, z7Var) == null) {
            return null;
        }
        return z7Var;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
    }
}
