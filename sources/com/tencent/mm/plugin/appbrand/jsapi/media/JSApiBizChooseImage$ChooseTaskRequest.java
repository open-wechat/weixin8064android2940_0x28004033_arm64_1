package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import kotlin.Metadata;

@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 #2\u00020\u0001:\u0001$B%\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0019\u00a2\u0006\u0004\b \u0010!B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b \u0010\"J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016R\"\u0010\u0012\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\r\u0010\u0011R\"\u0010\u0018\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0013\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001a\u0010\u001e\u00a8\u0006%"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/media/JSApiBizChooseImage$ChooseTaskRequest", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "Ljava/lang/Class;", "Lcom/tencent/mm/plugin/appbrand/jsapi/media/c2;", "getTaskClass", "Landroid/os/Parcel;", "parcel", "", "flags", "Loh5/f0;", "writeToParcel", "describeContents", "", "d", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "appId", "e", "I", "b", "()I", "(I)V", "count", "", "f", "Z", "c", "()Z", "(Z)V", "supportLivePhoto", "<init>", "(Ljava/lang/String;IZ)V", "(Landroid/os/Parcel;)V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/media/d2", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class JSApiBizChooseImage$ChooseTaskRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final d2 CREATOR = new d2(null);

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String appId;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int count;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean supportLivePhoto;

    public JSApiBizChooseImage$ChooseTaskRequest() {
        this(null, 0, false, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* renamed from: b, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getSupportLivePhoto() {
        return this.supportLivePhoto;
    }

    public final void d(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.appId = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void e(int i16) {
        this.count = i16;
    }

    public final void f(boolean z16) {
        this.supportLivePhoto = z16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<c2> getTaskClass() {
        return c2.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeString(this.appId);
        parcel.writeInt(this.count);
        parcel.writeInt(this.supportLivePhoto ? 1 : 0);
    }

    public /* synthetic */ JSApiBizChooseImage$ChooseTaskRequest(String str, int i16, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        this((i17 & 1) != 0 ? "" : str, (i17 & 2) != 0 ? 0 : i16, (i17 & 4) != 0 ? false : z16);
    }

    public JSApiBizChooseImage$ChooseTaskRequest(String appId, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        this.appId = appId;
        this.count = i16;
        this.supportLivePhoto = z16;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JSApiBizChooseImage$ChooseTaskRequest(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        this(string == null ? "" : string, parcel.readInt(), 1 == parcel.readInt());
    }
}
