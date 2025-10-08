package com.tencent.mm.plugin.game.ui.tab;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import vv2.p3;
import yv2.q;

/* loaded from: classes6.dex */
public class RichGameTabWidget$OpenUrlData implements Parcelable {
    public static final Parcelable.Creator<RichGameTabWidget$OpenUrlData> CREATOR = new q();

    /* renamed from: d, reason: collision with root package name */
    public p3 f133321d;

    public RichGameTabWidget$OpenUrlData(p3 p3Var) {
        new p3();
        this.f133321d = p3Var;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        try {
            p3 p3Var = this.f133321d;
            if (p3Var != null) {
                byte[] byteArray = p3Var.toByteArray();
                if (byteArray == null || byteArray.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(byteArray.length);
                    parcel.writeByteArray(byteArray);
                }
            }
        } catch (Exception unused) {
        }
    }

    public RichGameTabWidget$OpenUrlData(Parcel parcel) {
        this.f133321d = new p3();
        try {
            int i16 = parcel.readInt();
            if (i16 > 0) {
                this.f133321d = new p3();
                byte[] bArr = new byte[i16];
                parcel.readByteArray(bArr);
                this.f133321d.parseFrom(bArr);
            }
        } catch (Exception e16) {
            this.f133321d = null;
            m2.n("RichGameTabWidget", e16, "parse jsApiResponse exception", new Object[0]);
        }
    }
}
