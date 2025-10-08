package com.tencent.mm.plugin.wallet.wecoin.model;

import android.os.Parcel;
import android.os.Parcelable;
import df4.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/wallet/wecoin/model/WecoinEncashKVData;", "Landroid/os/Parcelable;", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class WecoinEncashKVData implements Parcelable {
    public static final Parcelable.Creator<WecoinEncashKVData> CREATOR = new o0();

    /* renamed from: d */
    public final int f169120d;

    /* renamed from: e */
    public final String f169121e;

    /* renamed from: f */
    public final String f169122f;

    public WecoinEncashKVData(int i16, String str, String str2) {
        this.f169120d = i16;
        this.f169121e = str;
        this.f169122f = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        dest.writeInt(this.f169120d);
        dest.writeString(this.f169121e);
        dest.writeString(this.f169122f);
    }
}
