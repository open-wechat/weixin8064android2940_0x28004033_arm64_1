package com.tencent.mm.plugin.appbrand.magicbrush_frame.mb_host;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import t91.m0;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/magicbrush_frame/mb_host/MBFramePkgManagementFsIPCInitArgs;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class MBFramePkgManagementFsIPCInitArgs implements Parcelable {
    public static final Parcelable.Creator<MBFramePkgManagementFsIPCInitArgs> CREATOR = new m0();

    /* renamed from: d */
    public final String f80812d;

    /* renamed from: e */
    public final String f80813e;

    /* renamed from: f */
    public final ICommLibReader f80814f;

    public MBFramePkgManagementFsIPCInitArgs(String bizInstanceName, String str, ICommLibReader wxaCommLib) {
        o.g(bizInstanceName, "bizInstanceName");
        o.g(wxaCommLib, "wxaCommLib");
        this.f80812d = bizInstanceName;
        this.f80813e = str;
        this.f80814f = wxaCommLib;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MBFramePkgManagementFsIPCInitArgs)) {
            return false;
        }
        MBFramePkgManagementFsIPCInitArgs mBFramePkgManagementFsIPCInitArgs = (MBFramePkgManagementFsIPCInitArgs) obj;
        return o.b(this.f80812d, mBFramePkgManagementFsIPCInitArgs.f80812d) && o.b(this.f80813e, mBFramePkgManagementFsIPCInitArgs.f80813e) && o.b(this.f80814f, mBFramePkgManagementFsIPCInitArgs.f80814f);
    }

    public int hashCode() {
        int iHashCode = this.f80812d.hashCode() * 31;
        String str = this.f80813e;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f80814f.hashCode();
    }

    public String toString() {
        return "MBFramePkgManagementFsIPCInitArgs(bizInstanceName=" + this.f80812d + ", fsPath=" + this.f80813e + ", wxaCommLib=" + this.f80814f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f80812d);
        out.writeString(this.f80813e);
        out.writeParcelable(this.f80814f, i16);
    }
}
