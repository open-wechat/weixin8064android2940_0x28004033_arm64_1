package com.tencent.mm.advertise.cgi;

import android.os.Parcel;
import android.os.Parcelable;
import fj.g;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/advertise/cgi/MagicAdIPCCgiCallbackData;", "Landroid/os/Parcelable;", "ad-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final /* data */ class MagicAdIPCCgiCallbackData implements Parcelable {
    public static final Parcelable.Creator<MagicAdIPCCgiCallbackData> CREATOR = new g();

    /* renamed from: d */
    public final boolean f50501d;

    /* renamed from: e */
    public final byte[] f50502e;

    /* renamed from: f */
    public final Integer f50503f;

    public MagicAdIPCCgiCallbackData(boolean z16, byte[] bArr, Integer num) {
        this.f50501d = z16;
        this.f50502e = bArr;
        this.f50503f = num;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!o.b(MagicAdIPCCgiCallbackData.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        o.e(obj, "null cannot be cast to non-null type com.tencent.mm.advertise.cgi.MagicAdIPCCgiCallbackData");
        MagicAdIPCCgiCallbackData magicAdIPCCgiCallbackData = (MagicAdIPCCgiCallbackData) obj;
        if (this.f50501d != magicAdIPCCgiCallbackData.f50501d || !o.b(this.f50503f, magicAdIPCCgiCallbackData.f50503f)) {
            return false;
        }
        byte[] bArr = magicAdIPCCgiCallbackData.f50502e;
        byte[] bArr2 = this.f50502e;
        if (bArr2 != null) {
            if (bArr == null || !Arrays.equals(bArr2, bArr)) {
                return false;
            }
        } else if (bArr != null) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f50501d) * 31;
        Integer num = this.f50503f;
        int iIntValue = (iHashCode + (num != null ? num.intValue() : 0)) * 31;
        byte[] bArr = this.f50502e;
        return iIntValue + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public String toString() {
        return "MagicAdIPCCgiCallbackData(success=" + this.f50501d + ", adsResult=" + Arrays.toString(this.f50502e) + ", errCode=" + this.f50503f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        int iIntValue;
        o.g(out, "out");
        out.writeInt(this.f50501d ? 1 : 0);
        out.writeByteArray(this.f50502e);
        Integer num = this.f50503f;
        if (num == null) {
            iIntValue = 0;
        } else {
            out.writeInt(1);
            iIntValue = num.intValue();
        }
        out.writeInt(iIntValue);
    }

    public /* synthetic */ MagicAdIPCCgiCallbackData(boolean z16, byte[] bArr, Integer num, int i16, i iVar) {
        this((i16 & 1) != 0 ? true : z16, (i16 & 2) != 0 ? null : bArr, (i16 & 4) != 0 ? null : num);
    }
}
