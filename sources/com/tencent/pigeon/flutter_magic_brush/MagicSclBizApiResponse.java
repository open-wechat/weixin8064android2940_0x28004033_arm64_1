package com.tencent.pigeon.flutter_magic_brush;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019J\t\u0010\u001a\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/pigeon/flutter_magic_brush/MagicSclBizApiResponse;", "", "errCode", "", "errMsg", "", "data", "", "(JLjava/lang/String;[B)V", "getData", "()[B", "getErrCode", "()J", "getErrMsg", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class MagicSclBizApiResponse {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final byte[] data;
    private final long errCode;
    private final String errMsg;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_magic_brush/MagicSclBizApiResponse$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_magic_brush/MagicSclBizApiResponse;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final MagicSclBizApiResponse fromList(List<? extends Object> list) {
            long jLongValue;
            o.g(list, "list");
            Object obj = list.get(0);
            if (obj instanceof Integer) {
                jLongValue = ((Number) obj).intValue();
            } else {
                o.e(obj, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj).longValue();
            }
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            return new MagicSclBizApiResponse(jLongValue, (String) obj2, (byte[]) list.get(2));
        }
    }

    public MagicSclBizApiResponse(long j16, String errMsg, byte[] bArr) {
        o.g(errMsg, "errMsg");
        this.errCode = j16;
        this.errMsg = errMsg;
        this.data = bArr;
    }

    public static /* synthetic */ MagicSclBizApiResponse copy$default(MagicSclBizApiResponse magicSclBizApiResponse, long j16, String str, byte[] bArr, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = magicSclBizApiResponse.errCode;
        }
        if ((i16 & 2) != 0) {
            str = magicSclBizApiResponse.errMsg;
        }
        if ((i16 & 4) != 0) {
            bArr = magicSclBizApiResponse.data;
        }
        return magicSclBizApiResponse.copy(j16, str, bArr);
    }

    /* renamed from: component1, reason: from getter */
    public final long getErrCode() {
        return this.errCode;
    }

    /* renamed from: component2, reason: from getter */
    public final String getErrMsg() {
        return this.errMsg;
    }

    /* renamed from: component3, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    public final MagicSclBizApiResponse copy(long errCode, String errMsg, byte[] data) {
        o.g(errMsg, "errMsg");
        return new MagicSclBizApiResponse(errCode, errMsg, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MagicSclBizApiResponse)) {
            return false;
        }
        MagicSclBizApiResponse magicSclBizApiResponse = (MagicSclBizApiResponse) other;
        return this.errCode == magicSclBizApiResponse.errCode && o.b(this.errMsg, magicSclBizApiResponse.errMsg) && o.b(this.data, magicSclBizApiResponse.data);
    }

    public final byte[] getData() {
        return this.data;
    }

    public final long getErrCode() {
        return this.errCode;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.errCode) * 31) + this.errMsg.hashCode()) * 31;
        byte[] bArr = this.data;
        return iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr));
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.errCode), this.errMsg, this.data);
    }

    public String toString() {
        return "MagicSclBizApiResponse(errCode=" + this.errCode + ", errMsg=" + this.errMsg + ", data=" + Arrays.toString(this.data) + ')';
    }

    public /* synthetic */ MagicSclBizApiResponse(long j16, String str, byte[] bArr, int i16, i iVar) {
        this(j16, str, (i16 & 4) != 0 ? null : bArr);
    }
}
