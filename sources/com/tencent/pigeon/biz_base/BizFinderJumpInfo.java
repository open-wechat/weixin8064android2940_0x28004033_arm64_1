package com.tencent.pigeon.biz_base;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0013\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0007H\u00c6\u0003J:\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001R\u001b\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizFinderJumpInfo;", "", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", "targetInfo", "Lcom/tencent/pigeon/biz_base/BizFinderLiveInfo;", "allInfoList", "", "(Ljava/lang/Long;Lcom/tencent/pigeon/biz_base/BizFinderLiveInfo;Ljava/util/List;)V", "getAllInfoList", "()Ljava/util/List;", "getScene", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTargetInfo", "()Lcom/tencent/pigeon/biz_base/BizFinderLiveInfo;", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Lcom/tencent/pigeon/biz_base/BizFinderLiveInfo;Ljava/util/List;)Lcom/tencent/pigeon/biz_base/BizFinderJumpInfo;", "equals", "", "other", "hashCode", "", "toList", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class BizFinderJumpInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<BizFinderLiveInfo> allInfoList;
    private final Long scene;
    private final BizFinderLiveInfo targetInfo;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizFinderJumpInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/BizFinderJumpInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizFinderJumpInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            List<? extends Object> list2 = (List) list.get(1);
            return new BizFinderJumpInfo(lValueOf, list2 != null ? BizFinderLiveInfo.INSTANCE.fromList(list2) : null, (List) list.get(2));
        }
    }

    public BizFinderJumpInfo() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BizFinderJumpInfo copy$default(BizFinderJumpInfo bizFinderJumpInfo, Long l16, BizFinderLiveInfo bizFinderLiveInfo, List list, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = bizFinderJumpInfo.scene;
        }
        if ((i16 & 2) != 0) {
            bizFinderLiveInfo = bizFinderJumpInfo.targetInfo;
        }
        if ((i16 & 4) != 0) {
            list = bizFinderJumpInfo.allInfoList;
        }
        return bizFinderJumpInfo.copy(l16, bizFinderLiveInfo, list);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getScene() {
        return this.scene;
    }

    /* renamed from: component2, reason: from getter */
    public final BizFinderLiveInfo getTargetInfo() {
        return this.targetInfo;
    }

    public final List<BizFinderLiveInfo> component3() {
        return this.allInfoList;
    }

    public final BizFinderJumpInfo copy(Long scene, BizFinderLiveInfo targetInfo, List<BizFinderLiveInfo> allInfoList) {
        return new BizFinderJumpInfo(scene, targetInfo, allInfoList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizFinderJumpInfo)) {
            return false;
        }
        BizFinderJumpInfo bizFinderJumpInfo = (BizFinderJumpInfo) other;
        return o.b(this.scene, bizFinderJumpInfo.scene) && o.b(this.targetInfo, bizFinderJumpInfo.targetInfo) && o.b(this.allInfoList, bizFinderJumpInfo.allInfoList);
    }

    public final List<BizFinderLiveInfo> getAllInfoList() {
        return this.allInfoList;
    }

    public final Long getScene() {
        return this.scene;
    }

    public final BizFinderLiveInfo getTargetInfo() {
        return this.targetInfo;
    }

    public int hashCode() {
        Long l16 = this.scene;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        BizFinderLiveInfo bizFinderLiveInfo = this.targetInfo;
        int iHashCode2 = (iHashCode + (bizFinderLiveInfo == null ? 0 : bizFinderLiveInfo.hashCode())) * 31;
        List<BizFinderLiveInfo> list = this.allInfoList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[3];
        objArr[0] = this.scene;
        BizFinderLiveInfo bizFinderLiveInfo = this.targetInfo;
        objArr[1] = bizFinderLiveInfo != null ? bizFinderLiveInfo.toList() : null;
        objArr[2] = this.allInfoList;
        return c0.i(objArr);
    }

    public String toString() {
        return "BizFinderJumpInfo(scene=" + this.scene + ", targetInfo=" + this.targetInfo + ", allInfoList=" + this.allInfoList + ')';
    }

    public BizFinderJumpInfo(Long l16, BizFinderLiveInfo bizFinderLiveInfo, List<BizFinderLiveInfo> list) {
        this.scene = l16;
        this.targetInfo = bizFinderLiveInfo;
        this.allInfoList = list;
    }

    public /* synthetic */ BizFinderJumpInfo(Long l16, BizFinderLiveInfo bizFinderLiveInfo, List list, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : bizFinderLiveInfo, (i16 & 4) != 0 ? null : list);
    }
}
