package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\t\b\u0010\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/PublishTextStatusResult;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessResult;", "<init>", "()V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/cf", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PublishTextStatusResult extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final cf CREATOR = new cf(null);

    /* renamed from: d */
    public int f74241d;

    /* renamed from: e */
    public String f74242e;

    /* renamed from: f */
    public byte[] f74243f;

    public PublishTextStatusResult() {
        this.f74242e = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
    public void readParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.f74241d = parcel.readInt();
        this.f74242e = parcel.readString();
        int i16 = parcel.readInt();
        if (i16 == 0) {
            this.f74243f = null;
            return;
        }
        byte[] bArr = new byte[i16];
        parcel.readByteArray(bArr);
        this.f74243f = bArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeInt(this.f74241d);
        dest.writeString(this.f74242e);
        byte[] bArr = this.f74243f;
        int length = bArr != null ? bArr.length : 0;
        dest.writeInt(length);
        if (length != 0) {
            dest.writeByteArray(this.f74243f);
        }
    }

    public PublishTextStatusResult(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.f74242e = "";
        readParcel(parcel);
    }
}
