package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import j11.p0;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/luggage/export/functionalpage/WechatNativeExtraDataInvokeFunctionalPage;", "Landroid/os/Parcelable;", "Lj11/p0;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class WechatNativeExtraDataInvokeFunctionalPage implements Parcelable, p0 {
    public static final Parcelable.Creator<WechatNativeExtraDataInvokeFunctionalPage> CREATOR = new n0();

    /* renamed from: d, reason: collision with root package name */
    public String f80660d;

    /* renamed from: e, reason: collision with root package name */
    public String f80661e;

    /* renamed from: f, reason: collision with root package name */
    public String f80662f;

    /* renamed from: g, reason: collision with root package name */
    public String f80663g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f80664h;

    /* renamed from: i, reason: collision with root package name */
    public int f80665i;

    /* renamed from: m, reason: collision with root package name */
    public String f80666m;

    /* renamed from: n, reason: collision with root package name */
    public String f80667n;

    /* renamed from: o, reason: collision with root package name */
    public String f80668o;

    /* renamed from: p, reason: collision with root package name */
    public String f80669p;

    /* renamed from: q, reason: collision with root package name */
    public String f80670q;

    /* renamed from: r, reason: collision with root package name */
    public int f80671r;

    /* renamed from: s, reason: collision with root package name */
    public String f80672s;

    /* renamed from: t, reason: collision with root package name */
    public String f80673t;

    public WechatNativeExtraDataInvokeFunctionalPage(String str, String str2, String str3, String str4, boolean z16, int i16, String str5, String str6, String str7, String str8, String str9, int i17, String str10, String str11) {
        this.f80660d = str;
        this.f80661e = str2;
        this.f80662f = str3;
        this.f80663g = str4;
        this.f80664h = z16;
        this.f80665i = i16;
        this.f80666m = str5;
        this.f80667n = str6;
        this.f80668o = str7;
        this.f80669p = str8;
        this.f80670q = str9;
        this.f80671r = i17;
        this.f80672s = str10;
        this.f80673t = str11;
    }

    @Override // j11.p0
    public String a() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("invokeTicket", this.f80660d);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, this.f80661e);
            jSONObject.put("args", this.f80662f);
            jSONObject.put("jsapiType", this.f80663g);
            jSONObject.put("isGame", this.f80664h);
            jSONObject.put("wxa_scene", this.f80665i);
            jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, this.f80666m);
            jSONObject.put("callbackActivity", this.f80667n);
            jSONObject.put("transitiveData", this.f80668o);
            jSONObject.put("sessionId", this.f80669p);
            jSONObject.put("instanceId", this.f80670q);
            jSONObject.put("debugMode", this.f80671r);
            jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.f80672s);
            jSONObject.put("currentH5Url", this.f80673t);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.d(string);
            return string;
        } catch (JSONException e16) {
            m2.n("MicroMsg.AppBrand.WechatNativeExtraDataInvokeFunctionalPage", e16, "", new Object[0]);
            return "{}";
        }
    }

    public final void b(JSONObject obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        this.f80660d = obj.getString("invokeTicket");
        this.f80661e = obj.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        this.f80666m = obj.getString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        this.f80662f = obj.getString("args");
        this.f80663g = obj.getString("jsapiType");
        this.f80664h = obj.optBoolean("isGame");
        this.f80665i = obj.getInt("wxa_scene");
        this.f80667n = obj.getString("callbackActivity");
        this.f80668o = obj.optString("transitiveData");
        this.f80669p = obj.optString("sessionId");
        this.f80670q = obj.optString("instanceId");
        this.f80671r = obj.optInt("debugMode");
        this.f80672s = obj.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        this.f80673t = obj.optString("currentH5Url");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f80660d);
        out.writeString(this.f80661e);
        out.writeString(this.f80662f);
        out.writeString(this.f80663g);
        out.writeInt(this.f80664h ? 1 : 0);
        out.writeInt(this.f80665i);
        out.writeString(this.f80666m);
        out.writeString(this.f80667n);
        out.writeString(this.f80668o);
        out.writeString(this.f80669p);
        out.writeString(this.f80670q);
        out.writeInt(this.f80671r);
        out.writeString(this.f80672s);
        out.writeString(this.f80673t);
    }

    public /* synthetic */ WechatNativeExtraDataInvokeFunctionalPage(String str, String str2, String str3, String str4, boolean z16, int i16, String str5, String str6, String str7, String str8, String str9, int i17, String str10, String str11, int i18, kotlin.jvm.internal.i iVar) {
        this((i18 & 1) != 0 ? null : str, (i18 & 2) != 0 ? null : str2, (i18 & 4) != 0 ? null : str3, (i18 & 8) != 0 ? null : str4, (i18 & 16) != 0 ? false : z16, (i18 & 32) != 0 ? 0 : i16, (i18 & 64) != 0 ? null : str5, (i18 & 128) != 0 ? null : str6, (i18 & 256) != 0 ? null : str7, (i18 & 512) != 0 ? null : str8, (i18 & 1024) != 0 ? null : str9, (i18 & 2048) == 0 ? i17 : 0, (i18 & 4096) != 0 ? null : str10, (i18 & 8192) == 0 ? str11 : null);
    }
}
