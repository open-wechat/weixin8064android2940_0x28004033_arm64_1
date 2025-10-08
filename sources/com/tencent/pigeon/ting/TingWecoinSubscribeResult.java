package com.tencent.pigeon.ting;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/pigeon/ting/TingWecoinSubscribeResult;", "", "status", "", "scheme", "", "succHalfPanel", "(J[B[B)V", "getScheme", "()[B", "getStatus", "()J", "getSuccHalfPanel", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class TingWecoinSubscribeResult {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final byte[] scheme;
    private final long status;
    private final byte[] succHalfPanel;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/ting/TingWecoinSubscribeResult$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/ting/TingWecoinSubscribeResult;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final TingWecoinSubscribeResult fromList(List<? extends Object> list) {
            long jLongValue;
            o.g(list, "list");
            Object obj = list.get(0);
            if (obj instanceof Integer) {
                jLongValue = ((Number) obj).intValue();
            } else {
                o.e(obj, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj).longValue();
            }
            return new TingWecoinSubscribeResult(jLongValue, (byte[]) list.get(1), (byte[]) list.get(2));
        }
    }

    public TingWecoinSubscribeResult(long j16, byte[] bArr, byte[] bArr2) {
        this.status = j16;
        this.scheme = bArr;
        this.succHalfPanel = bArr2;
    }

    public static /* synthetic */ TingWecoinSubscribeResult copy$default(TingWecoinSubscribeResult tingWecoinSubscribeResult, long j16, byte[] bArr, byte[] bArr2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = tingWecoinSubscribeResult.status;
        }
        if ((i16 & 2) != 0) {
            bArr = tingWecoinSubscribeResult.scheme;
        }
        if ((i16 & 4) != 0) {
            bArr2 = tingWecoinSubscribeResult.succHalfPanel;
        }
        return tingWecoinSubscribeResult.copy(j16, bArr, bArr2);
    }

    /* renamed from: component1, reason: from getter */
    public final long getStatus() {
        return this.status;
    }

    /* renamed from: component2, reason: from getter */
    public final byte[] getScheme() {
        return this.scheme;
    }

    /* renamed from: component3, reason: from getter */
    public final byte[] getSuccHalfPanel() {
        return this.succHalfPanel;
    }

    public final TingWecoinSubscribeResult copy(long status, byte[] scheme, byte[] succHalfPanel) {
        return new TingWecoinSubscribeResult(status, scheme, succHalfPanel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TingWecoinSubscribeResult)) {
            return false;
        }
        TingWecoinSubscribeResult tingWecoinSubscribeResult = (TingWecoinSubscribeResult) other;
        return this.status == tingWecoinSubscribeResult.status && o.b(this.scheme, tingWecoinSubscribeResult.scheme) && o.b(this.succHalfPanel, tingWecoinSubscribeResult.succHalfPanel);
    }

    public final byte[] getScheme() {
        return this.scheme;
    }

    public final long getStatus() {
        return this.status;
    }

    public final byte[] getSuccHalfPanel() {
        return this.succHalfPanel;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.status) * 31;
        byte[] bArr = this.scheme;
        int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        byte[] bArr2 = this.succHalfPanel;
        return iHashCode2 + (bArr2 != null ? Arrays.hashCode(bArr2) : 0);
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.status), this.scheme, this.succHalfPanel);
    }

    public String toString() {
        return "TingWecoinSubscribeResult(status=" + this.status + ", scheme=" + Arrays.toString(this.scheme) + ", succHalfPanel=" + Arrays.toString(this.succHalfPanel) + ')';
    }

    public /* synthetic */ TingWecoinSubscribeResult(long j16, byte[] bArr, byte[] bArr2, int i16, i iVar) {
        this(j16, (i16 & 2) != 0 ? null : bArr, (i16 & 4) != 0 ? null : bArr2);
    }
}
