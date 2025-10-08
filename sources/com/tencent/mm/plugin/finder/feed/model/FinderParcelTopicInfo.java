package com.tencent.mm.plugin.finder.feed.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import wq4.vr2;

/* loaded from: classes6.dex */
public class FinderParcelTopicInfo implements Parcelable {
    public static final Parcelable.Creator<FinderParcelTopicInfo> CREATOR = new n5();

    /* renamed from: d, reason: collision with root package name */
    public final vr2 f101671d;

    public FinderParcelTopicInfo(vr2 vr2Var) {
        this.f101671d = vr2Var;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        try {
            byte[] byteArray = this.f101671d.toByteArray();
            parcel.writeInt(byteArray.length);
            parcel.writeByteArray(byteArray);
        } catch (IOException unused) {
        }
    }

    public FinderParcelTopicInfo(Parcel parcel) {
        vr2 vr2Var = new vr2();
        this.f101671d = vr2Var;
        byte[] bArr = new byte[parcel.readInt()];
        parcel.readByteArray(bArr);
        try {
            vr2Var.parseFrom(bArr);
        } catch (IOException unused) {
        }
    }
}
