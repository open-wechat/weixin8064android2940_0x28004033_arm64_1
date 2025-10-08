package com.tencent.mm.plugin.appbrand.launching;

import android.app.Activity;
import android.content.Context;
import android.os.Parcel;
import com.tencent.mm.R;
import java.util.Locale;

/* loaded from: classes8.dex */
final class AppBrandLaunchErrorActionAlert extends AppBrandLaunchErrorAction {

    /* renamed from: g, reason: collision with root package name */
    public final String f79469g;

    /* renamed from: h, reason: collision with root package name */
    public final String f79470h;

    public AppBrandLaunchErrorActionAlert(String str, int i16, String str2, String str3) {
        super(str, i16);
        this.f79469g = str2;
        this.f79470h = str3;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchErrorAction
    public void a(Context context, com.tencent.mm.plugin.appbrand.k6 k6Var, String str) {
        String str2 = this.f79470h;
        String str3 = this.f79469g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLaunchErrorAction", "showError(%s) alert title:%s, message:%s", str, str3, str2);
        if (context instanceof Activity) {
            tw4.e1.F(context, str2, str3, false, null);
        } else {
            com.tencent.mm.plugin.appbrand.ipc.d.a(null, str2, str3, com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.f46478x1), "", null, null, null);
        }
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "AppBrandLaunchErrorActionAlert[%s %s]", this.f79469g, this.f79470h);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchErrorAction, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeString(this.f79469g);
        parcel.writeString(this.f79470h);
    }

    public AppBrandLaunchErrorActionAlert(Parcel parcel) {
        super(parcel);
        this.f79469g = parcel.readString();
        this.f79470h = parcel.readString();
    }
}
