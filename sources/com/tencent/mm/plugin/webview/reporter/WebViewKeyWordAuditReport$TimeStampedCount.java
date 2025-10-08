package com.tencent.mm.plugin.webview.reporter;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import vj4.d;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/webview/reporter/WebViewKeyWordAuditReport$TimeStampedCount", "Landroid/os/Parcelable;", "CREATOR", "vj4/d", "webview-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class WebViewKeyWordAuditReport$TimeStampedCount implements Parcelable {
    public static final d CREATOR = new d(null);

    /* renamed from: d */
    public long f173411d;

    /* renamed from: e */
    public int f173412e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        try {
            parcel.writeLong(this.f173411d);
            parcel.writeInt(this.f173412e);
        } catch (RuntimeException unused) {
        }
    }
}
