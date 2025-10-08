package com.tencent.pigeon.biz;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB=\u0012\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\tJ\u0013\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJF\u0010\u0015\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\r\u00a8\u0006 "}, d2 = {"Lcom/tencent/pigeon/biz/BizImageSelectInfo;", "", "imgList", "", "Lcom/tencent/pigeon/biz/BizSelectPhotoInfo;", "ratioW", "", "ratioH", "picFromScene", "(Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getImgList", "()Ljava/util/List;", "getPicFromScene", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRatioH", "getRatioW", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/tencent/pigeon/biz/BizImageSelectInfo;", "equals", "", "other", "hashCode", "", "toList", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class BizImageSelectInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<BizSelectPhotoInfo> imgList;
    private final Long picFromScene;
    private final Long ratioH;
    private final Long ratioW;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/BizImageSelectInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/BizImageSelectInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizImageSelectInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            List list2 = (List) list.get(0);
            Object obj = list.get(1);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(2);
            Long lValueOf2 = obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2;
            Object obj3 = list.get(3);
            return new BizImageSelectInfo(list2, lValueOf, lValueOf2, obj3 instanceof Integer ? Long.valueOf(((Number) obj3).intValue()) : (Long) obj3);
        }
    }

    public BizImageSelectInfo() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BizImageSelectInfo copy$default(BizImageSelectInfo bizImageSelectInfo, List list, Long l16, Long l17, Long l18, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            list = bizImageSelectInfo.imgList;
        }
        if ((i16 & 2) != 0) {
            l16 = bizImageSelectInfo.ratioW;
        }
        if ((i16 & 4) != 0) {
            l17 = bizImageSelectInfo.ratioH;
        }
        if ((i16 & 8) != 0) {
            l18 = bizImageSelectInfo.picFromScene;
        }
        return bizImageSelectInfo.copy(list, l16, l17, l18);
    }

    public final List<BizSelectPhotoInfo> component1() {
        return this.imgList;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getRatioW() {
        return this.ratioW;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getRatioH() {
        return this.ratioH;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getPicFromScene() {
        return this.picFromScene;
    }

    public final BizImageSelectInfo copy(List<BizSelectPhotoInfo> imgList, Long ratioW, Long ratioH, Long picFromScene) {
        return new BizImageSelectInfo(imgList, ratioW, ratioH, picFromScene);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizImageSelectInfo)) {
            return false;
        }
        BizImageSelectInfo bizImageSelectInfo = (BizImageSelectInfo) other;
        return o.b(this.imgList, bizImageSelectInfo.imgList) && o.b(this.ratioW, bizImageSelectInfo.ratioW) && o.b(this.ratioH, bizImageSelectInfo.ratioH) && o.b(this.picFromScene, bizImageSelectInfo.picFromScene);
    }

    public final List<BizSelectPhotoInfo> getImgList() {
        return this.imgList;
    }

    public final Long getPicFromScene() {
        return this.picFromScene;
    }

    public final Long getRatioH() {
        return this.ratioH;
    }

    public final Long getRatioW() {
        return this.ratioW;
    }

    public int hashCode() {
        List<BizSelectPhotoInfo> list = this.imgList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Long l16 = this.ratioW;
        int iHashCode2 = (iHashCode + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.ratioH;
        int iHashCode3 = (iHashCode2 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Long l18 = this.picFromScene;
        return iHashCode3 + (l18 != null ? l18.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.imgList, this.ratioW, this.ratioH, this.picFromScene);
    }

    public String toString() {
        return "BizImageSelectInfo(imgList=" + this.imgList + ", ratioW=" + this.ratioW + ", ratioH=" + this.ratioH + ", picFromScene=" + this.picFromScene + ')';
    }

    public BizImageSelectInfo(List<BizSelectPhotoInfo> list, Long l16, Long l17, Long l18) {
        this.imgList = list;
        this.ratioW = l16;
        this.ratioH = l17;
        this.picFromScene = l18;
    }

    public /* synthetic */ BizImageSelectInfo(List list, Long l16, Long l17, Long l18, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : list, (i16 & 2) != 0 ? null : l16, (i16 & 4) != 0 ? null : l17, (i16 & 8) != 0 ? null : l18);
    }
}
