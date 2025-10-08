package ub1;

import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f371815a;

    /* renamed from: b, reason: collision with root package name */
    public final int f371816b;

    /* renamed from: c, reason: collision with root package name */
    public final WxaAttributes$WxaVersionInfo f371817c;

    public h(String appId, int i16, WxaAttributes$WxaVersionInfo wxaVersionInfo) {
        o.g(appId, "appId");
        o.g(wxaVersionInfo, "wxaVersionInfo");
        this.f371815a = appId;
        this.f371816b = i16;
        this.f371817c = wxaVersionInfo;
    }
}
