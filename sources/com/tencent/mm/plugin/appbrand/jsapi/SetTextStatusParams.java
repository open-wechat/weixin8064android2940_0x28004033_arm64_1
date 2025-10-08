package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/SetTextStatusParams;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SetTextStatusParams implements Parcelable {
    public static final Parcelable.Creator<SetTextStatusParams> CREATOR = new hf();

    /* renamed from: d */
    public final String f74244d;

    /* renamed from: e */
    public final String f74245e;

    /* renamed from: f */
    public final String f74246f;

    /* renamed from: g */
    public final String f74247g;

    /* renamed from: h */
    public final String f74248h;

    /* renamed from: i */
    public final String f74249i;

    /* renamed from: m */
    public final boolean f74250m;

    /* renamed from: n */
    public final String f74251n;

    /* renamed from: o */
    public final String f74252o;

    /* renamed from: p */
    public final int f74253p;

    /* renamed from: q */
    public final int f74254q;

    /* renamed from: r */
    public final String f74255r;

    /* renamed from: s */
    public final String f74256s;

    /* renamed from: t */
    public final boolean f74257t;

    /* renamed from: u */
    public final String f74258u;

    public SetTextStatusParams(String iconResId, String thumbUrl, String desc, String enterPath, String verifyInfo, String activityId, boolean z16, String appId, String appUsername, int i16, int i17, String appName, String appIconUrl, boolean z17, String str) {
        kotlin.jvm.internal.o.g(iconResId, "iconResId");
        kotlin.jvm.internal.o.g(thumbUrl, "thumbUrl");
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(enterPath, "enterPath");
        kotlin.jvm.internal.o.g(verifyInfo, "verifyInfo");
        kotlin.jvm.internal.o.g(activityId, "activityId");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(appUsername, "appUsername");
        kotlin.jvm.internal.o.g(appName, "appName");
        kotlin.jvm.internal.o.g(appIconUrl, "appIconUrl");
        this.f74244d = iconResId;
        this.f74245e = thumbUrl;
        this.f74246f = desc;
        this.f74247g = enterPath;
        this.f74248h = verifyInfo;
        this.f74249i = activityId;
        this.f74250m = z16;
        this.f74251n = appId;
        this.f74252o = appUsername;
        this.f74253p = i16;
        this.f74254q = i17;
        this.f74255r = appName;
        this.f74256s = appIconUrl;
        this.f74257t = z17;
        this.f74258u = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "SetTextStatusParams(iconResId='" + this.f74244d + "', thumbUrl='" + this.f74245e + "', desc='" + this.f74246f + "', enterPath='" + this.f74247g + "', verifyInfo='" + this.f74248h + "', activityId='" + this.f74249i + "', isQuickPost='" + this.f74250m + "', appId='" + this.f74251n + "', appUsername='" + this.f74252o + "', versionType=" + this.f74253p + ", version=" + this.f74254q + ", isMiniGame=" + this.f74257t + ", extraData=" + this.f74258u + ", appName='" + this.f74255r + "', appIconUrl='" + this.f74256s + "')";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f74244d);
        out.writeString(this.f74245e);
        out.writeString(this.f74246f);
        out.writeString(this.f74247g);
        out.writeString(this.f74248h);
        out.writeString(this.f74249i);
        out.writeInt(this.f74250m ? 1 : 0);
        out.writeString(this.f74251n);
        out.writeString(this.f74252o);
        out.writeInt(this.f74253p);
        out.writeInt(this.f74254q);
        out.writeString(this.f74255r);
        out.writeString(this.f74256s);
        out.writeInt(this.f74257t ? 1 : 0);
        out.writeString(this.f74258u);
    }

    public /* synthetic */ SetTextStatusParams(String str, String str2, String str3, String str4, String str5, String str6, boolean z16, String str7, String str8, int i16, int i17, String str9, String str10, boolean z17, String str11, int i18, kotlin.jvm.internal.i iVar) {
        this((i18 & 1) != 0 ? "" : str, (i18 & 2) != 0 ? "" : str2, (i18 & 4) != 0 ? "" : str3, (i18 & 8) != 0 ? "" : str4, (i18 & 16) != 0 ? "" : str5, (i18 & 32) != 0 ? "" : str6, (i18 & 64) != 0 ? false : z16, (i18 & 128) != 0 ? "" : str7, (i18 & 256) != 0 ? "" : str8, (i18 & 512) != 0 ? 0 : i16, (i18 & 1024) != 0 ? 0 : i17, (i18 & 2048) != 0 ? "" : str9, (i18 & 4096) != 0 ? "" : str10, (i18 & 8192) != 0 ? false : z17, (i18 & 16384) == 0 ? str11 : "");
    }
}
