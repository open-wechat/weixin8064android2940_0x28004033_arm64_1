package com.tencent.mm.plugin.appbrand.page.web_renderingcache;

import android.os.Parcel;
import android.os.Parcelable;
import hb1.b;
import hb1.o;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/page/web_renderingcache/WebRenderingCacheIPCOperations$WebRenderingCacheRecordParcel", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public class WebRenderingCacheIPCOperations$WebRenderingCacheRecordParcel implements Parcelable {
    public static final Parcelable.Creator<WebRenderingCacheIPCOperations$WebRenderingCacheRecordParcel> CREATOR = new o();

    /* renamed from: d, reason: collision with root package name */
    public final String f82123d;

    /* renamed from: e, reason: collision with root package name */
    public final String f82124e;

    /* renamed from: f, reason: collision with root package name */
    public final String f82125f;

    /* renamed from: g, reason: collision with root package name */
    public final String f82126g;

    /* renamed from: h, reason: collision with root package name */
    public String f82127h;

    public WebRenderingCacheIPCOperations$WebRenderingCacheRecordParcel(String appId, String commLibVersionId, String appVersionId, String pageURL, String str) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(commLibVersionId, "commLibVersionId");
        kotlin.jvm.internal.o.g(appVersionId, "appVersionId");
        kotlin.jvm.internal.o.g(pageURL, "pageURL");
        this.f82123d = appId;
        this.f82124e = commLibVersionId;
        this.f82125f = appVersionId;
        this.f82126g = pageURL;
        this.f82127h = str;
    }

    public final b a() {
        b bVar = new b();
        bVar.field_appId = this.f82123d;
        bVar.field_commLibVersionId = this.f82124e;
        bVar.field_appVersionId = this.f82125f;
        bVar.field_pageURL = this.f82126g;
        return bVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeString(this.f82123d);
        dest.writeString(this.f82124e);
        dest.writeString(this.f82125f);
        dest.writeString(this.f82126g);
        dest.writeString(this.f82127h);
    }
}
