package com.tencent.luggage.sdk.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.permission.AppRuntimeApiPermissionBundle;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ud.k;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/luggage/sdk/config/LaunchWxaAppInfoParcelized;", "Landroid/os/Parcelable;", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class LaunchWxaAppInfoParcelized implements Parcelable {
    public static final Parcelable.Creator<LaunchWxaAppInfoParcelized> CREATOR = new k();

    /* renamed from: d */
    public final AppRuntimeApiPermissionBundle f28833d;

    /* renamed from: e */
    public final Parcelable f28834e;

    /* renamed from: f */
    public final String f28835f;

    /* renamed from: g */
    public boolean f28836g;

    /* renamed from: h */
    public boolean f28837h;

    /* renamed from: i */
    public final LaunchWxaAppMigrateInfoParcelized f28838i;

    /* renamed from: m */
    public boolean f28839m;

    /* renamed from: n */
    public int f28840n;

    public LaunchWxaAppInfoParcelized(AppRuntimeApiPermissionBundle appRuntimeApiPermissionBundle, Parcelable parcelable, String str, boolean z16, boolean z17, LaunchWxaAppMigrateInfoParcelized launchWxaAppMigrateInfoParcelized, boolean z18, int i16) {
        this.f28833d = appRuntimeApiPermissionBundle;
        this.f28834e = parcelable;
        this.f28835f = str;
        this.f28836g = z16;
        this.f28837h = z17;
        this.f28838i = launchWxaAppMigrateInfoParcelized;
        this.f28839m = z18;
        this.f28840n = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeParcelable(this.f28833d, i16);
        out.writeParcelable(this.f28834e, i16);
        out.writeString(this.f28835f);
        out.writeInt(this.f28836g ? 1 : 0);
        out.writeInt(this.f28837h ? 1 : 0);
        LaunchWxaAppMigrateInfoParcelized launchWxaAppMigrateInfoParcelized = this.f28838i;
        if (launchWxaAppMigrateInfoParcelized == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            launchWxaAppMigrateInfoParcelized.writeToParcel(out, i16);
        }
        out.writeInt(this.f28839m ? 1 : 0);
        out.writeInt(this.f28840n);
    }

    public /* synthetic */ LaunchWxaAppInfoParcelized(AppRuntimeApiPermissionBundle appRuntimeApiPermissionBundle, Parcelable parcelable, String str, boolean z16, boolean z17, LaunchWxaAppMigrateInfoParcelized launchWxaAppMigrateInfoParcelized, boolean z18, int i16, int i17, i iVar) {
        this(appRuntimeApiPermissionBundle, parcelable, str, z16, (i17 & 16) != 0 ? false : z17, (i17 & 32) != 0 ? null : launchWxaAppMigrateInfoParcelized, (i17 & 64) != 0 ? false : z18, (i17 & 128) != 0 ? 0 : i16);
    }
}
