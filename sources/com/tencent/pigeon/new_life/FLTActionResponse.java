package com.tencent.pigeon.new_life;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u00c6\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001cJ\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/pigeon/new_life/FLTActionResponse;", "", "cmdId", "", "errCode", "", "errMsg", TPReportKeys.Common.COMMON_PROTO, "Lcom/tencent/pigeon/new_life/FLTPlatformProto;", "(Ljava/lang/String;JLjava/lang/String;Lcom/tencent/pigeon/new_life/FLTPlatformProto;)V", "getCmdId", "()Ljava/lang/String;", "getErrCode", "()J", "getErrMsg", "getProto", "()Lcom/tencent/pigeon/new_life/FLTPlatformProto;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes14.dex */
public final /* data */ class FLTActionResponse {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String cmdId;
    private final long errCode;
    private final String errMsg;
    private final FLTPlatformProto proto;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/new_life/FLTActionResponse$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/new_life/FLTActionResponse;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FLTActionResponse fromList(List<? extends Object> list) {
            long jLongValue;
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            Object obj2 = list.get(1);
            if (obj2 instanceof Integer) {
                jLongValue = ((Number) obj2).intValue();
            } else {
                o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj2).longValue();
            }
            long j16 = jLongValue;
            String str2 = (String) list.get(2);
            List<? extends Object> list2 = (List) list.get(3);
            return new FLTActionResponse(str, j16, str2, list2 != null ? FLTPlatformProto.INSTANCE.fromList(list2) : null);
        }
    }

    public FLTActionResponse(String cmdId, long j16, String str, FLTPlatformProto fLTPlatformProto) {
        o.g(cmdId, "cmdId");
        this.cmdId = cmdId;
        this.errCode = j16;
        this.errMsg = str;
        this.proto = fLTPlatformProto;
    }

    public static /* synthetic */ FLTActionResponse copy$default(FLTActionResponse fLTActionResponse, String str, long j16, String str2, FLTPlatformProto fLTPlatformProto, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = fLTActionResponse.cmdId;
        }
        if ((i16 & 2) != 0) {
            j16 = fLTActionResponse.errCode;
        }
        long j17 = j16;
        if ((i16 & 4) != 0) {
            str2 = fLTActionResponse.errMsg;
        }
        String str3 = str2;
        if ((i16 & 8) != 0) {
            fLTPlatformProto = fLTActionResponse.proto;
        }
        return fLTActionResponse.copy(str, j17, str3, fLTPlatformProto);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCmdId() {
        return this.cmdId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getErrCode() {
        return this.errCode;
    }

    /* renamed from: component3, reason: from getter */
    public final String getErrMsg() {
        return this.errMsg;
    }

    /* renamed from: component4, reason: from getter */
    public final FLTPlatformProto getProto() {
        return this.proto;
    }

    public final FLTActionResponse copy(String cmdId, long errCode, String errMsg, FLTPlatformProto fLTPlatformProto) {
        o.g(cmdId, "cmdId");
        return new FLTActionResponse(cmdId, errCode, errMsg, fLTPlatformProto);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FLTActionResponse)) {
            return false;
        }
        FLTActionResponse fLTActionResponse = (FLTActionResponse) other;
        return o.b(this.cmdId, fLTActionResponse.cmdId) && this.errCode == fLTActionResponse.errCode && o.b(this.errMsg, fLTActionResponse.errMsg) && o.b(this.proto, fLTActionResponse.proto);
    }

    public final String getCmdId() {
        return this.cmdId;
    }

    public final long getErrCode() {
        return this.errCode;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final FLTPlatformProto getProto() {
        return this.proto;
    }

    public int hashCode() {
        int iHashCode = ((this.cmdId.hashCode() * 31) + Long.hashCode(this.errCode)) * 31;
        String str = this.errMsg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        FLTPlatformProto fLTPlatformProto = this.proto;
        return iHashCode2 + (fLTPlatformProto != null ? fLTPlatformProto.hashCode() : 0);
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[4];
        objArr[0] = this.cmdId;
        objArr[1] = Long.valueOf(this.errCode);
        objArr[2] = this.errMsg;
        FLTPlatformProto fLTPlatformProto = this.proto;
        objArr[3] = fLTPlatformProto != null ? fLTPlatformProto.toList() : null;
        return c0.i(objArr);
    }

    public String toString() {
        return "FLTActionResponse(cmdId=" + this.cmdId + ", errCode=" + this.errCode + ", errMsg=" + this.errMsg + ", proto=" + this.proto + ')';
    }

    public /* synthetic */ FLTActionResponse(String str, long j16, String str2, FLTPlatformProto fLTPlatformProto, int i16, i iVar) {
        this(str, j16, (i16 & 4) != 0 ? null : str2, (i16 & 8) != 0 ? null : fLTPlatformProto);
    }
}
