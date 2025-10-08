package com.tencent.pigeon.biz;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0001'BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Jb\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010%J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011\u00a8\u0006("}, d2 = {"Lcom/tencent/pigeon/biz/BizStartCdnUploadReq;", "", "mediaId", "", "fileType", "", "appType", "fullPath", "bizScene", "thumbPath", "custom_header", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getAppType", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getBizScene", "getCustom_header", "()Ljava/lang/String;", "getFileType", "getFullPath", "getMediaId", "getThumbPath", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/tencent/pigeon/biz/BizStartCdnUploadReq;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class BizStartCdnUploadReq {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long appType;
    private final Long bizScene;
    private final String custom_header;
    private final Long fileType;
    private final String fullPath;
    private final String mediaId;
    private final String thumbPath;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/BizStartCdnUploadReq$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/BizStartCdnUploadReq;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizStartCdnUploadReq fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            Object obj = list.get(1);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(2);
            Long lValueOf2 = obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2;
            String str2 = (String) list.get(3);
            Object obj3 = list.get(4);
            return new BizStartCdnUploadReq(str, lValueOf, lValueOf2, str2, obj3 instanceof Integer ? Long.valueOf(((Number) obj3).intValue()) : (Long) obj3, (String) list.get(5), (String) list.get(6));
        }
    }

    public BizStartCdnUploadReq() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ BizStartCdnUploadReq copy$default(BizStartCdnUploadReq bizStartCdnUploadReq, String str, Long l16, Long l17, String str2, Long l18, String str3, String str4, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = bizStartCdnUploadReq.mediaId;
        }
        if ((i16 & 2) != 0) {
            l16 = bizStartCdnUploadReq.fileType;
        }
        Long l19 = l16;
        if ((i16 & 4) != 0) {
            l17 = bizStartCdnUploadReq.appType;
        }
        Long l26 = l17;
        if ((i16 & 8) != 0) {
            str2 = bizStartCdnUploadReq.fullPath;
        }
        String str5 = str2;
        if ((i16 & 16) != 0) {
            l18 = bizStartCdnUploadReq.bizScene;
        }
        Long l27 = l18;
        if ((i16 & 32) != 0) {
            str3 = bizStartCdnUploadReq.thumbPath;
        }
        String str6 = str3;
        if ((i16 & 64) != 0) {
            str4 = bizStartCdnUploadReq.custom_header;
        }
        return bizStartCdnUploadReq.copy(str, l19, l26, str5, l27, str6, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getMediaId() {
        return this.mediaId;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getFileType() {
        return this.fileType;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getAppType() {
        return this.appType;
    }

    /* renamed from: component4, reason: from getter */
    public final String getFullPath() {
        return this.fullPath;
    }

    /* renamed from: component5, reason: from getter */
    public final Long getBizScene() {
        return this.bizScene;
    }

    /* renamed from: component6, reason: from getter */
    public final String getThumbPath() {
        return this.thumbPath;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCustom_header() {
        return this.custom_header;
    }

    public final BizStartCdnUploadReq copy(String mediaId, Long fileType, Long appType, String fullPath, Long bizScene, String thumbPath, String custom_header) {
        return new BizStartCdnUploadReq(mediaId, fileType, appType, fullPath, bizScene, thumbPath, custom_header);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizStartCdnUploadReq)) {
            return false;
        }
        BizStartCdnUploadReq bizStartCdnUploadReq = (BizStartCdnUploadReq) other;
        return o.b(this.mediaId, bizStartCdnUploadReq.mediaId) && o.b(this.fileType, bizStartCdnUploadReq.fileType) && o.b(this.appType, bizStartCdnUploadReq.appType) && o.b(this.fullPath, bizStartCdnUploadReq.fullPath) && o.b(this.bizScene, bizStartCdnUploadReq.bizScene) && o.b(this.thumbPath, bizStartCdnUploadReq.thumbPath) && o.b(this.custom_header, bizStartCdnUploadReq.custom_header);
    }

    public final Long getAppType() {
        return this.appType;
    }

    public final Long getBizScene() {
        return this.bizScene;
    }

    public final String getCustom_header() {
        return this.custom_header;
    }

    public final Long getFileType() {
        return this.fileType;
    }

    public final String getFullPath() {
        return this.fullPath;
    }

    public final String getMediaId() {
        return this.mediaId;
    }

    public final String getThumbPath() {
        return this.thumbPath;
    }

    public int hashCode() {
        String str = this.mediaId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l16 = this.fileType;
        int iHashCode2 = (iHashCode + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.appType;
        int iHashCode3 = (iHashCode2 + (l17 == null ? 0 : l17.hashCode())) * 31;
        String str2 = this.fullPath;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l18 = this.bizScene;
        int iHashCode5 = (iHashCode4 + (l18 == null ? 0 : l18.hashCode())) * 31;
        String str3 = this.thumbPath;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.custom_header;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.mediaId, this.fileType, this.appType, this.fullPath, this.bizScene, this.thumbPath, this.custom_header);
    }

    public String toString() {
        return "BizStartCdnUploadReq(mediaId=" + this.mediaId + ", fileType=" + this.fileType + ", appType=" + this.appType + ", fullPath=" + this.fullPath + ", bizScene=" + this.bizScene + ", thumbPath=" + this.thumbPath + ", custom_header=" + this.custom_header + ')';
    }

    public BizStartCdnUploadReq(String str, Long l16, Long l17, String str2, Long l18, String str3, String str4) {
        this.mediaId = str;
        this.fileType = l16;
        this.appType = l17;
        this.fullPath = str2;
        this.bizScene = l18;
        this.thumbPath = str3;
        this.custom_header = str4;
    }

    public /* synthetic */ BizStartCdnUploadReq(String str, Long l16, Long l17, String str2, Long l18, String str3, String str4, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : l16, (i16 & 4) != 0 ? null : l17, (i16 & 8) != 0 ? null : str2, (i16 & 16) != 0 ? null : l18, (i16 & 32) != 0 ? null : str3, (i16 & 64) != 0 ? null : str4);
    }
}
