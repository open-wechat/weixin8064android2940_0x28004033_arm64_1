package com.tencent.mm.plugin.webview.ui.tools;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes9.dex */
public class WebViewStubCallbackWrapper implements Parcelable {
    public static final Parcelable.Creator<WebViewStubCallbackWrapper> CREATOR = new x9();

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.plugin.webview.stub.z0 f173737d;

    /* renamed from: e, reason: collision with root package name */
    public final int f173738e;

    public WebViewStubCallbackWrapper(com.tencent.mm.plugin.webview.stub.z0 z0Var, int i16) {
        this.f173737d = z0Var;
        this.f173738e = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof WebViewStubCallbackWrapper) && ((WebViewStubCallbackWrapper) obj).f173738e == this.f173738e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeStrongBinder(this.f173737d.asBinder());
    }

    public WebViewStubCallbackWrapper(IBinder iBinder, x9 x9Var) {
        com.tencent.mm.plugin.webview.stub.z0 w0Var;
        int i16 = com.tencent.mm.plugin.webview.stub.x0.f173527d;
        if (iBinder == null) {
            w0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.mm.plugin.webview.stub.WebViewStub_Callback_AIDL");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof com.tencent.mm.plugin.webview.stub.z0)) {
                w0Var = (com.tencent.mm.plugin.webview.stub.z0) iInterfaceQueryLocalInterface;
            } else {
                w0Var = new com.tencent.mm.plugin.webview.stub.w0(iBinder);
            }
        }
        this.f173737d = w0Var;
    }
}
