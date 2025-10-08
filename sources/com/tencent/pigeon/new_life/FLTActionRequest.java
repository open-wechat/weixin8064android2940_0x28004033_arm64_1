package com.tencent.pigeon.new_life;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/pigeon/new_life/FLTActionRequest;", "", "cmdId", "", TPReportKeys.Common.COMMON_PROTO, "Lcom/tencent/pigeon/new_life/FLTPlatformProto;", "(Ljava/lang/String;Lcom/tencent/pigeon/new_life/FLTPlatformProto;)V", "getCmdId", "()Ljava/lang/String;", "getProto", "()Lcom/tencent/pigeon/new_life/FLTPlatformProto;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes14.dex */
public final /* data */ class FLTActionRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String cmdId;
    private final FLTPlatformProto proto;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/new_life/FLTActionRequest$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/new_life/FLTActionRequest;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FLTActionRequest fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            List<? extends Object> list2 = (List) list.get(1);
            return new FLTActionRequest(str, list2 != null ? FLTPlatformProto.INSTANCE.fromList(list2) : null);
        }
    }

    public FLTActionRequest(String cmdId, FLTPlatformProto fLTPlatformProto) {
        o.g(cmdId, "cmdId");
        this.cmdId = cmdId;
        this.proto = fLTPlatformProto;
    }

    public static /* synthetic */ FLTActionRequest copy$default(FLTActionRequest fLTActionRequest, String str, FLTPlatformProto fLTPlatformProto, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = fLTActionRequest.cmdId;
        }
        if ((i16 & 2) != 0) {
            fLTPlatformProto = fLTActionRequest.proto;
        }
        return fLTActionRequest.copy(str, fLTPlatformProto);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCmdId() {
        return this.cmdId;
    }

    /* renamed from: component2, reason: from getter */
    public final FLTPlatformProto getProto() {
        return this.proto;
    }

    public final FLTActionRequest copy(String cmdId, FLTPlatformProto fLTPlatformProto) {
        o.g(cmdId, "cmdId");
        return new FLTActionRequest(cmdId, fLTPlatformProto);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FLTActionRequest)) {
            return false;
        }
        FLTActionRequest fLTActionRequest = (FLTActionRequest) other;
        return o.b(this.cmdId, fLTActionRequest.cmdId) && o.b(this.proto, fLTActionRequest.proto);
    }

    public final String getCmdId() {
        return this.cmdId;
    }

    public final FLTPlatformProto getProto() {
        return this.proto;
    }

    public int hashCode() {
        int iHashCode = this.cmdId.hashCode() * 31;
        FLTPlatformProto fLTPlatformProto = this.proto;
        return iHashCode + (fLTPlatformProto == null ? 0 : fLTPlatformProto.hashCode());
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[2];
        objArr[0] = this.cmdId;
        FLTPlatformProto fLTPlatformProto = this.proto;
        objArr[1] = fLTPlatformProto != null ? fLTPlatformProto.toList() : null;
        return c0.i(objArr);
    }

    public String toString() {
        return "FLTActionRequest(cmdId=" + this.cmdId + ", proto=" + this.proto + ')';
    }

    public /* synthetic */ FLTActionRequest(String str, FLTPlatformProto fLTPlatformProto, int i16, i iVar) {
        this(str, (i16 & 2) != 0 ? null : fLTPlatformProto);
    }
}
