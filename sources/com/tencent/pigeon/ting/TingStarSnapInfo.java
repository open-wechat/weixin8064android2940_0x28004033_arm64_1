package com.tencent.pigeon.ting;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u00c6\u0003JJ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001fJ\t\u0010 \u001a\u00020!H\u00d6\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\r\u00a8\u0006#"}, d2 = {"Lcom/tencent/pigeon/ting/TingStarSnapInfo;", "", "left", "", "top", "width", "height", "buffer", "", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;[B)V", "getBuffer", "()[B", "getHeight", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLeft", "getTop", "getWidth", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;[B)Lcom/tencent/pigeon/ting/TingStarSnapInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final /* data */ class TingStarSnapInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final byte[] buffer;
    private final Double height;
    private final Double left;
    private final Double top;
    private final Double width;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/ting/TingStarSnapInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/ting/TingStarSnapInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final TingStarSnapInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            return new TingStarSnapInfo((Double) list.get(0), (Double) list.get(1), (Double) list.get(2), (Double) list.get(3), (byte[]) list.get(4));
        }
    }

    public TingStarSnapInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ TingStarSnapInfo copy$default(TingStarSnapInfo tingStarSnapInfo, Double d16, Double d17, Double d18, Double d19, byte[] bArr, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            d16 = tingStarSnapInfo.left;
        }
        if ((i16 & 2) != 0) {
            d17 = tingStarSnapInfo.top;
        }
        Double d26 = d17;
        if ((i16 & 4) != 0) {
            d18 = tingStarSnapInfo.width;
        }
        Double d27 = d18;
        if ((i16 & 8) != 0) {
            d19 = tingStarSnapInfo.height;
        }
        Double d28 = d19;
        if ((i16 & 16) != 0) {
            bArr = tingStarSnapInfo.buffer;
        }
        return tingStarSnapInfo.copy(d16, d26, d27, d28, bArr);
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
    public final Double getWidth() {
        return this.width;
    }

    /* renamed from: component4, reason: from getter */
    public final Double getHeight() {
        return this.height;
    }

    /* renamed from: component5, reason: from getter */
    public final byte[] getBuffer() {
        return this.buffer;
    }

    public final TingStarSnapInfo copy(Double left, Double top, Double width, Double height, byte[] buffer) {
        return new TingStarSnapInfo(left, top, width, height, buffer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TingStarSnapInfo)) {
            return false;
        }
        TingStarSnapInfo tingStarSnapInfo = (TingStarSnapInfo) other;
        return o.b(this.left, tingStarSnapInfo.left) && o.b(this.top, tingStarSnapInfo.top) && o.b(this.width, tingStarSnapInfo.width) && o.b(this.height, tingStarSnapInfo.height) && o.b(this.buffer, tingStarSnapInfo.buffer);
    }

    public final byte[] getBuffer() {
        return this.buffer;
    }

    public final Double getHeight() {
        return this.height;
    }

    public final Double getLeft() {
        return this.left;
    }

    public final Double getTop() {
        return this.top;
    }

    public final Double getWidth() {
        return this.width;
    }

    public int hashCode() {
        Double d16 = this.left;
        int iHashCode = (d16 == null ? 0 : d16.hashCode()) * 31;
        Double d17 = this.top;
        int iHashCode2 = (iHashCode + (d17 == null ? 0 : d17.hashCode())) * 31;
        Double d18 = this.width;
        int iHashCode3 = (iHashCode2 + (d18 == null ? 0 : d18.hashCode())) * 31;
        Double d19 = this.height;
        int iHashCode4 = (iHashCode3 + (d19 == null ? 0 : d19.hashCode())) * 31;
        byte[] bArr = this.buffer;
        return iHashCode4 + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.left, this.top, this.width, this.height, this.buffer);
    }

    public String toString() {
        return "TingStarSnapInfo(left=" + this.left + ", top=" + this.top + ", width=" + this.width + ", height=" + this.height + ", buffer=" + Arrays.toString(this.buffer) + ')';
    }

    public TingStarSnapInfo(Double d16, Double d17, Double d18, Double d19, byte[] bArr) {
        this.left = d16;
        this.top = d17;
        this.width = d18;
        this.height = d19;
        this.buffer = bArr;
    }

    public /* synthetic */ TingStarSnapInfo(Double d16, Double d17, Double d18, Double d19, byte[] bArr, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : d16, (i16 & 2) != 0 ? null : d17, (i16 & 4) != 0 ? null : d18, (i16 & 8) != 0 ? null : d19, (i16 & 16) != 0 ? null : bArr);
    }
}
