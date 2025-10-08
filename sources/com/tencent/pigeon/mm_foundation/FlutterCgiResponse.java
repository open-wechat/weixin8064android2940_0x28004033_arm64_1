package com.tencent.pigeon.mm_foundation;

import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/pigeon/mm_foundation/FlutterCgiResponse;", "", "errorType", "", OpenSDKTool4Assistant.EXTRA_ERROR_CODE, "data", "", "(JJ[B)V", "getData", "()[B", "getErrorCode", "()J", "getErrorType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class FlutterCgiResponse {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final byte[] data;
    private final long errorCode;
    private final long errorType;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/mm_foundation/FlutterCgiResponse$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/mm_foundation/FlutterCgiResponse;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FlutterCgiResponse fromList(List<? extends Object> list) {
            long jLongValue;
            long jLongValue2;
            o.g(list, "list");
            Object obj = list.get(0);
            if (obj instanceof Integer) {
                jLongValue = ((Number) obj).intValue();
            } else {
                o.e(obj, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj).longValue();
            }
            long j16 = jLongValue;
            Object obj2 = list.get(1);
            if (obj2 instanceof Integer) {
                jLongValue2 = ((Number) obj2).intValue();
            } else {
                o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                jLongValue2 = ((Long) obj2).longValue();
            }
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.ByteArray");
            return new FlutterCgiResponse(j16, jLongValue2, (byte[]) obj3);
        }
    }

    public FlutterCgiResponse(long j16, long j17, byte[] data) {
        o.g(data, "data");
        this.errorType = j16;
        this.errorCode = j17;
        this.data = data;
    }

    public static /* synthetic */ FlutterCgiResponse copy$default(FlutterCgiResponse flutterCgiResponse, long j16, long j17, byte[] bArr, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = flutterCgiResponse.errorType;
        }
        long j18 = j16;
        if ((i16 & 2) != 0) {
            j17 = flutterCgiResponse.errorCode;
        }
        long j19 = j17;
        if ((i16 & 4) != 0) {
            bArr = flutterCgiResponse.data;
        }
        return flutterCgiResponse.copy(j18, j19, bArr);
    }

    /* renamed from: component1, reason: from getter */
    public final long getErrorType() {
        return this.errorType;
    }

    /* renamed from: component2, reason: from getter */
    public final long getErrorCode() {
        return this.errorCode;
    }

    /* renamed from: component3, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    public final FlutterCgiResponse copy(long errorType, long j16, byte[] data) {
        o.g(data, "data");
        return new FlutterCgiResponse(errorType, j16, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlutterCgiResponse)) {
            return false;
        }
        FlutterCgiResponse flutterCgiResponse = (FlutterCgiResponse) other;
        return this.errorType == flutterCgiResponse.errorType && this.errorCode == flutterCgiResponse.errorCode && o.b(this.data, flutterCgiResponse.data);
    }

    public final byte[] getData() {
        return this.data;
    }

    public final long getErrorCode() {
        return this.errorCode;
    }

    public final long getErrorType() {
        return this.errorType;
    }

    public int hashCode() {
        return (((Long.hashCode(this.errorType) * 31) + Long.hashCode(this.errorCode)) * 31) + Arrays.hashCode(this.data);
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.errorType), Long.valueOf(this.errorCode), this.data);
    }

    public String toString() {
        return "FlutterCgiResponse(errorType=" + this.errorType + ", errorCode=" + this.errorCode + ", data=" + Arrays.toString(this.data) + ')';
    }
}
