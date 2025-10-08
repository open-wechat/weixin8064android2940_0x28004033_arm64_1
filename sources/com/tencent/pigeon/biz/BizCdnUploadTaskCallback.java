package com.tencent.pigeon.biz;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 -2\u00020\u0001:\u0001-Bq\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\rJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u0010\u0010!\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Jz\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010(\u001a\u00020)H\u00d6\u0001J\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010+J\t\u0010,\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000f\u00a8\u0006."}, d2 = {"Lcom/tencent/pigeon/biz/BizCdnUploadTaskCallback;", "", "mediaId", "", "callbackType", "", "fileId", "aeskey", "url", "offset", "total", "errCode", "thumb_url", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "getAeskey", "()Ljava/lang/String;", "getCallbackType", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getErrCode", "getFileId", "getMediaId", "getOffset", "getThumb_url", "getTotal", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/tencent/pigeon/biz/BizCdnUploadTaskCallback;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class BizCdnUploadTaskCallback {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String aeskey;
    private final Long callbackType;
    private final Long errCode;
    private final String fileId;
    private final String mediaId;
    private final Long offset;
    private final String thumb_url;
    private final Long total;
    private final String url;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/BizCdnUploadTaskCallback$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/BizCdnUploadTaskCallback;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizCdnUploadTaskCallback fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            Object obj = list.get(1);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            String str2 = (String) list.get(2);
            String str3 = (String) list.get(3);
            String str4 = (String) list.get(4);
            Object obj2 = list.get(5);
            Long lValueOf2 = obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2;
            Object obj3 = list.get(6);
            Long lValueOf3 = obj3 instanceof Integer ? Long.valueOf(((Number) obj3).intValue()) : (Long) obj3;
            Object obj4 = list.get(7);
            return new BizCdnUploadTaskCallback(str, lValueOf, str2, str3, str4, lValueOf2, lValueOf3, obj4 instanceof Integer ? Long.valueOf(((Number) obj4).intValue()) : (Long) obj4, (String) list.get(8));
        }
    }

    public BizCdnUploadTaskCallback() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getMediaId() {
        return this.mediaId;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getCallbackType() {
        return this.callbackType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getFileId() {
        return this.fileId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAeskey() {
        return this.aeskey;
    }

    /* renamed from: component5, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component6, reason: from getter */
    public final Long getOffset() {
        return this.offset;
    }

    /* renamed from: component7, reason: from getter */
    public final Long getTotal() {
        return this.total;
    }

    /* renamed from: component8, reason: from getter */
    public final Long getErrCode() {
        return this.errCode;
    }

    /* renamed from: component9, reason: from getter */
    public final String getThumb_url() {
        return this.thumb_url;
    }

    public final BizCdnUploadTaskCallback copy(String mediaId, Long callbackType, String fileId, String aeskey, String url, Long offset, Long total, Long errCode, String thumb_url) {
        return new BizCdnUploadTaskCallback(mediaId, callbackType, fileId, aeskey, url, offset, total, errCode, thumb_url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizCdnUploadTaskCallback)) {
            return false;
        }
        BizCdnUploadTaskCallback bizCdnUploadTaskCallback = (BizCdnUploadTaskCallback) other;
        return o.b(this.mediaId, bizCdnUploadTaskCallback.mediaId) && o.b(this.callbackType, bizCdnUploadTaskCallback.callbackType) && o.b(this.fileId, bizCdnUploadTaskCallback.fileId) && o.b(this.aeskey, bizCdnUploadTaskCallback.aeskey) && o.b(this.url, bizCdnUploadTaskCallback.url) && o.b(this.offset, bizCdnUploadTaskCallback.offset) && o.b(this.total, bizCdnUploadTaskCallback.total) && o.b(this.errCode, bizCdnUploadTaskCallback.errCode) && o.b(this.thumb_url, bizCdnUploadTaskCallback.thumb_url);
    }

    public final String getAeskey() {
        return this.aeskey;
    }

    public final Long getCallbackType() {
        return this.callbackType;
    }

    public final Long getErrCode() {
        return this.errCode;
    }

    public final String getFileId() {
        return this.fileId;
    }

    public final String getMediaId() {
        return this.mediaId;
    }

    public final Long getOffset() {
        return this.offset;
    }

    public final String getThumb_url() {
        return this.thumb_url;
    }

    public final Long getTotal() {
        return this.total;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.mediaId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l16 = this.callbackType;
        int iHashCode2 = (iHashCode + (l16 == null ? 0 : l16.hashCode())) * 31;
        String str2 = this.fileId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.aeskey;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.url;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l17 = this.offset;
        int iHashCode6 = (iHashCode5 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Long l18 = this.total;
        int iHashCode7 = (iHashCode6 + (l18 == null ? 0 : l18.hashCode())) * 31;
        Long l19 = this.errCode;
        int iHashCode8 = (iHashCode7 + (l19 == null ? 0 : l19.hashCode())) * 31;
        String str5 = this.thumb_url;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.mediaId, this.callbackType, this.fileId, this.aeskey, this.url, this.offset, this.total, this.errCode, this.thumb_url);
    }

    public String toString() {
        return "BizCdnUploadTaskCallback(mediaId=" + this.mediaId + ", callbackType=" + this.callbackType + ", fileId=" + this.fileId + ", aeskey=" + this.aeskey + ", url=" + this.url + ", offset=" + this.offset + ", total=" + this.total + ", errCode=" + this.errCode + ", thumb_url=" + this.thumb_url + ')';
    }

    public BizCdnUploadTaskCallback(String str, Long l16, String str2, String str3, String str4, Long l17, Long l18, Long l19, String str5) {
        this.mediaId = str;
        this.callbackType = l16;
        this.fileId = str2;
        this.aeskey = str3;
        this.url = str4;
        this.offset = l17;
        this.total = l18;
        this.errCode = l19;
        this.thumb_url = str5;
    }

    public /* synthetic */ BizCdnUploadTaskCallback(String str, Long l16, String str2, String str3, String str4, Long l17, Long l18, Long l19, String str5, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : l16, (i16 & 4) != 0 ? null : str2, (i16 & 8) != 0 ? null : str3, (i16 & 16) != 0 ? null : str4, (i16 & 32) != 0 ? null : l17, (i16 & 64) != 0 ? null : l18, (i16 & 128) != 0 ? null : l19, (i16 & 256) == 0 ? str5 : null);
    }
}
