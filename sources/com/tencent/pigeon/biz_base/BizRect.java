package com.tencent.pigeon.biz_base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ>\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001aJ\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\r\u0010\t\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizRect;", "", "left", "", "top", "right", "bottom", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "getBottom", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLeft", "getRight", "getTop", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lcom/tencent/pigeon/biz_base/BizRect;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class BizRect {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Double bottom;
    private final Double left;
    private final Double right;
    private final Double top;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizRect$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/BizRect;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizRect fromList(List<? extends Object> list) {
            o.g(list, "list");
            return new BizRect((Double) list.get(0), (Double) list.get(1), (Double) list.get(2), (Double) list.get(3));
        }
    }

    public BizRect() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ BizRect copy$default(BizRect bizRect, Double d16, Double d17, Double d18, Double d19, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            d16 = bizRect.left;
        }
        if ((i16 & 2) != 0) {
            d17 = bizRect.top;
        }
        if ((i16 & 4) != 0) {
            d18 = bizRect.right;
        }
        if ((i16 & 8) != 0) {
            d19 = bizRect.bottom;
        }
        return bizRect.copy(d16, d17, d18, d19);
    }

    /* renamed from: component1, reason: from getter */
    public final Double getLeft() {
        return this.left;
    }

    /* renamed from: component2, reason: from getter */
    public final Double getTop() {
        return this.top;
    }

    /* renamed from: component3, reason: from getter */
    public final Double getRight() {
        return this.right;
    }

    /* renamed from: component4, reason: from getter */
    public final Double getBottom() {
        return this.bottom;
    }

    public final BizRect copy(Double left, Double top, Double right, Double bottom) {
        return new BizRect(left, top, right, bottom);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizRect)) {
            return false;
        }
        BizRect bizRect = (BizRect) other;
        return o.b(this.left, bizRect.left) && o.b(this.top, bizRect.top) && o.b(this.right, bizRect.right) && o.b(this.bottom, bizRect.bottom);
    }

    public final Double getBottom() {
        return this.bottom;
    }

    public final Double getLeft() {
        return this.left;
    }

    public final Double getRight() {
        return this.right;
    }

    public final Double getTop() {
        return this.top;
    }

    public int hashCode() {
        Double d16 = this.left;
        int iHashCode = (d16 == null ? 0 : d16.hashCode()) * 31;
        Double d17 = this.top;
        int iHashCode2 = (iHashCode + (d17 == null ? 0 : d17.hashCode())) * 31;
        Double d18 = this.right;
        int iHashCode3 = (iHashCode2 + (d18 == null ? 0 : d18.hashCode())) * 31;
        Double d19 = this.bottom;
        return iHashCode3 + (d19 != null ? d19.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.left, this.top, this.right, this.bottom);
    }

    public String toString() {
        return "BizRect(left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + ')';
    }

    public BizRect(Double d16, Double d17, Double d18, Double d19) {
        this.left = d16;
        this.top = d17;
        this.right = d18;
        this.bottom = d19;
    }

    public /* synthetic */ BizRect(Double d16, Double d17, Double d18, Double d19, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : d16, (i16 & 2) != 0 ? null : d17, (i16 & 4) != 0 ? null : d18, (i16 & 8) != 0 ? null : d19);
    }
}
