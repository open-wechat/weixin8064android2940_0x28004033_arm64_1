package com.tencent.pigeon.mega_video;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJJ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001fJ\t\u0010 \u001a\u00020!H\u00d6\u0001R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0011\u0010\u000b\u00a8\u0006#"}, d2 = {"Lcom/tencent/pigeon/mega_video/LVSnapshotInfo;", "", "imageBytes", "", "x", "", "y", "width", "height", "([BLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "getHeight", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getImageBytes", "()[B", "getWidth", "getX", "getY", "component1", "component2", "component3", "component4", "component5", "copy", "([BLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lcom/tencent/pigeon/mega_video/LVSnapshotInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final /* data */ class LVSnapshotInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Double height;
    private final byte[] imageBytes;
    private final Double width;
    private final Double x;
    private final Double y;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/mega_video/LVSnapshotInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/mega_video/LVSnapshotInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final LVSnapshotInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            return new LVSnapshotInfo((byte[]) list.get(0), (Double) list.get(1), (Double) list.get(2), (Double) list.get(3), (Double) list.get(4));
        }
    }

    public LVSnapshotInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ LVSnapshotInfo copy$default(LVSnapshotInfo lVSnapshotInfo, byte[] bArr, Double d16, Double d17, Double d18, Double d19, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            bArr = lVSnapshotInfo.imageBytes;
        }
        if ((i16 & 2) != 0) {
            d16 = lVSnapshotInfo.x;
        }
        Double d26 = d16;
        if ((i16 & 4) != 0) {
            d17 = lVSnapshotInfo.y;
        }
        Double d27 = d17;
        if ((i16 & 8) != 0) {
            d18 = lVSnapshotInfo.width;
        }
        Double d28 = d18;
        if ((i16 & 16) != 0) {
            d19 = lVSnapshotInfo.height;
        }
        return lVSnapshotInfo.copy(bArr, d26, d27, d28, d19);
    }

    /* renamed from: component1, reason: from getter */
    public final byte[] getImageBytes() {
        return this.imageBytes;
    }

    /* renamed from: component2, reason: from getter */
    public final Double getX() {
        return this.x;
    }

    /* renamed from: component3, reason: from getter */
    public final Double getY() {
        return this.y;
    }

    /* renamed from: component4, reason: from getter */
    public final Double getWidth() {
        return this.width;
    }

    /* renamed from: component5, reason: from getter */
    public final Double getHeight() {
        return this.height;
    }

    public final LVSnapshotInfo copy(byte[] imageBytes, Double x16, Double y16, Double width, Double height) {
        return new LVSnapshotInfo(imageBytes, x16, y16, width, height);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LVSnapshotInfo)) {
            return false;
        }
        LVSnapshotInfo lVSnapshotInfo = (LVSnapshotInfo) other;
        return o.b(this.imageBytes, lVSnapshotInfo.imageBytes) && o.b(this.x, lVSnapshotInfo.x) && o.b(this.y, lVSnapshotInfo.y) && o.b(this.width, lVSnapshotInfo.width) && o.b(this.height, lVSnapshotInfo.height);
    }

    public final Double getHeight() {
        return this.height;
    }

    public final byte[] getImageBytes() {
        return this.imageBytes;
    }

    public final Double getWidth() {
        return this.width;
    }

    public final Double getX() {
        return this.x;
    }

    public final Double getY() {
        return this.y;
    }

    public int hashCode() {
        byte[] bArr = this.imageBytes;
        int iHashCode = (bArr == null ? 0 : Arrays.hashCode(bArr)) * 31;
        Double d16 = this.x;
        int iHashCode2 = (iHashCode + (d16 == null ? 0 : d16.hashCode())) * 31;
        Double d17 = this.y;
        int iHashCode3 = (iHashCode2 + (d17 == null ? 0 : d17.hashCode())) * 31;
        Double d18 = this.width;
        int iHashCode4 = (iHashCode3 + (d18 == null ? 0 : d18.hashCode())) * 31;
        Double d19 = this.height;
        return iHashCode4 + (d19 != null ? d19.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.imageBytes, this.x, this.y, this.width, this.height);
    }

    public String toString() {
        return "LVSnapshotInfo(imageBytes=" + Arrays.toString(this.imageBytes) + ", x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", height=" + this.height + ')';
    }

    public LVSnapshotInfo(byte[] bArr, Double d16, Double d17, Double d18, Double d19) {
        this.imageBytes = bArr;
        this.x = d16;
        this.y = d17;
        this.width = d18;
        this.height = d19;
    }

    public /* synthetic */ LVSnapshotInfo(byte[] bArr, Double d16, Double d17, Double d18, Double d19, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : bArr, (i16 & 2) != 0 ? null : d16, (i16 & 4) != 0 ? null : d17, (i16 & 8) != 0 ? null : d18, (i16 & 16) != 0 ? null : d19);
    }
}
