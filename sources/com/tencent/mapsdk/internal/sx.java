package com.tencent.mapsdk.internal;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.annotation.Json;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes11.dex */
public final class sx extends JsonComposer {

    /* renamed from: a, reason: collision with root package name */
    @Json(name = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)
    public String f32979a;

    /* renamed from: b, reason: collision with root package name */
    @Json(name = "style")
    public int f32980b;

    /* renamed from: c, reason: collision with root package name */
    @Json(name = TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)
    public int f32981c;

    /* renamed from: d, reason: collision with root package name */
    @Json(name = ProviderConstants.API_COLNAME_FEATURE_VERSION)
    public int f32982d;

    /* renamed from: e, reason: collision with root package name */
    @Json(name = "url")
    public String f32983e;

    /* renamed from: f, reason: collision with root package name */
    @Json(name = "range")
    public int[] f32984f;

    private String a() {
        return this.f32979a;
    }

    private int b() {
        return this.f32980b;
    }

    private int c() {
        return this.f32981c;
    }

    private int d() {
        return this.f32982d;
    }

    private String e() {
        return this.f32983e;
    }

    private int[] f() {
        return this.f32984f;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("WorldMapTileSrc{mName='");
        stringBuffer.append(this.f32979a);
        stringBuffer.append("', mStyle=");
        stringBuffer.append(this.f32980b);
        stringBuffer.append(", mScene=");
        stringBuffer.append(this.f32981c);
        stringBuffer.append(", mVersion=");
        stringBuffer.append(this.f32982d);
        stringBuffer.append(", mUrl='");
        stringBuffer.append(this.f32983e);
        stringBuffer.append("', mRanges=");
        if (this.f32984f == null) {
            stringBuffer.append("null");
        } else {
            stringBuffer.append('[');
            int i16 = 0;
            while (i16 < this.f32984f.length) {
                stringBuffer.append(i16 == 0 ? "" : ", ");
                stringBuffer.append(this.f32984f[i16]);
                i16++;
            }
            stringBuffer.append(']');
        }
        stringBuffer.append('}');
        return stringBuffer.toString();
    }

    private void a(String str) {
        this.f32979a = str;
    }

    private void b(int i16) {
        this.f32981c = i16;
    }

    private void c(int i16) {
        this.f32982d = i16;
    }

    private void a(int i16) {
        this.f32980b = i16;
    }

    private void b(String str) {
        this.f32983e = str;
    }

    private void a(int[] iArr) {
        this.f32984f = iArr;
    }

    private String a(int i16, int i17, int i18, String str) {
        String strReplaceFirst;
        String str2 = this.f32983e;
        int[] iArr = this.f32984f;
        if (iArr.length == 0) {
            strReplaceFirst = str2.replaceFirst("\\{range\\}", "");
        } else {
            strReplaceFirst = str2.replaceFirst("\\{range\\}", Integer.toString(a(i16 + i17, iArr.length)));
        }
        return strReplaceFirst.replaceFirst("\\{z\\}", Integer.toString(i18)).replaceFirst("\\{x\\}", Integer.toString(i16)).replaceFirst("\\{y\\}", Integer.toString(i17)).replaceFirst("\\{style\\}", Integer.toString(this.f32980b)).replaceFirst("\\{scene\\}", Integer.toString(this.f32981c)).replaceFirst("\\{version\\}", Integer.toString(this.f32982d)).replaceFirst("\\{ch\\}", str);
    }

    public static int a(int i16, int i17) {
        int i18 = i16 % i17;
        return i18 * i17 < 0 ? i18 + i17 : i18;
    }
}
