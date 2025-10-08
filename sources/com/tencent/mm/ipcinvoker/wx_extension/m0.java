package com.tencent.mm.ipcinvoker.wx_extension;

import android.os.Parcel;

/* loaded from: classes11.dex */
public class m0 implements com.tencent.mm.ipcinvoker.extension.a {
    @Override // com.tencent.mm.ipcinvoker.extension.a
    public boolean a(Object obj) {
        return obj instanceof Parcel;
    }

    @Override // com.tencent.mm.ipcinvoker.extension.a
    public Object b(Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.setDataPosition(0);
        parcelObtain.appendFrom(parcel, parcel.dataPosition(), parcel.readInt());
        parcelObtain.setDataPosition(0);
        return parcelObtain;
    }

    @Override // com.tencent.mm.ipcinvoker.extension.a
    public void c(Object obj, Parcel parcel) {
        Parcel parcel2 = (Parcel) obj;
        parcel2.setDataPosition(0);
        parcel.writeInt(parcel2.dataSize());
        parcel.appendFrom(parcel2, 0, parcel2.dataSize());
    }

    @Override // com.tencent.mm.ipcinvoker.extension.a
    public String getName() {
        return m0.class.getName();
    }
}
