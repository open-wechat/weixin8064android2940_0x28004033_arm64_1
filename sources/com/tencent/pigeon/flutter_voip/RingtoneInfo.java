package com.tencent.pigeon.flutter_voip;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\bH\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010 J\t\u0010!\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006#"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/RingtoneInfo;", "", "cover", "", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "singerName", "vendor", "feedId", "", "nonceId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getCover", "()Ljava/lang/String;", "getFeedId", "()J", "getNonceId", "getSingerName", "getTitle", "getVendor", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final /* data */ class RingtoneInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String cover;
    private final long feedId;
    private final String nonceId;
    private final String singerName;
    private final String title;
    private final String vendor;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/RingtoneInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_voip/RingtoneInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final RingtoneInfo fromList(List<? extends Object> list) {
            long jLongValue;
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            String str2 = (String) obj2;
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.String");
            String str3 = (String) obj3;
            Object obj4 = list.get(3);
            o.e(obj4, "null cannot be cast to non-null type kotlin.String");
            String str4 = (String) obj4;
            Object obj5 = list.get(4);
            if (obj5 instanceof Integer) {
                jLongValue = ((Number) obj5).intValue();
            } else {
                o.e(obj5, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj5).longValue();
            }
            Object obj6 = list.get(5);
            o.e(obj6, "null cannot be cast to non-null type kotlin.String");
            return new RingtoneInfo(str, str2, str3, str4, jLongValue, (String) obj6);
        }
    }

    public RingtoneInfo(String cover, String title, String singerName, String vendor, long j16, String nonceId) {
        o.g(cover, "cover");
        o.g(title, "title");
        o.g(singerName, "singerName");
        o.g(vendor, "vendor");
        o.g(nonceId, "nonceId");
        this.cover = cover;
        this.title = title;
        this.singerName = singerName;
        this.vendor = vendor;
        this.feedId = j16;
        this.nonceId = nonceId;
    }

    public static /* synthetic */ RingtoneInfo copy$default(RingtoneInfo ringtoneInfo, String str, String str2, String str3, String str4, long j16, String str5, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = ringtoneInfo.cover;
        }
        if ((i16 & 2) != 0) {
            str2 = ringtoneInfo.title;
        }
        String str6 = str2;
        if ((i16 & 4) != 0) {
            str3 = ringtoneInfo.singerName;
        }
        String str7 = str3;
        if ((i16 & 8) != 0) {
            str4 = ringtoneInfo.vendor;
        }
        String str8 = str4;
        if ((i16 & 16) != 0) {
            j16 = ringtoneInfo.feedId;
        }
        long j17 = j16;
        if ((i16 & 32) != 0) {
            str5 = ringtoneInfo.nonceId;
        }
        return ringtoneInfo.copy(str, str6, str7, str8, j17, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSingerName() {
        return this.singerName;
    }

    /* renamed from: component4, reason: from getter */
    public final String getVendor() {
        return this.vendor;
    }

    /* renamed from: component5, reason: from getter */
    public final long getFeedId() {
        return this.feedId;
    }

    /* renamed from: component6, reason: from getter */
    public final String getNonceId() {
        return this.nonceId;
    }

    public final RingtoneInfo copy(String cover, String title, String singerName, String vendor, long feedId, String nonceId) {
        o.g(cover, "cover");
        o.g(title, "title");
        o.g(singerName, "singerName");
        o.g(vendor, "vendor");
        o.g(nonceId, "nonceId");
        return new RingtoneInfo(cover, title, singerName, vendor, feedId, nonceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RingtoneInfo)) {
            return false;
        }
        RingtoneInfo ringtoneInfo = (RingtoneInfo) other;
        return o.b(this.cover, ringtoneInfo.cover) && o.b(this.title, ringtoneInfo.title) && o.b(this.singerName, ringtoneInfo.singerName) && o.b(this.vendor, ringtoneInfo.vendor) && this.feedId == ringtoneInfo.feedId && o.b(this.nonceId, ringtoneInfo.nonceId);
    }

    public final String getCover() {
        return this.cover;
    }

    public final long getFeedId() {
        return this.feedId;
    }

    public final String getNonceId() {
        return this.nonceId;
    }

    public final String getSingerName() {
        return this.singerName;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVendor() {
        return this.vendor;
    }

    public int hashCode() {
        return (((((((((this.cover.hashCode() * 31) + this.title.hashCode()) * 31) + this.singerName.hashCode()) * 31) + this.vendor.hashCode()) * 31) + Long.hashCode(this.feedId)) * 31) + this.nonceId.hashCode();
    }

    public final List<Object> toList() {
        return c0.i(this.cover, this.title, this.singerName, this.vendor, Long.valueOf(this.feedId), this.nonceId);
    }

    public String toString() {
        return "RingtoneInfo(cover=" + this.cover + ", title=" + this.title + ", singerName=" + this.singerName + ", vendor=" + this.vendor + ", feedId=" + this.feedId + ", nonceId=" + this.nonceId + ')';
    }
}
