package com.tencent.pigeon.mm_foundation;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\tH\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010 J\t\u0010!\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006#"}, d2 = {"Lcom/tencent/pigeon/mm_foundation/FlutterCgiRequest;", "", "funcId", "", "uri", "", "data", "", "longPolling", "", "longPollingTimeout", "(JLjava/lang/String;[BZJ)V", "getData", "()[B", "getFuncId", "()J", "getLongPolling", "()Z", "getLongPollingTimeout", "getUri", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class FlutterCgiRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final byte[] data;
    private final long funcId;
    private final boolean longPolling;
    private final long longPollingTimeout;
    private final String uri;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/mm_foundation/FlutterCgiRequest$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/mm_foundation/FlutterCgiRequest;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FlutterCgiRequest fromList(List<? extends Object> list) {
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
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.ByteArray");
            byte[] bArr = (byte[]) obj3;
            Object obj4 = list.get(3);
            o.e(obj4, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
            Object obj5 = list.get(4);
            if (obj5 instanceof Integer) {
                jLongValue2 = ((Number) obj5).intValue();
            } else {
                o.e(obj5, "null cannot be cast to non-null type kotlin.Long");
                jLongValue2 = ((Long) obj5).longValue();
            }
            return new FlutterCgiRequest(j16, str, bArr, zBooleanValue, jLongValue2);
        }
    }

    public FlutterCgiRequest(long j16, String uri, byte[] data, boolean z16, long j17) {
        o.g(uri, "uri");
        o.g(data, "data");
        this.funcId = j16;
        this.uri = uri;
        this.data = data;
        this.longPolling = z16;
        this.longPollingTimeout = j17;
    }

    /* renamed from: component1, reason: from getter */
    public final long getFuncId() {
        return this.funcId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    /* renamed from: component3, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getLongPolling() {
        return this.longPolling;
    }

    /* renamed from: component5, reason: from getter */
    public final long getLongPollingTimeout() {
        return this.longPollingTimeout;
    }

    public final FlutterCgiRequest copy(long funcId, String uri, byte[] data, boolean longPolling, long longPollingTimeout) {
        o.g(uri, "uri");
        o.g(data, "data");
        return new FlutterCgiRequest(funcId, uri, data, longPolling, longPollingTimeout);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlutterCgiRequest)) {
            return false;
        }
        FlutterCgiRequest flutterCgiRequest = (FlutterCgiRequest) other;
        return this.funcId == flutterCgiRequest.funcId && o.b(this.uri, flutterCgiRequest.uri) && o.b(this.data, flutterCgiRequest.data) && this.longPolling == flutterCgiRequest.longPolling && this.longPollingTimeout == flutterCgiRequest.longPollingTimeout;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final long getFuncId() {
        return this.funcId;
    }

    public final boolean getLongPolling() {
        return this.longPolling;
    }

    public final long getLongPollingTimeout() {
        return this.longPollingTimeout;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.funcId) * 31) + this.uri.hashCode()) * 31) + Arrays.hashCode(this.data)) * 31) + Boolean.hashCode(this.longPolling)) * 31) + Long.hashCode(this.longPollingTimeout);
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.funcId), this.uri, this.data, Boolean.valueOf(this.longPolling), Long.valueOf(this.longPollingTimeout));
    }

    public String toString() {
        return "FlutterCgiRequest(funcId=" + this.funcId + ", uri=" + this.uri + ", data=" + Arrays.toString(this.data) + ", longPolling=" + this.longPolling + ", longPollingTimeout=" + this.longPollingTimeout + ')';
    }
}
