package com.tencent.pigeon.biz;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.b0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/pigeon/biz/BizImagePreviewActionPraiseInfo;", "", "praiseStatus", "", "(Ljava/lang/Long;)V", "getPraiseStatus", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "copy", "(Ljava/lang/Long;)Lcom/tencent/pigeon/biz/BizImagePreviewActionPraiseInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class BizImagePreviewActionPraiseInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long praiseStatus;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/BizImagePreviewActionPraiseInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/BizImagePreviewActionPraiseInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizImagePreviewActionPraiseInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            return new BizImagePreviewActionPraiseInfo(obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj);
        }
    }

    public BizImagePreviewActionPraiseInfo() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ BizImagePreviewActionPraiseInfo copy$default(BizImagePreviewActionPraiseInfo bizImagePreviewActionPraiseInfo, Long l16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = bizImagePreviewActionPraiseInfo.praiseStatus;
        }
        return bizImagePreviewActionPraiseInfo.copy(l16);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getPraiseStatus() {
        return this.praiseStatus;
    }

    public final BizImagePreviewActionPraiseInfo copy(Long praiseStatus) {
        return new BizImagePreviewActionPraiseInfo(praiseStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BizImagePreviewActionPraiseInfo) && o.b(this.praiseStatus, ((BizImagePreviewActionPraiseInfo) other).praiseStatus);
    }

    public final Long getPraiseStatus() {
        return this.praiseStatus;
    }

    public int hashCode() {
        Long l16 = this.praiseStatus;
        if (l16 == null) {
            return 0;
        }
        return l16.hashCode();
    }

    public final List<Object> toList() {
        return b0.c(this.praiseStatus);
    }

    public String toString() {
        return "BizImagePreviewActionPraiseInfo(praiseStatus=" + this.praiseStatus + ')';
    }

    public BizImagePreviewActionPraiseInfo(Long l16) {
        this.praiseStatus = l16;
    }

    public /* synthetic */ BizImagePreviewActionPraiseInfo(Long l16, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16);
    }
}
