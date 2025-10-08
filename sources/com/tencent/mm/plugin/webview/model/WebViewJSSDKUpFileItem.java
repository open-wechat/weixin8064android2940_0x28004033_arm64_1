package com.tencent.mm.plugin.webview.model;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class WebViewJSSDKUpFileItem extends WebViewJSSDKFileItem {
    public static final Parcelable.Creator<WebViewJSSDKUpFileItem> CREATOR = new j4();

    /* renamed from: w, reason: collision with root package name */
    public int f172720w = -1;

    /* renamed from: x, reason: collision with root package name */
    public String f172721x;

    public WebViewJSSDKUpFileItem() {
        this.f172710n = 3;
    }

    @Override // com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem
    public String b() {
        return "file";
    }

    @Override // com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem
    public String c() {
        return "nomal";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem
    public void e(dm.g gVar) {
        super.e(gVar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f172720w + "");
        arrayList.add(this.f172721x);
        arrayList.add(gVar.field_fileId);
        arrayList.add(gVar.field_aesKey);
        arrayList.add(gVar.field_fileLength + "");
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        if (com.tencent.mm.sdk.platformtools.w4.y(context)) {
            arrayList.add("1");
        } else if (com.tencent.mm.sdk.platformtools.w4.p(context)) {
            arrayList.add("4");
        } else if (com.tencent.mm.sdk.platformtools.w4.q(context)) {
            arrayList.add("5");
        } else if (com.tencent.mm.sdk.platformtools.w4.r(context)) {
            arrayList.add("6");
        } else if (com.tencent.mm.sdk.platformtools.w4.o(context)) {
            arrayList.add("3");
        } else if (com.tencent.mm.sdk.platformtools.w4.x(com.tencent.mm.sdk.platformtools.w4.i(context))) {
            arrayList.add("2");
        } else {
            arrayList.add("0");
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.l(12018, arrayList);
        String str = this.f172706g;
        if (x8.K0(str)) {
            return;
        }
        r6 r6Var = new r6(z7.a(str));
        if (r6Var.m()) {
            r6Var.l();
        }
    }

    @Override // com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
    }

    public WebViewJSSDKUpFileItem(Parcel parcel, j4 j4Var) {
    }
}
