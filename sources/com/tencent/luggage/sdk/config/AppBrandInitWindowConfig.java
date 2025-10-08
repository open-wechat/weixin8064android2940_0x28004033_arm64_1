package com.tencent.luggage.sdk.config;

import android.os.Parcel;
import android.os.Parcelable;
import h21.e3;
import h21.f3;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ud.d;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/luggage/sdk/config/AppBrandInitWindowConfig;", "Landroid/os/Parcelable;", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class AppBrandInitWindowConfig implements Parcelable {
    public static final Parcelable.Creator<AppBrandInitWindowConfig> CREATOR = new d();

    /* renamed from: d */
    public boolean f28818d;

    /* renamed from: e */
    public int f28819e;

    /* renamed from: f */
    public f3 f28820f;

    /* renamed from: g */
    public final String f28821g;

    /* renamed from: h */
    public final boolean f28822h;

    /* renamed from: i */
    public e3 f28823i;

    /* renamed from: m */
    public e3 f28824m;

    public AppBrandInitWindowConfig() {
        this(false, 0, null, null, false, null, null, 127, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppBrandInitWindowConfig)) {
            return false;
        }
        AppBrandInitWindowConfig appBrandInitWindowConfig = (AppBrandInitWindowConfig) obj;
        return this.f28818d == appBrandInitWindowConfig.f28818d && this.f28819e == appBrandInitWindowConfig.f28819e && this.f28820f == appBrandInitWindowConfig.f28820f && o.b(this.f28821g, appBrandInitWindowConfig.f28821g) && this.f28822h == appBrandInitWindowConfig.f28822h && this.f28823i == appBrandInitWindowConfig.f28823i && this.f28824m == appBrandInitWindowConfig.f28824m;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.f28818d) * 31) + Integer.hashCode(this.f28819e)) * 31;
        f3 f3Var = this.f28820f;
        int iHashCode2 = (iHashCode + (f3Var == null ? 0 : f3Var.hashCode())) * 31;
        String str = this.f28821g;
        return ((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.f28822h)) * 31) + this.f28823i.hashCode()) * 31) + this.f28824m.hashCode();
    }

    public String toString() {
        StringBuilder sb6;
        StringBuilder sb7 = new StringBuilder("AppBrandInitWindowConfig(");
        String str = ", ";
        if (this.f28818d) {
            sb6 = new StringBuilder("navigationBarColor:");
            sb6.append(this.f28819e);
        } else {
            sb6 = new StringBuilder("windowOpacity:");
            sb6.append(this.f28820f);
            sb6.append(", ");
            String str2 = this.f28821g;
            if (str2 == null || str2.length() == 0) {
                str = ")";
            } else {
                str = "windowBackgroundImageFilePath:" + str2 + ", ";
            }
        }
        sb6.append(str);
        sb7.append(sb6.toString());
        return sb7.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f28818d ? 1 : 0);
        out.writeInt(this.f28819e);
        f3 f3Var = this.f28820f;
        if (f3Var == null) {
            f3Var = f3.UNKNOWN;
        }
        out.writeInt(f3Var.ordinal());
        out.writeString(this.f28821g);
        out.writeInt(this.f28822h ? 1 : 0);
        out.writeString(this.f28823i.name());
        out.writeString(this.f28824m.name());
    }

    public AppBrandInitWindowConfig(boolean z16, int i16, f3 f3Var, String str, boolean z17, e3 enterAnimation, e3 exitAnimation) {
        o.g(enterAnimation, "enterAnimation");
        o.g(exitAnimation, "exitAnimation");
        this.f28818d = z16;
        this.f28819e = i16;
        this.f28820f = f3Var;
        this.f28821g = str;
        this.f28822h = z17;
        this.f28823i = enterAnimation;
        this.f28824m = exitAnimation;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AppBrandInitWindowConfig(boolean z16, int i16, f3 f3Var, String str, boolean z17, e3 e3Var, e3 e3Var2, int i17, i iVar) {
        boolean z18 = (i17 & 1) != 0 ? false : z16;
        int i18 = (i17 & 2) != 0 ? 0 : i16;
        f3 f3Var2 = (i17 & 4) != 0 ? f3.UNKNOWN : f3Var;
        String str2 = (i17 & 8) != 0 ? null : str;
        boolean z19 = (i17 & 16) == 0 ? z17 : false;
        int i19 = i17 & 32;
        e3 e3Var3 = e3.DEFAULT;
        this(z18, i18, f3Var2, str2, z19, i19 != 0 ? e3Var3 : e3Var, (i17 & 64) != 0 ? e3Var3 : e3Var2);
    }
}
