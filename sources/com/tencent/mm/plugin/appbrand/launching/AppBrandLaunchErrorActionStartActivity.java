package com.tencent.mm.plugin.appbrand.launching;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import java.util.Locale;

/* loaded from: classes8.dex */
final class AppBrandLaunchErrorActionStartActivity extends AppBrandLaunchErrorAction {

    /* renamed from: g, reason: collision with root package name */
    public final String f79472g;

    /* renamed from: h, reason: collision with root package name */
    public final String f79473h;

    /* renamed from: i, reason: collision with root package name */
    public final Intent f79474i;

    public AppBrandLaunchErrorActionStartActivity(String str, int i16, String str2, String str3, Intent intent) {
        super(str, i16);
        this.f79472g = str2;
        this.f79473h = str3;
        this.f79474i = intent;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchErrorAction
    public void a(Context context, com.tencent.mm.plugin.appbrand.k6 k6Var, String str) {
        String name = context.getClass().getName();
        String str2 = this.f79473h;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLaunchErrorAction", "showError(%s) startActivity %s -> %s", str, name, str2);
        boolean z16 = context instanceof Activity;
        Intent intent = this.f79474i;
        if (z16) {
            intent.setFlags(intent.getFlags() & (-268435457));
        } else {
            intent.addFlags(268435456);
        }
        oq4.l.j(context, this.f79472g, str2, intent, null);
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "AppBrandLaunchErrorActionStartActivity[%s.%s|%s]", this.f79472g, this.f79473h, this.f79474i);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchErrorAction, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeString(this.f79472g);
        parcel.writeString(this.f79473h);
        parcel.writeParcelable(this.f79474i, 0);
    }

    public AppBrandLaunchErrorActionStartActivity(Parcel parcel) {
        super(parcel);
        this.f79472g = parcel.readString();
        this.f79473h = parcel.readString();
        this.f79474i = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
    }
}
