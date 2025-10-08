package com.tencent.mm.plugin.appbrand.openmaterial.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Objects;
import ta1.c;

/* loaded from: classes6.dex */
public class AppBrandOpenMaterialModel implements Parcelable {
    public static final Parcelable.Creator<AppBrandOpenMaterialModel> CREATOR = new c();

    /* renamed from: d */
    public final String f81220d;

    /* renamed from: e */
    public final int f81221e;

    /* renamed from: f */
    public final String f81222f;

    /* renamed from: g */
    public final String f81223g;

    /* renamed from: h */
    public final String f81224h;

    /* renamed from: i */
    public String f81225i;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AppBrandOpenMaterialModel(java.lang.String r2, int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
        /*
            r1 = this;
            r1.<init>()
            r1.f81220d = r2
            r1.f81221e = r3
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r2 != 0) goto L22
            java.lang.String r2 = ue.a0.a(r4)
            java.lang.String r3 = ".html"
            boolean r0 = r2.endsWith(r3)
            if (r0 != 0) goto L22
            java.lang.String r3 = r2.concat(r3)
            java.lang.String r2 = r4.replace(r2, r3)
            goto L23
        L22:
            r2 = r4
        L23:
            java.lang.Object[] r3 = new java.lang.Object[]{r4, r2}
            java.lang.String r4 = "MicroMsg.AppBrand.BaseAppBrandOpenMaterialModel"
            java.lang.String r0 = "fixPath, path: %s, fixedPath: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r3)
            r1.f81222f = r2
            r1.f81223g = r5
            r1.f81224h = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialModel.<init>(java.lang.String, int, java.lang.String, java.lang.String, java.lang.String):void");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AppBrandOpenMaterialModel appBrandOpenMaterialModel = (AppBrandOpenMaterialModel) obj;
        return this.f81221e == appBrandOpenMaterialModel.f81221e && this.f81220d.equals(appBrandOpenMaterialModel.f81220d) && this.f81222f.equals(appBrandOpenMaterialModel.f81222f) && Objects.equals(this.f81223g, appBrandOpenMaterialModel.f81223g) && this.f81224h.equals(appBrandOpenMaterialModel.f81224h) && Objects.equals(this.f81225i, appBrandOpenMaterialModel.f81225i);
    }

    public int hashCode() {
        return Objects.hash(this.f81220d, Integer.valueOf(this.f81221e), this.f81222f, this.f81223g, this.f81224h, this.f81225i);
    }

    public String toString() {
        return "AppBrandOpenMaterialModel{iconUrl='" + this.f81223g + "', functionName='" + this.f81224h + "', appName='" + this.f81225i + "', appId='" + this.f81220d + "', versionType=" + this.f81221e + ", enterPath='" + this.f81222f + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f81220d);
        parcel.writeInt(this.f81221e);
        parcel.writeString(this.f81222f);
        parcel.writeString(this.f81223g);
        parcel.writeString(this.f81224h);
        parcel.writeString(this.f81225i);
    }

    public AppBrandOpenMaterialModel(Parcel parcel) {
        String string = parcel.readString();
        boolean z16 = x8.f182599a;
        this.f81220d = string == null ? "" : string;
        this.f81221e = parcel.readInt();
        String string2 = parcel.readString();
        this.f81222f = string2 == null ? "" : string2;
        this.f81223g = parcel.readString();
        String string3 = parcel.readString();
        this.f81224h = string3 != null ? string3 : "";
        this.f81225i = parcel.readString();
    }
}
