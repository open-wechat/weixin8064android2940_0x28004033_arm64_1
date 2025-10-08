package com.tencent.pigeon.ecs;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019J\t\u0010\u001a\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/pigeon/ecs/EcsNativeRouterResponse;", "", "errCode", "", "errMsg", "", "data", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getData", "()Ljava/lang/String;", "getErrCode", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getErrMsg", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/tencent/pigeon/ecs/EcsNativeRouterResponse;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class EcsNativeRouterResponse {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String data;
    private final Long errCode;
    private final String errMsg;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/ecs/EcsNativeRouterResponse$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/ecs/EcsNativeRouterResponse;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final EcsNativeRouterResponse fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            return new EcsNativeRouterResponse(obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj, (String) list.get(1), (String) list.get(2));
        }
    }

    public EcsNativeRouterResponse() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ EcsNativeRouterResponse copy$default(EcsNativeRouterResponse ecsNativeRouterResponse, Long l16, String str, String str2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = ecsNativeRouterResponse.errCode;
        }
        if ((i16 & 2) != 0) {
            str = ecsNativeRouterResponse.errMsg;
        }
        if ((i16 & 4) != 0) {
            str2 = ecsNativeRouterResponse.data;
        }
        return ecsNativeRouterResponse.copy(l16, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getErrCode() {
        return this.errCode;
    }

    /* renamed from: component2, reason: from getter */
    public final String getErrMsg() {
        return this.errMsg;
    }

    /* renamed from: component3, reason: from getter */
    public final String getData() {
        return this.data;
    }

    public final EcsNativeRouterResponse copy(Long errCode, String errMsg, String data) {
        return new EcsNativeRouterResponse(errCode, errMsg, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EcsNativeRouterResponse)) {
            return false;
        }
        EcsNativeRouterResponse ecsNativeRouterResponse = (EcsNativeRouterResponse) other;
        return o.b(this.errCode, ecsNativeRouterResponse.errCode) && o.b(this.errMsg, ecsNativeRouterResponse.errMsg) && o.b(this.data, ecsNativeRouterResponse.data);
    }

    public final String getData() {
        return this.data;
    }

    public final Long getErrCode() {
        return this.errCode;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public int hashCode() {
        Long l16 = this.errCode;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        String str = this.errMsg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.data;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.errCode, this.errMsg, this.data);
    }

    public String toString() {
        return "EcsNativeRouterResponse(errCode=" + this.errCode + ", errMsg=" + this.errMsg + ", data=" + this.data + ')';
    }

    public EcsNativeRouterResponse(Long l16, String str, String str2) {
        this.errCode = l16;
        this.errMsg = str;
        this.data = str2;
    }

    public /* synthetic */ EcsNativeRouterResponse(Long l16, String str, String str2, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : str, (i16 & 4) != 0 ? null : str2);
    }
}
