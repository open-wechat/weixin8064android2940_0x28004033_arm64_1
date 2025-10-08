package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import android.os.Parcel;
import android.os.Parcelable;
import wq4.st2;

/* loaded from: classes6.dex */
public final class g implements Parcelable.Creator {
    public g(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper = new WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper();
        int i16 = parcel.readInt();
        if (i16 > 0) {
            byte[] bArr = new byte[i16];
            parcel.readByteArray(bArr);
            try {
                st2 st2Var = new st2();
                st2Var.parseFrom(bArr);
                webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper.f176794d = st2Var;
            } catch (Exception unused) {
                webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper.f176794d = null;
            }
        }
        return webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper[i16];
    }
}
