package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\t\b\u0010\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/media/JSApiBizChooseImage$ChooseResult", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessResult;", "<init>", "()V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/media/y1", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class JSApiBizChooseImage$ChooseResult extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final y1 CREATOR = new y1(null);

    /* renamed from: d */
    public int f76789d;

    /* renamed from: e */
    public String f76790e;

    /* renamed from: f */
    public String f76791f;

    public JSApiBizChooseImage$ChooseResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
    public void readParcel(Parcel in6) {
        kotlin.jvm.internal.o.g(in6, "in");
        this.f76789d = in6.readInt();
        this.f76790e = in6.readString();
        this.f76791f = in6.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeInt(this.f76789d);
        dest.writeString(this.f76790e);
        dest.writeString(this.f76791f);
    }

    public JSApiBizChooseImage$ChooseResult(Parcel in6) {
        kotlin.jvm.internal.o.g(in6, "in");
        readParcel(in6);
    }
}
