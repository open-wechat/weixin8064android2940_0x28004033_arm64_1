package vj4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.webview.reporter.WebViewKeyWordAuditReport$TimeStampedCount;

/* loaded from: classes6.dex */
public final class d implements Parcelable.Creator {
    public d(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        WebViewKeyWordAuditReport$TimeStampedCount webViewKeyWordAuditReport$TimeStampedCount = new WebViewKeyWordAuditReport$TimeStampedCount();
        webViewKeyWordAuditReport$TimeStampedCount.f173411d = parcel.readLong();
        webViewKeyWordAuditReport$TimeStampedCount.f173412e = parcel.readInt();
        return webViewKeyWordAuditReport$TimeStampedCount;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WebViewKeyWordAuditReport$TimeStampedCount[i16];
    }
}
