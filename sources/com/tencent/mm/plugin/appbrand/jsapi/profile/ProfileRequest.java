package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import kotlin.Metadata;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\t\b\u0010\u00a2\u0006\u0004\b\u001b\u0010\u001cB\u0011\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u001b\u0010\u001dJ\u0010\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002H\u0014J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016R$\u0010\u0013\u001a\u0004\u0018\u00010\r8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u000e\u0010\u0012R\"\u0010\u001a\u001a\u00020\n8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019\u00a8\u0006 "}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/profile/ProfileRequest;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "Ljava/lang/Class;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "getTaskClass", "Landroid/os/Parcel;", "parcel", "Loh5/f0;", "readParcel", "dest", "", "flags", "writeToParcel", "", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "(Ljava/lang/String;)V", d4.COL_USERNAME, "e", "I", "a", "()I", "c", "(I)V", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "<init>", "()V", "(Landroid/os/Parcel;)V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/profile/d0", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ProfileRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final d0 CREATOR = new d0(null);

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String username;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int scene;

    public ProfileRequest() {
        this.scene = 122;
    }

    /* renamed from: a, reason: from getter */
    public final int getScene() {
        return this.scene;
    }

    /* renamed from: b, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    public final void c(int i16) {
        this.scene = i16;
    }

    public final void d(String str) {
        this.username = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<? extends com.tencent.mm.plugin.appbrand.ipc.v> getTaskClass() {
        return h0.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public void readParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.username = parcel.readString();
        this.scene = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeString(this.username);
        dest.writeInt(this.scene);
    }

    public ProfileRequest(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.scene = 122;
        readParcel(parcel);
    }
}
