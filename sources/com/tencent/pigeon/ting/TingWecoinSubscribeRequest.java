package com.tencent.pigeon.ting;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001bJ\t\u0010\u001c\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/pigeon/ting/TingWecoinSubscribeRequest;", "", "joinInfo", "", "sessionId", "", "tingScene", "", "([BLjava/lang/String;Ljava/lang/Long;)V", "getJoinInfo", "()[B", "getSessionId", "()Ljava/lang/String;", "getTingScene", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "([BLjava/lang/String;Ljava/lang/Long;)Lcom/tencent/pigeon/ting/TingWecoinSubscribeRequest;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class TingWecoinSubscribeRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final byte[] joinInfo;
    private final String sessionId;
    private final Long tingScene;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/ting/TingWecoinSubscribeRequest$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/ting/TingWecoinSubscribeRequest;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final TingWecoinSubscribeRequest fromList(List<? extends Object> list) {
            o.g(list, "list");
            byte[] bArr = (byte[]) list.get(0);
            String str = (String) list.get(1);
            Object obj = list.get(2);
            return new TingWecoinSubscribeRequest(bArr, str, obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj);
        }
    }

    public TingWecoinSubscribeRequest() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ TingWecoinSubscribeRequest copy$default(TingWecoinSubscribeRequest tingWecoinSubscribeRequest, byte[] bArr, String str, Long l16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            bArr = tingWecoinSubscribeRequest.joinInfo;
        }
        if ((i16 & 2) != 0) {
            str = tingWecoinSubscribeRequest.sessionId;
        }
        if ((i16 & 4) != 0) {
            l16 = tingWecoinSubscribeRequest.tingScene;
        }
        return tingWecoinSubscribeRequest.copy(bArr, str, l16);
    }

    /* renamed from: component1, reason: from getter */
    public final byte[] getJoinInfo() {
        return this.joinInfo;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getTingScene() {
        return this.tingScene;
    }

    public final TingWecoinSubscribeRequest copy(byte[] joinInfo, String sessionId, Long tingScene) {
        return new TingWecoinSubscribeRequest(joinInfo, sessionId, tingScene);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TingWecoinSubscribeRequest)) {
            return false;
        }
        TingWecoinSubscribeRequest tingWecoinSubscribeRequest = (TingWecoinSubscribeRequest) other;
        return o.b(this.joinInfo, tingWecoinSubscribeRequest.joinInfo) && o.b(this.sessionId, tingWecoinSubscribeRequest.sessionId) && o.b(this.tingScene, tingWecoinSubscribeRequest.tingScene);
    }

    public final byte[] getJoinInfo() {
        return this.joinInfo;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final Long getTingScene() {
        return this.tingScene;
    }

    public int hashCode() {
        byte[] bArr = this.joinInfo;
        int iHashCode = (bArr == null ? 0 : Arrays.hashCode(bArr)) * 31;
        String str = this.sessionId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l16 = this.tingScene;
        return iHashCode2 + (l16 != null ? l16.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.joinInfo, this.sessionId, this.tingScene);
    }

    public String toString() {
        return "TingWecoinSubscribeRequest(joinInfo=" + Arrays.toString(this.joinInfo) + ", sessionId=" + this.sessionId + ", tingScene=" + this.tingScene + ')';
    }

    public TingWecoinSubscribeRequest(byte[] bArr, String str, Long l16) {
        this.joinInfo = bArr;
        this.sessionId = str;
        this.tingScene = l16;
    }

    public /* synthetic */ TingWecoinSubscribeRequest(byte[] bArr, String str, Long l16, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : bArr, (i16 & 2) != 0 ? null : str, (i16 & 4) != 0 ? null : l16);
    }
}
