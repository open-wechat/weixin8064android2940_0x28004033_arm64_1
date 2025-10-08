package com.tencent.pigeon.live_common;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveForwardServiceFinderObject;", "", "buff", "", "ignoreOneTimeFlag", "", "([BLjava/lang/Boolean;)V", "getBuff", "()[B", "getIgnoreOneTimeFlag", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "([BLjava/lang/Boolean;)Lcom/tencent/pigeon/live_common/LiveForwardServiceFinderObject;", "equals", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class LiveForwardServiceFinderObject {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final byte[] buff;
    private final Boolean ignoreOneTimeFlag;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/live_common/LiveForwardServiceFinderObject$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/live_common/LiveForwardServiceFinderObject;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final LiveForwardServiceFinderObject fromList(List<? extends Object> list) {
            o.g(list, "list");
            return new LiveForwardServiceFinderObject((byte[]) list.get(0), (Boolean) list.get(1));
        }
    }

    public LiveForwardServiceFinderObject() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ LiveForwardServiceFinderObject copy$default(LiveForwardServiceFinderObject liveForwardServiceFinderObject, byte[] bArr, Boolean bool, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            bArr = liveForwardServiceFinderObject.buff;
        }
        if ((i16 & 2) != 0) {
            bool = liveForwardServiceFinderObject.ignoreOneTimeFlag;
        }
        return liveForwardServiceFinderObject.copy(bArr, bool);
    }

    /* renamed from: component1, reason: from getter */
    public final byte[] getBuff() {
        return this.buff;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getIgnoreOneTimeFlag() {
        return this.ignoreOneTimeFlag;
    }

    public final LiveForwardServiceFinderObject copy(byte[] buff, Boolean ignoreOneTimeFlag) {
        return new LiveForwardServiceFinderObject(buff, ignoreOneTimeFlag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LiveForwardServiceFinderObject)) {
            return false;
        }
        LiveForwardServiceFinderObject liveForwardServiceFinderObject = (LiveForwardServiceFinderObject) other;
        return o.b(this.buff, liveForwardServiceFinderObject.buff) && o.b(this.ignoreOneTimeFlag, liveForwardServiceFinderObject.ignoreOneTimeFlag);
    }

    public final byte[] getBuff() {
        return this.buff;
    }

    public final Boolean getIgnoreOneTimeFlag() {
        return this.ignoreOneTimeFlag;
    }

    public int hashCode() {
        byte[] bArr = this.buff;
        int iHashCode = (bArr == null ? 0 : Arrays.hashCode(bArr)) * 31;
        Boolean bool = this.ignoreOneTimeFlag;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.buff, this.ignoreOneTimeFlag);
    }

    public String toString() {
        return "LiveForwardServiceFinderObject(buff=" + Arrays.toString(this.buff) + ", ignoreOneTimeFlag=" + this.ignoreOneTimeFlag + ')';
    }

    public LiveForwardServiceFinderObject(byte[] bArr, Boolean bool) {
        this.buff = bArr;
        this.ignoreOneTimeFlag = bool;
    }

    public /* synthetic */ LiveForwardServiceFinderObject(byte[] bArr, Boolean bool, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : bArr, (i16 & 2) != 0 ? null : bool);
    }
}
