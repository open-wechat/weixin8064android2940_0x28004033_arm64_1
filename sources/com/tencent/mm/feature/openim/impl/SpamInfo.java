package com.tencent.mm.feature.openim.impl;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import q60.f;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/feature/openim/impl/SpamInfo;", "Landroid/os/Parcelable;", "CREATOR", "q60/f", "plugin-comm_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class SpamInfo implements Parcelable {
    public static final f CREATOR = new f(null);

    /* renamed from: d */
    public final int f63371d;

    /* renamed from: e */
    public final String f63372e;

    /* renamed from: f */
    public final byte[] f63373f;

    public SpamInfo(int i16, String str, byte[] bArr) {
        this.f63371d = i16;
        this.f63372e = str;
        this.f63373f = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeInt(this.f63371d);
        parcel.writeString(this.f63372e);
        parcel.writeByteArray(this.f63373f);
    }
}
