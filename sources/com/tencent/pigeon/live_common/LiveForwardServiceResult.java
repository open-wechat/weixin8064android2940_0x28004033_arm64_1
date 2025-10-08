package com.tencent.pigeon.live_common;

import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0013\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0007H\u00c6\u0003J5\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007J\t\u0010\u0019\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveForwardServiceResult;", "", "code", "Lcom/tencent/pigeon/live_common/LiveForwardResultCode;", StateEvent.Name.MESSAGE, "", "toUsernames", "", "(Lcom/tencent/pigeon/live_common/LiveForwardResultCode;Ljava/lang/String;Ljava/util/List;)V", "getCode", "()Lcom/tencent/pigeon/live_common/LiveForwardResultCode;", "getMessage", "()Ljava/lang/String;", "getToUsernames", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toList", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class LiveForwardServiceResult {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final LiveForwardResultCode code;
    private final String message;
    private final List<String> toUsernames;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveForwardServiceResult$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/live_common/LiveForwardServiceResult;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final LiveForwardServiceResult fromList(List<? extends Object> list) {
            LiveForwardResultCode liveForwardResultCodeOfRaw;
            o.g(list, "list");
            Integer num = (Integer) list.get(0);
            if (num != null) {
                liveForwardResultCodeOfRaw = LiveForwardResultCode.INSTANCE.ofRaw(num.intValue());
            } else {
                liveForwardResultCodeOfRaw = null;
            }
            return new LiveForwardServiceResult(liveForwardResultCodeOfRaw, (String) list.get(1), (List) list.get(2));
        }
    }

    public LiveForwardServiceResult() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LiveForwardServiceResult copy$default(LiveForwardServiceResult liveForwardServiceResult, LiveForwardResultCode liveForwardResultCode, String str, List list, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            liveForwardResultCode = liveForwardServiceResult.code;
        }
        if ((i16 & 2) != 0) {
            str = liveForwardServiceResult.message;
        }
        if ((i16 & 4) != 0) {
            list = liveForwardServiceResult.toUsernames;
        }
        return liveForwardServiceResult.copy(liveForwardResultCode, str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final LiveForwardResultCode getCode() {
        return this.code;
    }

    /* renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final List<String> component3() {
        return this.toUsernames;
    }

    public final LiveForwardServiceResult copy(LiveForwardResultCode code, String str, List<String> toUsernames) {
        return new LiveForwardServiceResult(code, str, toUsernames);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LiveForwardServiceResult)) {
            return false;
        }
        LiveForwardServiceResult liveForwardServiceResult = (LiveForwardServiceResult) other;
        return this.code == liveForwardServiceResult.code && o.b(this.message, liveForwardServiceResult.message) && o.b(this.toUsernames, liveForwardServiceResult.toUsernames);
    }

    public final LiveForwardResultCode getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final List<String> getToUsernames() {
        return this.toUsernames;
    }

    public int hashCode() {
        LiveForwardResultCode liveForwardResultCode = this.code;
        int iHashCode = (liveForwardResultCode == null ? 0 : liveForwardResultCode.hashCode()) * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.toUsernames;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[3];
        LiveForwardResultCode liveForwardResultCode = this.code;
        objArr[0] = liveForwardResultCode != null ? Integer.valueOf(liveForwardResultCode.getRaw()) : null;
        objArr[1] = this.message;
        objArr[2] = this.toUsernames;
        return c0.i(objArr);
    }

    public String toString() {
        return "LiveForwardServiceResult(code=" + this.code + ", message=" + this.message + ", toUsernames=" + this.toUsernames + ')';
    }

    public LiveForwardServiceResult(LiveForwardResultCode liveForwardResultCode, String str, List<String> list) {
        this.code = liveForwardResultCode;
        this.message = str;
        this.toUsernames = list;
    }

    public /* synthetic */ LiveForwardServiceResult(LiveForwardResultCode liveForwardResultCode, String str, List list, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : liveForwardResultCode, (i16 & 2) != 0 ? null : str, (i16 & 4) != 0 ? null : list);
    }
}
