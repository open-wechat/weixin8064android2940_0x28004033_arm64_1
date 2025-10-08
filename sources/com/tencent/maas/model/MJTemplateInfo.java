package com.tencent.maas.model;

import java.nio.ByteBuffer;

/* loaded from: classes6.dex */
public class MJTemplateInfo {

    /* renamed from: a, reason: collision with root package name */
    public final String f29754a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29755b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29756c;

    /* renamed from: d, reason: collision with root package name */
    public final String f29757d;

    /* renamed from: e, reason: collision with root package name */
    public final String f29758e;

    /* renamed from: f, reason: collision with root package name */
    public final String f29759f;

    /* renamed from: g, reason: collision with root package name */
    public final String f29760g;

    /* renamed from: h, reason: collision with root package name */
    public final String f29761h;

    /* renamed from: i, reason: collision with root package name */
    public final String f29762i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f29763j;

    /* renamed from: k, reason: collision with root package name */
    public final MJChannelEventConfig f29764k;

    /* renamed from: l, reason: collision with root package name */
    public final String f29765l;

    /* renamed from: m, reason: collision with root package name */
    public final String f29766m;

    /* renamed from: n, reason: collision with root package name */
    public final long f29767n;

    /* renamed from: o, reason: collision with root package name */
    public final long f29768o;

    /* renamed from: p, reason: collision with root package name */
    public final long f29769p;

    /* renamed from: q, reason: collision with root package name */
    public final String f29770q;

    /* renamed from: r, reason: collision with root package name */
    public long f29771r;

    /* renamed from: s, reason: collision with root package name */
    public long f29772s;

    /* renamed from: t, reason: collision with root package name */
    public final ByteBuffer f29773t;

    public MJTemplateInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z16, MJChannelEventConfig mJChannelEventConfig, String str10, String str11, long j16, long j17, long j18, String str12, ByteBuffer byteBuffer) {
        this.f29754a = str;
        this.f29755b = str2;
        this.f29756c = str3;
        this.f29757d = str4;
        this.f29758e = str5;
        this.f29759f = str6;
        this.f29760g = str7;
        this.f29761h = str8;
        this.f29762i = str9;
        this.f29763j = z16;
        this.f29764k = mJChannelEventConfig;
        this.f29765l = str10;
        this.f29766m = str11;
        this.f29767n = j16;
        this.f29768o = j17;
        this.f29769p = j18;
        this.f29770q = str12;
        this.f29771r = 0L;
        this.f29772s = 2147483647L;
        this.f29773t = byteBuffer;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f29754a.equals(((MJTemplateInfo) obj).f29754a);
    }

    public String getAIModelType() {
        return this.f29770q;
    }

    public String getAdaptedCategoryID() {
        return this.f29762i;
    }

    public MJChannelEventConfig getChannelEventConfig() {
        return this.f29764k;
    }

    public String getDisplayName() {
        return this.f29761h;
    }

    public long getMaximumAssetCount() {
        return this.f29772s;
    }

    public long getMinimumAndroidSDKVersion() {
        return this.f29769p;
    }

    public long getMinimumAssetCount() {
        return this.f29771r;
    }

    public long getMinimumiOSSDKVersion() {
        return this.f29768o;
    }

    public String getPreviewImageGifFileMD5() {
        return this.f29758e;
    }

    public String getPreviewImageGifURL() {
        return this.f29757d;
    }

    public String getPreviewImageWxAMFileMD5() {
        return this.f29760g;
    }

    public String getPreviewImageWxAMURL() {
        return this.f29759f;
    }

    public ByteBuffer getSessionBuffer() {
        return this.f29773t;
    }

    public String getTemplateDescFileMD5() {
        return this.f29766m;
    }

    public String getTemplateDescURL() {
        return this.f29765l;
    }

    public long getTemplateDescVersion() {
        return this.f29767n;
    }

    public String getTemplateID() {
        return this.f29754a;
    }

    public String getThumbnailFileMD5() {
        return this.f29756c;
    }

    public String getThumbnailURL() {
        return this.f29755b;
    }

    public int hashCode() {
        return this.f29754a.hashCode();
    }

    public boolean isUnrecommended() {
        return this.f29763j;
    }

    public void setMaximumAssetCount(long j16) {
        this.f29772s = j16;
    }

    public void setMinimumAssetCount(long j16) {
        this.f29771r = j16;
    }

    public String toString() {
        return "MJTemplateInfo{templateID='" + this.f29754a + "', displayName='" + this.f29761h + "', templateDescVersion=" + this.f29767n + '}';
    }

    public MJTemplateInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z16, MJChannelEventConfig mJChannelEventConfig, String str10, String str11, long j16, long j17, long j18, String str12, long j19, long j26, ByteBuffer byteBuffer) {
        this.f29754a = str;
        this.f29755b = str2;
        this.f29756c = str3;
        this.f29757d = str4;
        this.f29758e = str5;
        this.f29759f = str6;
        this.f29760g = str7;
        this.f29761h = str8;
        this.f29762i = str9;
        this.f29763j = z16;
        this.f29764k = mJChannelEventConfig;
        this.f29765l = str10;
        this.f29766m = str11;
        this.f29767n = j16;
        this.f29768o = j17;
        this.f29769p = j18;
        this.f29770q = str12;
        this.f29771r = j19;
        this.f29772s = j26;
        this.f29773t = byteBuffer;
    }

    public MJTemplateInfo(String str, String str2, String str3, String str4, boolean z16, MJChannelEventConfig mJChannelEventConfig, String str5, long j16, long j17, long j18) {
        this.f29754a = str;
        this.f29755b = str2;
        this.f29756c = null;
        this.f29757d = null;
        this.f29758e = null;
        this.f29759f = null;
        this.f29760g = null;
        this.f29761h = str3;
        this.f29762i = str4;
        this.f29763j = z16;
        this.f29764k = mJChannelEventConfig;
        this.f29765l = str5;
        this.f29766m = null;
        this.f29767n = j16;
        this.f29768o = j17;
        this.f29769p = j18;
        this.f29770q = "";
        this.f29771r = 0L;
        this.f29772s = 2147483647L;
        this.f29773t = null;
    }
}
