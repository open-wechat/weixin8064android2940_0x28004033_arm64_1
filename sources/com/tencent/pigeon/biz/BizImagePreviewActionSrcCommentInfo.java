package com.tencent.pigeon.biz;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/pigeon/biz/BizImagePreviewActionSrcCommentInfo;", "", "type", "", "contentId", "replyId", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getContentId", "()Ljava/lang/String;", "getReplyId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getType", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/tencent/pigeon/biz/BizImagePreviewActionSrcCommentInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class BizImagePreviewActionSrcCommentInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String contentId;
    private final Long replyId;
    private final String type;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/BizImagePreviewActionSrcCommentInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/BizImagePreviewActionSrcCommentInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizImagePreviewActionSrcCommentInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            Object obj = list.get(2);
            return new BizImagePreviewActionSrcCommentInfo(str, str2, obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj);
        }
    }

    public BizImagePreviewActionSrcCommentInfo() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ BizImagePreviewActionSrcCommentInfo copy$default(BizImagePreviewActionSrcCommentInfo bizImagePreviewActionSrcCommentInfo, String str, String str2, Long l16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = bizImagePreviewActionSrcCommentInfo.type;
        }
        if ((i16 & 2) != 0) {
            str2 = bizImagePreviewActionSrcCommentInfo.contentId;
        }
        if ((i16 & 4) != 0) {
            l16 = bizImagePreviewActionSrcCommentInfo.replyId;
        }
        return bizImagePreviewActionSrcCommentInfo.copy(str, str2, l16);
    }

    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final String getContentId() {
        return this.contentId;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getReplyId() {
        return this.replyId;
    }

    public final BizImagePreviewActionSrcCommentInfo copy(String type, String contentId, Long replyId) {
        return new BizImagePreviewActionSrcCommentInfo(type, contentId, replyId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizImagePreviewActionSrcCommentInfo)) {
            return false;
        }
        BizImagePreviewActionSrcCommentInfo bizImagePreviewActionSrcCommentInfo = (BizImagePreviewActionSrcCommentInfo) other;
        return o.b(this.type, bizImagePreviewActionSrcCommentInfo.type) && o.b(this.contentId, bizImagePreviewActionSrcCommentInfo.contentId) && o.b(this.replyId, bizImagePreviewActionSrcCommentInfo.replyId);
    }

    public final String getContentId() {
        return this.contentId;
    }

    public final Long getReplyId() {
        return this.replyId;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contentId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l16 = this.replyId;
        return iHashCode2 + (l16 != null ? l16.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.type, this.contentId, this.replyId);
    }

    public String toString() {
        return "BizImagePreviewActionSrcCommentInfo(type=" + this.type + ", contentId=" + this.contentId + ", replyId=" + this.replyId + ')';
    }

    public BizImagePreviewActionSrcCommentInfo(String str, String str2, Long l16) {
        this.type = str;
        this.contentId = str2;
        this.replyId = l16;
    }

    public /* synthetic */ BizImagePreviewActionSrcCommentInfo(String str, String str2, Long l16, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : l16);
    }
}
