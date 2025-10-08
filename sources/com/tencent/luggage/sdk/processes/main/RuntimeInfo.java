package com.tencent.luggage.sdk.processes.main;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import fe.m;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/luggage/sdk/processes/main/RuntimeInfo;", "Landroid/os/Parcelable;", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class RuntimeInfo implements Parcelable {
    public static final Parcelable.Creator<RuntimeInfo> CREATOR = new m();

    /* renamed from: d */
    public final int f29175d;

    /* renamed from: e */
    public final String f29176e;

    /* renamed from: f */
    public final int f29177f;

    /* renamed from: g */
    public final boolean f29178g;

    /* renamed from: h */
    public final int f29179h;

    /* renamed from: i */
    public final String f29180i;

    /* renamed from: m */
    public final String f29181m;

    /* renamed from: n */
    public final AppBrandInitConfig f29182n;

    /* renamed from: o */
    public final boolean f29183o;

    /* renamed from: p */
    public final String f29184p;

    public RuntimeInfo(int i16, String appId, int i17, boolean z16, int i18, String instanceId, String userName, AppBrandInitConfig initConfig, boolean z17, String stackTrace) {
        o.g(appId, "appId");
        o.g(instanceId, "instanceId");
        o.g(userName, "userName");
        o.g(initConfig, "initConfig");
        o.g(stackTrace, "stackTrace");
        this.f29175d = i16;
        this.f29176e = appId;
        this.f29177f = i17;
        this.f29178g = z16;
        this.f29179h = i18;
        this.f29180i = instanceId;
        this.f29181m = userName;
        this.f29182n = initConfig;
        this.f29183o = z17;
        this.f29184p = stackTrace;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RuntimeInfo)) {
            return false;
        }
        RuntimeInfo runtimeInfo = (RuntimeInfo) obj;
        return this.f29175d == runtimeInfo.f29175d && o.b(this.f29176e, runtimeInfo.f29176e) && this.f29177f == runtimeInfo.f29177f && this.f29178g == runtimeInfo.f29178g && this.f29179h == runtimeInfo.f29179h && o.b(this.f29180i, runtimeInfo.f29180i) && o.b(this.f29181m, runtimeInfo.f29181m) && o.b(this.f29182n, runtimeInfo.f29182n) && this.f29183o == runtimeInfo.f29183o && o.b(this.f29184p, runtimeInfo.f29184p);
    }

    public int hashCode() {
        return (((((((((((((((((Integer.hashCode(this.f29175d) * 31) + this.f29176e.hashCode()) * 31) + Integer.hashCode(this.f29177f)) * 31) + Boolean.hashCode(this.f29178g)) * 31) + Integer.hashCode(this.f29179h)) * 31) + this.f29180i.hashCode()) * 31) + this.f29181m.hashCode()) * 31) + this.f29182n.hashCode()) * 31) + Boolean.hashCode(this.f29183o)) * 31) + this.f29184p.hashCode();
    }

    public String toString() {
        return "RuntimeInfo(processIndex=" + this.f29175d + ", appId=" + this.f29176e + ", versionType=" + this.f29177f + ", isGame=" + this.f29178g + ", appType=" + this.f29179h + ", instanceId=" + this.f29180i + ", userName=" + this.f29181m + ", initConfig=" + this.f29182n + ", isPersistentApp=" + this.f29183o + ", stackTrace=" + this.f29184p + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f29175d);
        out.writeString(this.f29176e);
        out.writeInt(this.f29177f);
        out.writeInt(this.f29178g ? 1 : 0);
        out.writeInt(this.f29179h);
        out.writeString(this.f29180i);
        out.writeString(this.f29181m);
        out.writeParcelable(this.f29182n, i16);
        out.writeInt(this.f29183o ? 1 : 0);
        out.writeString(this.f29184p);
    }
}
