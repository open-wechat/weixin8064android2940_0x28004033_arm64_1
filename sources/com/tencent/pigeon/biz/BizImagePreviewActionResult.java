package com.tencent.pigeon.biz;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u0013\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bH\u00c6\u0003JF\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bJ\t\u0010\u001f\u001a\u00020\u0005H\u00d6\u0001R\u001b\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010\u00a8\u0006!"}, d2 = {"Lcom/tencent/pigeon/biz/BizImagePreviewActionResult;", "", "curIdentityType", "", "curIdentityName", "", "followStatus", "actions", "", "Lcom/tencent/pigeon/biz/BizImagePreviewAction;", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;)V", "getActions", "()Ljava/util/List;", "getCurIdentityName", "()Ljava/lang/String;", "getCurIdentityType", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFollowStatus", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;)Lcom/tencent/pigeon/biz/BizImagePreviewActionResult;", "equals", "", "other", "hashCode", "", "toList", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class BizImagePreviewActionResult {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<BizImagePreviewAction> actions;
    private final String curIdentityName;
    private final Long curIdentityType;
    private final Long followStatus;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/BizImagePreviewActionResult$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/BizImagePreviewActionResult;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizImagePreviewActionResult fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            String str = (String) list.get(1);
            Object obj2 = list.get(2);
            return new BizImagePreviewActionResult(lValueOf, str, obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2, (List) list.get(3));
        }
    }

    public BizImagePreviewActionResult() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BizImagePreviewActionResult copy$default(BizImagePreviewActionResult bizImagePreviewActionResult, Long l16, String str, Long l17, List list, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = bizImagePreviewActionResult.curIdentityType;
        }
        if ((i16 & 2) != 0) {
            str = bizImagePreviewActionResult.curIdentityName;
        }
        if ((i16 & 4) != 0) {
            l17 = bizImagePreviewActionResult.followStatus;
        }
        if ((i16 & 8) != 0) {
            list = bizImagePreviewActionResult.actions;
        }
        return bizImagePreviewActionResult.copy(l16, str, l17, list);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getCurIdentityType() {
        return this.curIdentityType;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCurIdentityName() {
        return this.curIdentityName;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getFollowStatus() {
        return this.followStatus;
    }

    public final List<BizImagePreviewAction> component4() {
        return this.actions;
    }

    public final BizImagePreviewActionResult copy(Long curIdentityType, String curIdentityName, Long followStatus, List<BizImagePreviewAction> actions) {
        return new BizImagePreviewActionResult(curIdentityType, curIdentityName, followStatus, actions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizImagePreviewActionResult)) {
            return false;
        }
        BizImagePreviewActionResult bizImagePreviewActionResult = (BizImagePreviewActionResult) other;
        return o.b(this.curIdentityType, bizImagePreviewActionResult.curIdentityType) && o.b(this.curIdentityName, bizImagePreviewActionResult.curIdentityName) && o.b(this.followStatus, bizImagePreviewActionResult.followStatus) && o.b(this.actions, bizImagePreviewActionResult.actions);
    }

    public final List<BizImagePreviewAction> getActions() {
        return this.actions;
    }

    public final String getCurIdentityName() {
        return this.curIdentityName;
    }

    public final Long getCurIdentityType() {
        return this.curIdentityType;
    }

    public final Long getFollowStatus() {
        return this.followStatus;
    }

    public int hashCode() {
        Long l16 = this.curIdentityType;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        String str = this.curIdentityName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l17 = this.followStatus;
        int iHashCode3 = (iHashCode2 + (l17 == null ? 0 : l17.hashCode())) * 31;
        List<BizImagePreviewAction> list = this.actions;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.curIdentityType, this.curIdentityName, this.followStatus, this.actions);
    }

    public String toString() {
        return "BizImagePreviewActionResult(curIdentityType=" + this.curIdentityType + ", curIdentityName=" + this.curIdentityName + ", followStatus=" + this.followStatus + ", actions=" + this.actions + ')';
    }

    public BizImagePreviewActionResult(Long l16, String str, Long l17, List<BizImagePreviewAction> list) {
        this.curIdentityType = l16;
        this.curIdentityName = str;
        this.followStatus = l17;
        this.actions = list;
    }

    public /* synthetic */ BizImagePreviewActionResult(Long l16, String str, Long l17, List list, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : str, (i16 & 4) != 0 ? null : l17, (i16 & 8) != 0 ? null : list);
    }
}
