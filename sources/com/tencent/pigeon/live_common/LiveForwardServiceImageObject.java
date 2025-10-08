package com.tencent.pigeon.live_common;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000b\u00a8\u0006\u001d"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveForwardServiceImageObject;", "", "buff", "", "width", "", "height", "([BLjava/lang/Double;Ljava/lang/Double;)V", "getBuff", "()[B", "getHeight", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getWidth", "component1", "component2", "component3", "copy", "([BLjava/lang/Double;Ljava/lang/Double;)Lcom/tencent/pigeon/live_common/LiveForwardServiceImageObject;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class LiveForwardServiceImageObject {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final byte[] buff;
    private final Double height;
    private final Double width;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveForwardServiceImageObject$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/live_common/LiveForwardServiceImageObject;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final LiveForwardServiceImageObject fromList(List<? extends Object> list) {
            o.g(list, "list");
            return new LiveForwardServiceImageObject((byte[]) list.get(0), (Double) list.get(1), (Double) list.get(2));
        }
    }

    public LiveForwardServiceImageObject() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ LiveForwardServiceImageObject copy$default(LiveForwardServiceImageObject liveForwardServiceImageObject, byte[] bArr, Double d16, Double d17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            bArr = liveForwardServiceImageObject.buff;
        }
        if ((i16 & 2) != 0) {
            d16 = liveForwardServiceImageObject.width;
        }
        if ((i16 & 4) != 0) {
            d17 = liveForwardServiceImageObject.height;
        }
        return liveForwardServiceImageObject.copy(bArr, d16, d17);
    }

    /* renamed from: component1, reason: from getter */
    public final byte[] getBuff() {
        return this.buff;
    }

    /* renamed from: component2, reason: from getter */
    public final Double getWidth() {
        return this.width;
    }

    /* renamed from: component3, reason: from getter */
    public final Double getHeight() {
        return this.height;
    }

    public final LiveForwardServiceImageObject copy(byte[] buff, Double width, Double height) {
        return new LiveForwardServiceImageObject(buff, width, height);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LiveForwardServiceImageObject)) {
            return false;
        }
        LiveForwardServiceImageObject liveForwardServiceImageObject = (LiveForwardServiceImageObject) other;
        return o.b(this.buff, liveForwardServiceImageObject.buff) && o.b(this.width, liveForwardServiceImageObject.width) && o.b(this.height, liveForwardServiceImageObject.height);
    }

    public final byte[] getBuff() {
        return this.buff;
    }

    public final Double getHeight() {
        return this.height;
    }

    public final Double getWidth() {
        return this.width;
    }

    public int hashCode() {
        byte[] bArr = this.buff;
        int iHashCode = (bArr == null ? 0 : Arrays.hashCode(bArr)) * 31;
        Double d16 = this.width;
        int iHashCode2 = (iHashCode + (d16 == null ? 0 : d16.hashCode())) * 31;
        Double d17 = this.height;
        return iHashCode2 + (d17 != null ? d17.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.buff, this.width, this.height);
    }

    public String toString() {
        return "LiveForwardServiceImageObject(buff=" + Arrays.toString(this.buff) + ", width=" + this.width + ", height=" + this.height + ')';
    }

    public LiveForwardServiceImageObject(byte[] bArr, Double d16, Double d17) {
        this.buff = bArr;
        this.width = d16;
        this.height = d17;
    }

    public /* synthetic */ LiveForwardServiceImageObject(byte[] bArr, Double d16, Double d17, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : bArr, (i16 & 2) != 0 ? null : d16, (i16 & 4) != 0 ? null : d17);
    }
}
