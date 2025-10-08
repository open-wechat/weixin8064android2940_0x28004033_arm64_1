package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import android.os.Parcel;
import android.os.Parcelable;
import wq4.st2;

/* loaded from: classes6.dex */
public final class e implements Parcelable.Creator {
    public e(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        WebViewVideoFinderActionHandler$EnterFinderFullScreenInfo webViewVideoFinderActionHandler$EnterFinderFullScreenInfo = new WebViewVideoFinderActionHandler$EnterFinderFullScreenInfo();
        int i16 = parcel.readInt();
        if (i16 > 0) {
            byte[] bArr = new byte[i16];
            parcel.readByteArray(bArr);
            try {
                st2 st2Var = new st2();
                st2Var.parseFrom(bArr);
                webViewVideoFinderActionHandler$EnterFinderFullScreenInfo.f176792d = st2Var;
            } catch (Exception unused) {
                webViewVideoFinderActionHandler$EnterFinderFullScreenInfo.f176792d = null;
            }
        }
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        webViewVideoFinderActionHandler$EnterFinderFullScreenInfo.f176793e = string;
        return webViewVideoFinderActionHandler$EnterFinderFullScreenInfo;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new WebViewVideoFinderActionHandler$EnterFinderFullScreenInfo[i16];
    }
}
