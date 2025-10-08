package c81;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.webview.bwc.HTMLWebViewWithBWC$OpenSearchRequest;

/* loaded from: classes.dex */
public final class a1 implements Parcelable.Creator {
    public a1(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        return new HTMLWebViewWithBWC$OpenSearchRequest(source);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new HTMLWebViewWithBWC$OpenSearchRequest[i16];
    }
}
