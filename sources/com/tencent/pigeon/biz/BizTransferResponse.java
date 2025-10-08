package com.tencent.pigeon.biz;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oa.b;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u001b\u0010\u0019\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\nH\u00c6\u0003JQ\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\nH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010 J\t\u0010!\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR#\u0010\t\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006#"}, d2 = {"Lcom/tencent/pigeon/biz/BizTransferResponse;", "", b.SUCCESS, "", "code", "", "msg", "", "data", "respHeaders", "", "(ZJLjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getCode", "()J", "getData", "()Ljava/lang/String;", "getMsg", "getRespHeaders", "()Ljava/util/Map;", "getSuccess", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class BizTransferResponse {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long code;
    private final String data;
    private final String msg;
    private final Map<String, String> respHeaders;
    private final boolean success;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/BizTransferResponse$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/BizTransferResponse;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizTransferResponse fromList(List<? extends Object> list) {
            long jLongValue;
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            Object obj2 = list.get(1);
            if (obj2 instanceof Integer) {
                jLongValue = ((Number) obj2).intValue();
            } else {
                o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj2).longValue();
            }
            return new BizTransferResponse(zBooleanValue, jLongValue, (String) list.get(2), (String) list.get(3), (Map) list.get(4));
        }
    }

    public BizTransferResponse(boolean z16, long j16, String str, String str2, Map<String, String> map) {
        this.success = z16;
        this.code = j16;
        this.msg = str;
        this.data = str2;
        this.respHeaders = map;
    }

    public static /* synthetic */ BizTransferResponse copy$default(BizTransferResponse bizTransferResponse, boolean z16, long j16, String str, String str2, Map map, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = bizTransferResponse.success;
        }
        if ((i16 & 2) != 0) {
            j16 = bizTransferResponse.code;
        }
        long j17 = j16;
        if ((i16 & 4) != 0) {
            str = bizTransferResponse.msg;
        }
        String str3 = str;
        if ((i16 & 8) != 0) {
            str2 = bizTransferResponse.data;
        }
        String str4 = str2;
        if ((i16 & 16) != 0) {
            map = bizTransferResponse.respHeaders;
        }
        return bizTransferResponse.copy(z16, j17, str3, str4, map);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final long getCode() {
        return this.code;
    }

    /* renamed from: component3, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* renamed from: component4, reason: from getter */
    public final String getData() {
        return this.data;
    }

    public final Map<String, String> component5() {
        return this.respHeaders;
    }

    public final BizTransferResponse copy(boolean z16, long code, String msg, String data, Map<String, String> respHeaders) {
        return new BizTransferResponse(z16, code, msg, data, respHeaders);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizTransferResponse)) {
            return false;
        }
        BizTransferResponse bizTransferResponse = (BizTransferResponse) other;
        return this.success == bizTransferResponse.success && this.code == bizTransferResponse.code && o.b(this.msg, bizTransferResponse.msg) && o.b(this.data, bizTransferResponse.data) && o.b(this.respHeaders, bizTransferResponse.respHeaders);
    }

    public final long getCode() {
        return this.code;
    }

    public final String getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final Map<String, String> getRespHeaders() {
        return this.respHeaders;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.success) * 31) + Long.hashCode(this.code)) * 31;
        String str = this.msg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.data;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.respHeaders;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(Boolean.valueOf(this.success), Long.valueOf(this.code), this.msg, this.data, this.respHeaders);
    }

    public String toString() {
        return "BizTransferResponse(success=" + this.success + ", code=" + this.code + ", msg=" + this.msg + ", data=" + this.data + ", respHeaders=" + this.respHeaders + ')';
    }

    public /* synthetic */ BizTransferResponse(boolean z16, long j16, String str, String str2, Map map, int i16, i iVar) {
        this(z16, j16, (i16 & 4) != 0 ? null : str, (i16 & 8) != 0 ? null : str2, (i16 & 16) != 0 ? null : map);
    }
}
