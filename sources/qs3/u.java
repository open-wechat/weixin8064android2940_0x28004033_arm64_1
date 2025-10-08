package qs3;

/* loaded from: classes4.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public String f339588a;

    /* renamed from: b, reason: collision with root package name */
    public String f339589b;

    /* renamed from: c, reason: collision with root package name */
    public String f339590c;

    /* renamed from: d, reason: collision with root package name */
    public String f339591d;

    public u(String shareThumbUrl, String shareTitle, String shareDesc, String shareWebUrl, String shareAppId, String shareType, String shareUserInfo, int i16, int i17, kotlin.jvm.internal.i iVar) {
        shareThumbUrl = (i17 & 1) != 0 ? "" : shareThumbUrl;
        shareTitle = (i17 & 2) != 0 ? "" : shareTitle;
        shareDesc = (i17 & 4) != 0 ? "" : shareDesc;
        shareWebUrl = (i17 & 8) != 0 ? "" : shareWebUrl;
        shareAppId = (i17 & 16) != 0 ? "" : shareAppId;
        shareType = (i17 & 32) != 0 ? "" : shareType;
        shareUserInfo = (i17 & 64) != 0 ? "" : shareUserInfo;
        kotlin.jvm.internal.o.g(shareThumbUrl, "shareThumbUrl");
        kotlin.jvm.internal.o.g(shareTitle, "shareTitle");
        kotlin.jvm.internal.o.g(shareDesc, "shareDesc");
        kotlin.jvm.internal.o.g(shareWebUrl, "shareWebUrl");
        kotlin.jvm.internal.o.g(shareAppId, "shareAppId");
        kotlin.jvm.internal.o.g(shareType, "shareType");
        kotlin.jvm.internal.o.g(shareUserInfo, "shareUserInfo");
        this.f339588a = shareThumbUrl;
        this.f339589b = shareTitle;
        this.f339590c = shareDesc;
        this.f339591d = shareWebUrl;
    }
}
