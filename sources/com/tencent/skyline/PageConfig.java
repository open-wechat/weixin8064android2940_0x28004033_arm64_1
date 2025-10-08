package com.tencent.skyline;

import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\bH\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/skyline/PageConfig;", "", "backgroundColorContent", "", "pageUrl", "", "(ILjava/lang/String;)V", "useSplashCache", "", "snapshotDelay", "imageBlockingCount", "(ILjava/lang/String;ZII)V", "getBackgroundColorContent", "()I", "getImageBlockingCount", "getPageUrl", "()Ljava/lang/String;", "getSnapshotDelay", "getUseSplashCache", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "skyline_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PageConfig {
    private final int backgroundColorContent;
    private final int imageBlockingCount;
    private final String pageUrl;
    private final int snapshotDelay;
    private final boolean useSplashCache;

    public PageConfig(int i16, String str, boolean z16, int i17, int i18) {
        this.backgroundColorContent = i16;
        this.pageUrl = str;
        this.useSplashCache = z16;
        this.snapshotDelay = i17;
        this.imageBlockingCount = i18;
    }

    public static /* synthetic */ PageConfig copy$default(PageConfig pageConfig, int i16, String str, boolean z16, int i17, int i18, int i19, Object obj) {
        if ((i19 & 1) != 0) {
            i16 = pageConfig.backgroundColorContent;
        }
        if ((i19 & 2) != 0) {
            str = pageConfig.pageUrl;
        }
        String str2 = str;
        if ((i19 & 4) != 0) {
            z16 = pageConfig.useSplashCache;
        }
        boolean z17 = z16;
        if ((i19 & 8) != 0) {
            i17 = pageConfig.snapshotDelay;
        }
        int i26 = i17;
        if ((i19 & 16) != 0) {
            i18 = pageConfig.imageBlockingCount;
        }
        return pageConfig.copy(i16, str2, z17, i26, i18);
    }

    /* renamed from: component1, reason: from getter */
    public final int getBackgroundColorContent() {
        return this.backgroundColorContent;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPageUrl() {
        return this.pageUrl;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getUseSplashCache() {
        return this.useSplashCache;
    }

    /* renamed from: component4, reason: from getter */
    public final int getSnapshotDelay() {
        return this.snapshotDelay;
    }

    /* renamed from: component5, reason: from getter */
    public final int getImageBlockingCount() {
        return this.imageBlockingCount;
    }

    public final PageConfig copy(int backgroundColorContent, String pageUrl, boolean useSplashCache, int snapshotDelay, int imageBlockingCount) {
        return new PageConfig(backgroundColorContent, pageUrl, useSplashCache, snapshotDelay, imageBlockingCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageConfig)) {
            return false;
        }
        PageConfig pageConfig = (PageConfig) other;
        return this.backgroundColorContent == pageConfig.backgroundColorContent && o.b(this.pageUrl, pageConfig.pageUrl) && this.useSplashCache == pageConfig.useSplashCache && this.snapshotDelay == pageConfig.snapshotDelay && this.imageBlockingCount == pageConfig.imageBlockingCount;
    }

    public final int getBackgroundColorContent() {
        return this.backgroundColorContent;
    }

    public final int getImageBlockingCount() {
        return this.imageBlockingCount;
    }

    public final String getPageUrl() {
        return this.pageUrl;
    }

    public final int getSnapshotDelay() {
        return this.snapshotDelay;
    }

    public final boolean getUseSplashCache() {
        return this.useSplashCache;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.backgroundColorContent) * 31;
        String str = this.pageUrl;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.useSplashCache)) * 31) + Integer.hashCode(this.snapshotDelay)) * 31) + Integer.hashCode(this.imageBlockingCount);
    }

    public String toString() {
        return "PageConfig(backgroundColorContent=" + this.backgroundColorContent + ", pageUrl=" + this.pageUrl + ", useSplashCache=" + this.useSplashCache + ", snapshotDelay=" + this.snapshotDelay + ", imageBlockingCount=" + this.imageBlockingCount + ')';
    }

    public /* synthetic */ PageConfig(int i16, String str, boolean z16, int i17, int i18, int i19, i iVar) {
        this(i16, str, (i19 & 4) != 0 ? false : z16, (i19 & 8) != 0 ? 0 : i17, (i19 & 16) != 0 ? -1 : i18);
    }

    public PageConfig(int i16, String str) {
        this(i16, str, false, 0, -1);
    }
}
