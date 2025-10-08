package com.tencent.mm.ipcinvoker.extension;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.v0;
import java.util.Map;

/* loaded from: classes10.dex */
public class o implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        XParcelableWrapper xParcelableWrapper = new XParcelableWrapper(null);
        if (parcel.readInt() == 1) {
            String string = parcel.readString();
            Map map = v0.f64408a;
            s.e.a(ze0.c.d(string, m.class));
        }
        return xParcelableWrapper;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new XParcelableWrapper[i16];
    }
}
